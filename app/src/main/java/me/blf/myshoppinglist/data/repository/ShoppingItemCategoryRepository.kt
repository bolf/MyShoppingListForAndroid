package me.blf.myshoppinglist.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.blf.myshoppinglist.data.local.dao.ShoppingItemCategoryDao
import me.blf.myshoppinglist.data.mapper.toDomain
import me.blf.myshoppinglist.data.mapper.toEntity
import me.blf.myshoppinglist.model.ShoppingItemCategory

class ShoppingItemCategoryRepository(private val dao: ShoppingItemCategoryDao) {
    suspend fun getAll(): List<ShoppingItemCategory> = dao.getAll().map { it.toDomain() }

    fun observeAll(): Flow<List<ShoppingItemCategory>> =
        dao.observeAll().map { list -> list.map { it.toDomain() } }

    suspend fun findByName(name: String): List<ShoppingItemCategory> =
        dao.findByName(name).map { it.toDomain() }

    suspend fun insert(category: ShoppingItemCategory): Long = dao.insert(category.toEntity())

    suspend fun delete(category: ShoppingItemCategory) = dao.delete(category.toEntity())
}