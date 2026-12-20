package me.blf.myshoppinglist.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Query
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow
import me.blf.myshoppinglist.data.local.dto.PurchasingWithStoreDto
import me.blf.myshoppinglist.data.local.entity.PurchasingEntity

@Dao
interface PurchasingDao {
    @Upsert
    suspend fun insert(entity: PurchasingEntity): Long

    @Delete
    suspend fun delete(entity: PurchasingEntity)

    @Query("""select purch.id, purch.date, purch.done, purch.store_id as storeId, 
                    store.name as storeName, comment, manual_total as manualTotal,
                    count(purch_items.id) as itemsCount, 
                    coalesce(round(sum(purch_items.price * 
                                                   purch_items.actual_quantity), 2),0) as autoTotal
              from purchasings as purch
              join stores as store on purch.store_id = store.id
              left join purchasing_items as purch_items on purch_items.purchasing_id = purch.id
              group by purch.id, purch.date, purch.done, purch.store_id, store.name, comment, 
                       manual_total
              order by purch.date desc, purch.id desc""")
    fun observeAll(): Flow<List<PurchasingWithStoreDto>>
}