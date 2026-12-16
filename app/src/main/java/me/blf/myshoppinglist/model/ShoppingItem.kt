package me.blf.myshoppinglist.model

data class ShoppingItem(
    val id: Long = 0,
    val name: String,
    val category: ShoppingItemCategory)