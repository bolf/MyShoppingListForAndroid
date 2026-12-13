package me.blf.myshoppinglist.dao

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.runBlocking
import me.blf.myshoppinglist.data.local.DataBase
import me.blf.myshoppinglist.data.local.dao.ShoppingItemCategoryDao
import me.blf.myshoppinglist.data.local.entity.ShoppingItemCategoryEntity
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ShoppingItemCategoryDaoTest {
    private lateinit var db: DataBase
    private lateinit var shoppingItemCategoryDao: ShoppingItemCategoryDao

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder<DataBase>(context)
            .setDriver(AndroidSQLiteDriver()).build()
        shoppingItemCategoryDao = db.shoppingItemCategoryDao()
    }

    @Test
    fun insertAndReadShoppingItemCategory() = runBlocking {
        shoppingItemCategoryDao.insert(ShoppingItemCategoryEntity(name = "Овощи"))
        assertTrue(shoppingItemCategoryDao.getAll().any { it.name == "Овощи" })
    }

    @Test
    fun insertAndFindShoppingItemCategory() = runBlocking {
        shoppingItemCategoryDao.insert(ShoppingItemCategoryEntity(name = "Фрукты"))
        assertTrue(shoppingItemCategoryDao.findByName("фру").any { it.name == "Фрукты" })
    }

    @Test
    fun deleteShoppingItemCategory() = runBlocking {
        shoppingItemCategoryDao.insert(ShoppingItemCategoryEntity(name = "Мясо"))
        val store = shoppingItemCategoryDao.findByName("Мясо")
        shoppingItemCategoryDao.delete(store.first())
    }

    @After
    fun after() {
        db.close()
    }
}