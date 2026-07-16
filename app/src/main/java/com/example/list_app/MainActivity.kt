package com.example.list_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.list_app.ui.CategoryList
import com.example.list_app.ui.CitiesAppBar
import com.example.list_app.ui.theme.LIstappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LIstappTheme {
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
    Scaffold(
        topBar = { CitiesAppBar() }
    ) { innerPadding ->
        CategoryList(innerPadding)
    }
}

@Preview(showBackground = true)
@Composable
fun HolambraAppPreview() {
    LIstappTheme {
        HolambraApp()
    }
}