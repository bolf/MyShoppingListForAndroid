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
import me.blf.myshoppinglist.data.local.dao.StoreDao
import me.blf.myshoppinglist.data.local.entity.PurchasingEntity
import me.blf.myshoppinglist.data.local.entity.StoreEntity
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.math.BigDecimal

@RunWith(AndroidJUnit4::class)
class PurchasingDaoTest {
    private lateinit var db: DataBase
    private lateinit var purchasingDao: PurchasingDao
    private lateinit var storeDao: StoreDao

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder<DataBase>(context)
            .setDriver(AndroidSQLiteDriver()).build()
        purchasingDao = db.purchasingDao()
        storeDao = db.storeDao()
    }

    @Test
    fun insertAndRead() = runBlocking {
        storeDao.insert(StoreEntity(name = "Лента"))
        val store = storeDao.getAll().first()
        purchasingDao.insert(PurchasingEntity(storeId = store.id, date = "2026-11-09",
            done = true, manualTotal = BigDecimal(555.00)))
        val purchDto = purchasingDao.observeAll().first()[0]
        assertTrue(purchDto.date == "2026-11-09" && purchDto.done && purchDto.storeName == "Лента")
        assertTrue(purchDto.manualTotal == BigDecimal(555.00))
    }
}