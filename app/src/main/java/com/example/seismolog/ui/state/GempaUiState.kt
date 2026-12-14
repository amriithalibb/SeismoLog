package com.example.seismolog.ui.state

import com.example.seismolog.data.model.GempaDto

sealed interface GempaUiState {
    object Loading : GempaUiState
    data class Success(val list: List<GempaDto>) : GempaUiState
    data class Error(val message: String) : GempaUiState
}