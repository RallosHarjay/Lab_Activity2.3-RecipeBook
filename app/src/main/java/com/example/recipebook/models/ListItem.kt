package com.example.recipebook.models

sealed class ListItem {
    data class HeaderItem(val title: String) : ListItem()
    data class RecipeItem(val recipe: Recipe) : ListItem()
}
