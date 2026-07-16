package com.example.list_app.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.list_app.R
import com.example.list_app.data.Category
import com.example.list_app.data.categories
import com.example.list_app.ui.theme.LIstappTheme

@Composable
fun CategoryItem(category: Category) {
    Card() {
        Row(
        ) {
            Text(
                text = stringResource(category.name)
            )
        }
    }
}

@Composable
fun CategoryList(contentPadding: PaddingValues = PaddingValues(0.dp)) {
    LazyColumn(contentPadding = contentPadding) {
        items(categories){ category ->
            CategoryItem(category)
        }
    }
}

@Preview
@Composable
fun CategoryItemPreview(){
    val category = Category(R.string.pontos_turistico)
    LIstappTheme() {
        CategoryItem(category)
    }
}

@Preview
@Composable
fun CategoryListPreview(){
    LIstappTheme() {
        CategoryList()
    }
}