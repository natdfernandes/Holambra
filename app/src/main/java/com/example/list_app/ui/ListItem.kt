package com.example.list_app.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.list_app.ui.theme.LIstappTheme

@Composable
fun CategoryItem(categoryName: String) {
    Card() {
        Row(
        ) {
            Text(
                text = categoryName
            )
        }
    }
}

@Composable
fun CategoryList(){
    LazyColumn() {
        items((1..10).toList()){
            CategoryItem(categoryName = "categoria $it")
        }
    }
}

@Preview
@Composable
fun CategoryItemPreview(){
    LIstappTheme() {
        CategoryItem(categoryName="categoria 1")
    }
}

@Preview
@Composable
fun CategoryListPreview(){
    LIstappTheme() {
        CategoryList()
    }
}