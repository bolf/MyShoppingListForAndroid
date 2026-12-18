package me.blf.myshoppinglist.di

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import me.blf.myshoppinglist.data.local.DataBase
import me.blf.myshoppinglist.data.repository.PurchasingItemRepository
import me.blf.myshoppinglist.data.repository.PurchasingRepository
import me.blf.myshoppinglist.data.repository.ShoppingItemCategoryRepository
import me.blf.myshoppinglist.data.repository.ShoppingItemRepository
import me.blf.myshoppinglist.data.repository.StoreRepository

class AppContainer(private val context: Context) {
    private val db: DataBase by lazy {
        Room.databaseBuilder<DataBase>(context, "shopping_list.db")
            .setDriver(AndroidSQLiteDriver()).build()
    }

    val storeRep: StoreRepository by lazy { StoreRepository(db.storeDao()) }

    val shoppingItemCategoryRep: ShoppingItemCategoryRepository by lazy { ShoppingItemCategoryRepository(
        db.shoppingItemCategoryDao()
    ) }

    val shoppingItemRep: ShoppingItemRepository by lazy {ShoppingItemRepository(db.shoppingItemDao())}

    val purchasingItemRep: PurchasingItemRepository by lazy {PurchasingItemRepository(db.purchasingItemDao())}

    val purchasingRep: PurchasingRepository by lazy {PurchasingRepository(db.purchasingDao())}
}