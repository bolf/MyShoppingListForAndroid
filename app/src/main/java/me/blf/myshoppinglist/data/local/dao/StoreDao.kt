package me.blf.myshoppinglist.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Query
import androidx.room3.Upsert
import kotlinx.coroutines.flow.Flow
import me.blf.myshoppinglist.data.local.entity.StoreEntity

@Dao
interface StoreDao {
    @Query("select * from stores")
    suspend fun getAll(): List<StoreEntity>

    @Query("select * from stores order by name asc")
    fun observeAll(): Flow<List<StoreEntity>>

    @Query("select * from stores where lower(name) like lower('%' || :name || '%')")
    suspend fun findByName(name: String) : List<StoreEntity>

    @Upsert
    suspend fun insert(entity: StoreEntity): Long

    @Delete
    suspend fun delete(entity: StoreEntity)
}