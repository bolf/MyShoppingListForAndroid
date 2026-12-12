package me.blf.myshoppinglist.data.local

import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.RoomDatabase
import me.blf.myshoppinglist.data.local.entity.StoreEntity
import me.blf.myshoppinglist.data.repository.StoreDao
import me.blf.myshoppinglist.util.BigDecimalConverters
import me.blf.myshoppinglist.util.FulfilmentStateConverters

@Database(entities = [StoreEntity::class], version = 1)
@ColumnTypeConverters(BigDecimalConverters::class,
    FulfilmentStateConverters::class)
abstract class DataBase: RoomDatabase() {
    abstract fun storeDao(): StoreDao
}