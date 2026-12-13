package me.blf.myshoppinglist.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "purchasings")
data class PurchasingEntity(
    @PrimaryKey (autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "store_id") val storeId: Long,
    @ColumnInfo val date: String,
    @ColumnInfo val done: Boolean
)
