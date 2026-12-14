package me.blf.myshoppinglist.dao

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import me.blf.myshoppinglist.data.local.DataBase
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
import me.blf.myshoppinglist.model.FulfilmentState
import me.blf.myshoppinglist.model.Purchasing
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.math.BigDecimal

@RunWith(AndroidJUnit4::class)
class PurchasingItemDaoTest {
    private lateinit var db: DataBase
    private lateinit var purchasingItemDao: PurchasingItemDao
    private lateinit var storeDao: StoreDao
    private lateinit var purchasingDao: PurchasingDao
    private lateinit var shoppingItemDao: ShoppingItemDao
    private lateinit var categoryDao: ShoppingItemCategoryDao

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder<DataBase>(context)
            .setDriver(AndroidSQLiteDriver()).build()
        purchasingItemDao = db.purchasingItemDao()
        storeDao = db.storeDao()
        purchasingDao = db.purchasingDao()
        shoppingItemDao = db.shoppingItemDao()
        categoryDao = db.shoppingItemCategoryDao()
    }

    @Test
    fun insertAndRead() = runBlocking {
        categoryDao.insert(ShoppingItemCategoryEntity(id = 2, name = "Музфкальные инструменты"))
        shoppingItemDao.insert(ShoppingItemEntity(id = 1, name = "Струны из кошачьих усов", categoryId = 2))
        storeDao.insert(StoreEntity(id = 3, name = "Лента"))
        purchasingDao.insert(PurchasingEntity(id = 5, storeId = 3, date = "2026-12-14", done = false))
        val id = purchasingItemDao.insert(PurchasingItemEntity(id = 7, purchasingId = 5,
            shoppingItemId = 1, plannedQuantity = 100,
            actualQuantity = 0, price = BigDecimal(10), fulfilmentState = FulfilmentState.PLANNED))
        assertTrue(id.toInt() == 7)
    }

    @After
    fun after() {
        db.close()
    }
}