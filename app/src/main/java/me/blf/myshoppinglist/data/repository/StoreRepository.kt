package me.blf.myshoppinglist.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.blf.myshoppinglist.data.local.dao.StoreDao
import me.blf.myshoppinglist.data.mapper.toDomain
import me.blf.myshoppinglist.data.mapper.toEntity
import me.blf.myshoppinglist.model.Store

class StoreRepository(private val storeDao: StoreDao) {
    suspend fun getAll(): List<Store> = storeDao.getAll().map { it.toDomain() }

    fun observeAll(): Flow<List<Store>> =
        storeDao.observeAll().map { list -> list.map { it.toDomain() } }

    suspend fun findByName(name: String): List<Store> =
        storeDao.findByName(name).map { it.toDomain() }

    suspend fun insert(store: Store): Long = storeDao.insert(store.toEntity())

    suspend fun delete(store: Store) = storeDao.delete(store.toEntity())
}