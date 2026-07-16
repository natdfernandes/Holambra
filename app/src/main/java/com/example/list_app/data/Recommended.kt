package com.example.list_app.data

import androidx.annotation.StringRes
import com.example.list_app.R

data class Recommendation(
    @StringRes val name: Int
)

val recommended = listOf(
    Recommendation(name = R.string.recomendacao_1),
    Recommendation(name = R.string.recomendacao_2),
    Recommendation(name = R.string.recomendacao_3),
    Recommendation(name = R.string.recomendacao_4),
    Recommendation(name = R.string.recomendacao_5),
)