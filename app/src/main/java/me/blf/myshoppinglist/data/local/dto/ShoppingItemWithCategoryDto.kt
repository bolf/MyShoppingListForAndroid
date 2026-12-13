package me.blf.myshoppinglist.data.local.dto

data class ShoppingItemWithCategoryDto
    (val id: Long, val name: String, val categoryId: Long,
     val categoryName: String, val categoryOrder: Int)
