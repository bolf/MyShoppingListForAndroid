package me.blf.myshoppinglist.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import me.blf.myshoppinglist.data.local.dao.PurchasingItemDao
import me.blf.myshoppinglist.data.mapper.toDomain
import me.blf.myshoppinglist.data.mapper.toEntity
import me.blf.myshoppinglist.model.FulfilmentState
import me.blf.myshoppinglist.model.PurchasingItem

class PurchasingItemRepository(private val dao: PurchasingItemDao) {
    fun observeByPurchasingId(purchasingId: Long): Flow<List<PurchasingItem>> =
        dao.observeByPurchasingId(purchasingId).map { list -> list.map {it.toDomain()} }

    suspend fun update(purchItemId: Long, state: FulfilmentState) = dao.update(purchItemId, state)

    suspend fun insert(purchItem: PurchasingItem): Long = dao.insert(purchItem.toEntity())

    suspend fun delete(purchItem: PurchasingItem) = dao.delete(purchItem.toEntity())
}