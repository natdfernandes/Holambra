package com.example.list_app.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CitiesViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(
        CitiesUiState()
    )
    val uiState: StateFlow<CitiesUiState> = _uiState

    // TODO CRIAR METODOS DE NAVEGAÇÃO
}

data class CitiesUiState(
    val currentPage: WindowPageState = WindowPageState.CATEGORY_PAGE
)