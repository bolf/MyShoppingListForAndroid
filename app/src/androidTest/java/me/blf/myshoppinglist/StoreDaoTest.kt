package me.blf.myshoppinglist

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.runBlocking
import me.blf.myshoppinglist.data.local.DataBase
import me.blf.myshoppinglist.data.local.entity.StoreEntity
import me.blf.myshoppinglist.data.repository.StoreDao
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class StoreDaoTest {
    private lateinit var db: DataBase
    private lateinit var storeDao: StoreDao

    @Before
    fun before() {
        var context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder<DataBase>(context)
            .setDriver(AndroidSQLiteDriver()).build()
        storeDao = db.storeDao()
    }

    @Test
    fun insertAndReadStore() = runBlocking {
        storeDao.insert(StoreEntity(name = "Лента"))
        assertTrue(storeDao.getAll().isNotEmpty())
    }
}