package com.example.seismolog.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.seismolog.data.local.AppDatabase
import com.example.seismolog.data.local.ArsipGempaEntity
import com.example.seismolog.data.model.GempaDto
import com.example.seismolog.data.network.BmkgApiService
import com.example.seismolog.data.pref.ThemePreferenceManager
import com.example.seismolog.data.repository.GempaRepository
import com.example.seismolog.ui.state.GempaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: GempaRepository
    private val themePreferenceManager: ThemePreferenceManager

    val isDarkMode: StateFlow<Boolean>

    private val _gempaUiState = MutableStateFlow<GempaUiState>(GempaUiState.Loading)
    val gempaUiState: StateFlow<GempaUiState> = _gempaUiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedTab = MutableStateFlow(0)
    val selectedTab: StateFlow<Int> = _selectedTab.asStateFlow()

    val arsipList: StateFlow<List<ArsipGempaEntity>>

    private val _selectedGempaDetail = MutableStateFlow<GempaDto?>(null)
    val selectedGempaDetail: StateFlow<GempaDto?> = _selectedGempaDetail.asStateFlow()

    private val _editingNoteGempa = MutableStateFlow<ArsipGempaEntity?>(null)
    val editingNoteGempa: StateFlow<ArsipGempaEntity?> = _editingNoteGempa.asStateFlow()

    init {
        val database = AppDatabase.getDatabase(application)
        val apiService = BmkgApiService.create()
        repository = GempaRepository(apiService, database.arsipGempaDao())
        themePreferenceManager = ThemePreferenceManager(application)

        isDarkMode = themePreferenceManager.isDarkMode

        arsipList = repository.getArsipGempaFlow().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        fetchGempaData()
    }

    fun fetchGempaData() {
        viewModelScope.launch {
            _gempaUiState.value = GempaUiState.Loading
            try {
                val list = repository.getGempaTerkiniFromApi()
                _gempaUiState.value = GempaUiState.Success(list)
            } catch (e: Exception) {
                _gempaUiState.value = GempaUiState.Error(
                    e.localizedMessage ?: "Gagal terhubung ke server BMKG. Periksa koneksi internet Anda."
                )
            }
        }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSelectedTab(index: Int) {
        _selectedTab.value = index
    }

    fun toggleDarkMode() {
        themePreferenceManager.toggleDarkMode()
    }

    fun openDetail(dto: GempaDto) {
        _selectedGempaDetail.value = dto
    }

    fun closeDetail() {
        _selectedGempaDetail.value = null
    }

    fun openNoteDialog(entity: ArsipGempaEntity) {
        _editingNoteGempa.value = entity
    }

    fun closeNoteDialog() {
        _editingNoteGempa.value = null
    }

    fun updateCatatanMitigasi(entity: ArsipGempaEntity, catatan: String) {
        viewModelScope.launch {
            repository.updateCatatan(entity.dateTime, catatan)
            closeNoteDialog()
        }
    }

    fun toggleBookmark(dto: GempaDto) {
        viewModelScope.launch {
            val existing = arsipList.value.find { it.dateTime == dto.dateTime }
            if (existing != null) {
                repository.hapusGempa(existing)
            } else {
                repository.simpanGempa(ArsipGempaEntity.fromGempaDto(dto))
            }
        }
    }

    fun hapusArsip(entity: ArsipGempaEntity) {
        viewModelScope.launch {
            repository.hapusGempa(entity)
        }
    }

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                return MainViewModel(application) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}