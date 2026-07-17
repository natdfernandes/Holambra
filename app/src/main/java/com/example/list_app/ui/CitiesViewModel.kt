package com.example.list_app.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class CitiesViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(
        CitiesUiState()
    )
    val uiState: StateFlow<CitiesUiState> = _uiState

    fun navigateToCategoryPage() {
        _uiState.update { state ->
            state.copy(currentPage = WindowPageState.CATEGORY_PAGE)
        }
    }

    fun navigateToRecommendationPage() {
        _uiState.update { state ->
            state.copy(currentPage = WindowPageState.RECOMMENDATION_PAGE)
        }
    }

    fun navigateToRecommendedPlacePage() {
        _uiState.update { state ->
            state.copy(currentPage = WindowPageState.RECOMMENDED_PLACE_PAGE)
        }
    }

    fun navigateToPreviousPage(currentPage: WindowPageState) {
        when (currentPage) {
            WindowPageState.RECOMMENDED_PLACE_PAGE -> navigateToRecommendationPage()
            else -> navigateToCategoryPage()
        }
    }
}

data class CitiesUiState(
    val currentPage: WindowPageState = WindowPageState.CATEGORY_PAGE
)