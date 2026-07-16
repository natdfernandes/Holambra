package com.example.list_app.data

import androidx.annotation.StringRes
import com.example.list_app.R

data class Category(
    @StringRes val name: Int
)

val categories = listOf(
    Category(name = R.string.pontos_turistico),
    Category(name = R.string.restaurantes),
    Category(name = R.string.cafes),
    Category(name = R.string.parque_pet),
    Category(name = R.string.shopping_center)
)
