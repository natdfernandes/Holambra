package com.example.holambra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.holambra.ui.CategoryList
import com.example.holambra.ui.CitiesAppBar
import com.example.holambra.ui.CitiesViewModel
import com.example.holambra.ui.RecommendedList
import com.example.holambra.ui.RecommendedPlace
import com.example.holambra.ui.WindowPageState
import com.example.holambra.ui.theme.HolambraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HolambraTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HolambraApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun HolambraApp(modifier: Modifier = Modifier) {
    val viewModel: CitiesViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = { CitiesAppBar(
            onBackButtonClick = { viewModel.navigateToPreviousPage(uiState.currentPage) },
            shouldDisplayBackButton = viewModel.shouldDisplayBackButton(uiState.currentPage)
        ) }
    ) { innerPadding ->
        when (uiState.currentPage) {
            WindowPageState.CATEGORY_PAGE -> CategoryList(
                contentPadding = innerPadding,
                onClick = { viewModel.navigateToRecommendationPage() }
            )

            WindowPageState.RECOMMENDATION_PAGE -> RecommendedList(
                innerPadding,
                onClick = { viewModel.navigateToRecommendedPlacePage()}
            )

            else -> RecommendedPlace(innerPadding)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HolambraAppPreview() {
    HolambraTheme {
        HolambraApp()
    }
}