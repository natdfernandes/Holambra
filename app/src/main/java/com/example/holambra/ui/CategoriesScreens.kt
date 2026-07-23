package com.example.holambra.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.holambra.R
import com.example.holambra.data.Category
import com.example.holambra.data.categories
import com.example.holambra.ui.theme.HolambraTheme

@Composable
fun CategoryItem(
    category: Category,
    onItemClick: () -> Unit = {}
) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(8.dp),
        onClick = { onItemClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(category.name)
            )
        }
    }
}

@Composable
fun CategoryList(
    contentPadding: PaddingValues = PaddingValues(0.dp),
    onClick: () -> Unit = {}
) {
    LazyColumn(contentPadding = contentPadding) {
        items(categories){ category ->
            CategoryItem(category, onClick)
        }
    }
}

@Preview
@Composable
fun CategoryItemPreview(){
    val category = Category(R.string.pontos_turistico)
    HolambraTheme() {
        CategoryItem(category)
    }
}

@Preview
@Composable
fun CategoryListPreview(){
    HolambraTheme() {
        CategoryList()
    }
}