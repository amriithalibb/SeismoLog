package com.example.seismolog.data.repository

import com.example.seismolog.data.local.ArsipGempaDao
import com.example.seismolog.data.local.ArsipGempaEntity
import com.example.seismolog.data.model.GempaDto
import com.example.seismolog.data.network.BmkgApiService
import kotlinx.coroutines.flow.Flow

class GempaRepository(
    private val apiService: BmkgApiService,
    private val dao: ArsipGempaDao
) {
    suspend fun getGempaTerkiniFromApi(): List<GempaDto> {
        val response = apiService.getGempaTerkini()
        return response.infoGempa?.daftarGempa ?: emptyList()
    }

    fun getArsipGempaFlow(): Flow<List<ArsipGempaEntity>> {
        return dao.getAllArsip()
    }

    suspend fun simpanGempa(entity: ArsipGempaEntity) {
        dao.simpanGempa(entity)
    }

    suspend fun updateCatatan(dateTime: String, catatan: String) {
        dao.updateCatatan(dateTime, catatan)
    }

    suspend fun hapusGempa(entity: ArsipGempaEntity) {
        dao.hapusGempa(entity)
    }
}