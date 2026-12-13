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
import me.blf.myshoppinglist.data.local.dao.ShoppingItemCategoryDao
import me.blf.myshoppinglist.data.local.dao.ShoppingItemDao
import me.blf.myshoppinglist.data.local.dto.ShoppingItemWithCategoryDto
import me.blf.myshoppinglist.data.local.entity.ShoppingItemCategoryEntity
import me.blf.myshoppinglist.data.local.entity.ShoppingItemEntity
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ShoppingItemDaoTest {
    private lateinit var db: DataBase
    private lateinit var shoppingItemDao: ShoppingItemDao
    private lateinit var shoppingItemCategoryDao: ShoppingItemCategoryDao

    @Before
    fun before() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder<DataBase>(context)
            .setDriver(AndroidSQLiteDriver()).build()
        shoppingItemDao = db.shoppingItemDao()
        shoppingItemCategoryDao = db.shoppingItemCategoryDao()
    }

    private suspend fun shoppingItemWithCategoryDto(): ShoppingItemWithCategoryDto {
        shoppingItemCategoryDao.insert(ShoppingItemCategoryEntity(name = "Выпечка и кулинария"))
        val cat = shoppingItemCategoryDao.getAll().first()
        shoppingItemDao.insert(ShoppingItemEntity(name = "Порожок с котятами", categoryId = cat.id))
        val item = shoppingItemDao.observeAll().first()[0]
        return item
    }

    @Test
    fun insertAndRead() = runBlocking {
        val item = shoppingItemWithCategoryDto()
        assertTrue(item.name == "Порожок с котятами")
    }

    @Test
    fun delete() = runBlocking {
        val item = shoppingItemWithCategoryDto()
        shoppingItemDao.deleteByIndex(item.id)
    }

    @After
    fun after() {
        db.close()
    }
}