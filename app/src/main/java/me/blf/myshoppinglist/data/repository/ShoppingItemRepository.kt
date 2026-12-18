package me.blf.myshoppinglist.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.blf.myshoppinglist.data.local.dao.ShoppingItemDao
import me.blf.myshoppinglist.data.mapper.toDomain
import me.blf.myshoppinglist.data.mapper.toEntity
import me.blf.myshoppinglist.model.ShoppingItem

class ShoppingItemRepository(private val dao: ShoppingItemDao) {
    fun observeAll(): Flow<List<ShoppingItem>> =
        dao.observeAll().map { list -> list.map { it.toDomain() } }

    suspend fun findByName(name: String): List<ShoppingItem> =
        dao.findByName(name).map { it.toDomain() }

    suspend fun findByCategory(categoryId: Long): List<ShoppingItem> =
        dao.findByCategory(categoryId).map { it.toDomain() }

    suspend fun insert(shoppingItem: ShoppingItem): Long = dao.insert(shoppingItem.toEntity())

    suspend fun deleteByIndex(shoppingItemId: Long) = dao.deleteByIndex(shoppingItemId)
}