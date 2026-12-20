package me.blf.myshoppinglist.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Query
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow
import me.blf.myshoppinglist.data.local.dto.PurchasingItemDetailsDto
import me.blf.myshoppinglist.data.local.entity.PurchasingItemEntity
import me.blf.myshoppinglist.model.FulfilmentState

@Dao
interface PurchasingItemDao {
    @Query("""select pur_item.id, pur_item.purchasing_id as purchasingId, purch.store_id as storeId,
                store.name as storeName, purch.date, purch.done, purch.manual_total as manualTotal,  
                pur_item.shopping_item_id as shoppingItemId, purch.comment,
                sh_item.name as shoppingItemName, sh_item.category_id as shoppingItemCategoryId,
                cat.name as shoppingItemCategoryName, cat.`order` as shoppingItemCategoryOrder,
                pur_item.planned_quantity as plannedQuantity, pur_item.actual_quantity as actualQuantity,
                pur_item.price, pur_item.fulfilment_state as fulfilmentState
              from purchasing_items as pur_item
              join purchasings as purch on pur_item.purchasing_id = purch.id
              join shopping_items as sh_item on pur_item.shopping_item_id = sh_item.id
              join shopping_item_categories as cat on sh_item.category_id = cat.id 
              join stores as store on store.id = purch.store_id  
              where pur_item.purchasing_id = :purchasingId
              order by case 
                         when pur_item.fulfilment_state = 'PLANNED' then 0 
                         when pur_item.fulfilment_state = 'BOUGHT' then 1 
                         when pur_item.fulfilment_state = 'ABSENT' then 2 else 3 end asc, 
                        cat.`order` asc, sh_item.name ASC
                """)
    fun observeByPurchasingId(purchasingId: Long): Flow<List<PurchasingItemDetailsDto>>

    @Query("update purchasing_items set fulfilment_state = :state WHERE id = :purchItemId")
    suspend fun update(purchItemId: Long, state: FulfilmentState)

    @Upsert
    suspend fun insert(entity: PurchasingItemEntity): Long

    @Delete
    suspend fun delete(entity: PurchasingItemEntity)
}