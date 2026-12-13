package me.blf.myshoppinglist.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey

@Entity(
    tableName = "shopping_items",
    foreignKeys = [ForeignKey(
        entity = ShoppingItemCategoryEntity::class,
        parentColumns = ["id"],
        childColumns = ["category_id"],
        onDelete = ForeignKey.RESTRICT,
        onUpdate = ForeignKey.CASCADE
    )], indices = [Index(value = ["category_id"])]
)
data class ShoppingItemEntity(
    @PrimaryKey (autoGenerate = true) val id: Long = 0,
    @ColumnInfo val name: String,
    @ColumnInfo(name = "category_id") val categoryId: Long
)
