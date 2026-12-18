package me.blf.myshoppinglist.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Query
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow
import me.blf.myshoppinglist.data.local.entity.ShoppingItemCategoryEntity

@Dao
interface ShoppingItemCategoryDao {
    @Query("select * from shopping_item_categories")
    suspend fun getAll(): List<ShoppingItemCategoryEntity>

    @Query("select * from shopping_item_categories")
    fun observeAll(): Flow<List<ShoppingItemCategoryEntity>>

    @Query("select * from shopping_item_categories where lower(name) like lower('%' || :name || '%')")
    suspend fun findByName(name: String) : List<ShoppingItemCategoryEntity>

    @Upsert
    suspend fun insert(category: ShoppingItemCategoryEntity): Long

    @Delete
    suspend fun delete(category: ShoppingItemCategoryEntity)
}