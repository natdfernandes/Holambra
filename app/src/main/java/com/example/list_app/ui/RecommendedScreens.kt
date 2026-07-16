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
import com.example.list_app.data.Recommendation
import com.example.list_app.data.recommended
import com.example.list_app.ui.theme.LIstappTheme

@Composable
fun RecommendedItem(recommendation: Recommendation) {
    Card() {
        Row(
        ) {
            Text(
                text = stringResource(recommendation.name)
            )
        }
    }
}

@Composable
fun RecommendedList(contentPadding: PaddingValues = PaddingValues(0.dp)) {
    LazyColumn(contentPadding = contentPadding) {
        items(recommended){ recommendation ->
            RecommendedItem(recommendation)
        }
    }
}

@Preview
@Composable
fun RecommendedItemPreview(){
    val recommendation = Recommendation(R.string.recomendacao_1)
    LIstappTheme() {
        RecommendedItem(recommendation)
    }
}

@Preview
@Composable
fun RecommendedListPreview(){
    LIstappTheme() {
        RecommendedList()
    }
}