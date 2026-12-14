package me.blf.myshoppinglist.data.local

import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.RoomDatabase
import me.blf.myshoppinglist.data.local.dao.PurchasingDao
import me.blf.myshoppinglist.data.local.dao.PurchasingItemDao
import me.blf.myshoppinglist.data.local.dao.ShoppingItemCategoryDao
import me.blf.myshoppinglist.data.local.dao.ShoppingItemDao
import me.blf.myshoppinglist.data.local.dao.StoreDao
import me.blf.myshoppinglist.data.local.entity.PurchasingEntity
import me.blf.myshoppinglist.data.local.entity.PurchasingItemEntity
import me.blf.myshoppinglist.data.local.entity.ShoppingItemCategoryEntity
import me.blf.myshoppinglist.data.local.entity.ShoppingItemEntity
import me.blf.myshoppinglist.data.local.entity.StoreEntity
import me.blf.myshoppinglist.util.BigDecimalConverters
import me.blf.myshoppinglist.util.FulfilmentStateConverters

@Database(entities = [StoreEntity::class, ShoppingItemCategoryEntity::class,
    ShoppingItemEntity::class, PurchasingEntity::class, PurchasingItemEntity::class], version = 1)
@ColumnTypeConverters(BigDecimalConverters::class, FulfilmentStateConverters::class)
abstract class DataBase: RoomDatabase() {
    abstract fun storeDao(): StoreDao
    abstract fun shoppingItemCategoryDao(): ShoppingItemCategoryDao
    abstract fun shoppingItemDao(): ShoppingItemDao
    abstract fun purchasingDao(): PurchasingDao
    abstract fun purchasingItemDao(): PurchasingItemDao
}