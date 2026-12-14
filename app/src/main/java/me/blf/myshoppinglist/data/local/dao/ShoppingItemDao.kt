package me.blf.myshoppinglist.data.local.dao

import androidx.room3.Dao
import androidx.room3.Query
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow
import me.blf.myshoppinglist.data.local.dto.ShoppingItemWithCategoryDto
import me.blf.myshoppinglist.data.local.entity.ShoppingItemEntity

@Dao
interface ShoppingItemDao {
    @Query("""select item.id, 
                item.name, 
                item.category_id as categoryId, 
                cat.name as categoryName, 
                cat.`order` as categoryOrder 
              from shopping_items item join shopping_item_categories cat on item.category_id = cat.id
              order by cat.`order` ASC, item.name ASC""")
    fun observeAll(): Flow<List<ShoppingItemWithCategoryDto>>

    @Query("""select item.id, 
                item.name, 
                item.category_id as categoryId, 
                cat.name as categoryName, 
                cat.`order` as categoryOrder 
              from shopping_items item join shopping_item_categories cat on item.category_id = cat.id 
              where lower(item.name) like lower('%' || :name || '%')""")
    suspend fun findByName(name: String) : List<ShoppingItemWithCategoryDto>

    @Query("""select item.id, 
                item.name, 
                item.category_id as categoryId, 
                cat.name as categoryName, 
                cat.`order` as categoryOrder 
              from shopping_items item join shopping_item_categories cat on item.category_id = cat.id 
              where category_id = :categoryId""")
    suspend fun findByCategory(categoryId: Long) : List<ShoppingItemWithCategoryDto>

    @Upsert
    suspend fun insert(shoppingItem: ShoppingItemEntity): Long

    @Query ("""delete from shopping_items where id = :shoppingItemIndex""")
    suspend fun deleteByIndex(shoppingItemIndex: Long)
}