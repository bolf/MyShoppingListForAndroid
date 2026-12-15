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

    suspend fun prepareEntities(ord: Int): Map<String, Long> {
        val catId = categoryDao.insert(ShoppingItemCategoryEntity(name = "Музыкальные инструменты", order = ord))
        val shItemId = shoppingItemDao.insert(ShoppingItemEntity(name = "Струны из кошачьих усов", categoryId = catId))
        val storeId = storeDao.insert(StoreEntity(name = "Лента"))
        val purchId = purchasingDao.insert(PurchasingEntity(storeId = storeId, date = "2026-12-14", done = false))
        return mapOf("purchId" to purchId, "shItemId" to shItemId)
    }

    @Test
    fun insertAndRead() = runBlocking {
        val idMap = prepareEntities(1)
        val id = purchasingItemDao.insert(PurchasingItemEntity(id = 7,
            purchasingId = idMap["purchId"] ?: -1,
            shoppingItemId = idMap["shItemId"] ?: -1,
            plannedQuantity = 100, actualQuantity = 0, price = BigDecimal(10),
            fulfilmentState = FulfilmentState.PLANNED))
        assertTrue(id == 7L)

        val purchItemDto = purchasingItemDao.observeByPurchasingId(idMap["purchId"] ?: -1).first()[0]
        assertTrue(purchItemDto.shoppingItemCategoryName == "Музыкальные инструменты")
    }

    @Test
    fun delete() = runBlocking {
        val idMap = prepareEntities(1)
        purchasingItemDao.delete(PurchasingItemEntity(id = 7, purchasingId = 5,
            shoppingItemId = 1, plannedQuantity = 100,
            actualQuantity = 0, price = BigDecimal(10), fulfilmentState = FulfilmentState.PLANNED))
        assertTrue(purchasingItemDao.observeByPurchasingId(idMap["purchId"] ?: -1).first().isEmpty())
    }

    @Test
    fun update() = runBlocking {
        val idMap = prepareEntities(1)
        val id = purchasingItemDao.insert(PurchasingItemEntity(id = 7,
            purchasingId = idMap["purchId"] ?: -1,
            shoppingItemId = idMap["shItemId"] ?: -1,
            plannedQuantity = 100, actualQuantity = 0, price = BigDecimal(10),
            fulfilmentState = FulfilmentState.PLANNED))
        purchasingItemDao.update(id, FulfilmentState.SKIPPED)
        assertTrue(
            purchasingItemDao.observeByPurchasingId(idMap["purchId"] ?: -1)
                .first().first().fulfilmentState == FulfilmentState.SKIPPED)
    }

    @After
    fun after() {
        db.close()
    }
}