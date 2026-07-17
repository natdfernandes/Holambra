package com.example.list_app.ui

import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CitiesAppBar(){
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = "Holambra"
            )
        }
    )
}