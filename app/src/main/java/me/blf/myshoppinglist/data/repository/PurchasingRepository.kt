package me.blf.myshoppinglist.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.blf.myshoppinglist.data.local.dao.PurchasingDao
import me.blf.myshoppinglist.data.mapper.toDomain
import me.blf.myshoppinglist.data.mapper.toEntity
import me.blf.myshoppinglist.model.Purchasing

class PurchasingRepository(private val dao: PurchasingDao) {
    suspend fun insert(purchasing: Purchasing): Long = dao.insert(purchasing.toEntity())

    suspend fun delete(purchasing: Purchasing) = dao.delete(purchasing.toEntity())

    fun observeAll(): Flow<List<Purchasing>> =
        dao.observeAll().map { list -> list.map { it.toDomain() } }
}