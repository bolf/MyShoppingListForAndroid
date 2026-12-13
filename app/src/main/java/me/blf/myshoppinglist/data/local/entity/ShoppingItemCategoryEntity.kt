package me.blf.myshoppinglist.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "shopping_item_categories")
data class ShoppingItemCategoryEntity(
    @PrimaryKey (autoGenerate = true) val id: Long = 0,
    @ColumnInfo val name: String,
    @ColumnInfo val order: Int = 99)
