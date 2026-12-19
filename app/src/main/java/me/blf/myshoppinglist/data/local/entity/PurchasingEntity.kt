package me.blf.myshoppinglist.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey
import java.math.BigDecimal

@Entity(tableName = "purchasings", foreignKeys = [ForeignKey(
    entity = StoreEntity::class,
    parentColumns = ["id"],
    childColumns = ["store_id"],
    onDelete = ForeignKey.RESTRICT,
    onUpdate = ForeignKey.CASCADE)])
data class PurchasingEntity(
    @PrimaryKey (autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "store_id") val storeId: Long,
    @ColumnInfo val date: String,
    @ColumnInfo val done: Boolean,
    @ColumnInfo val comment: String? = null,
    @ColumnInfo(name = "manual_total") val manualTotal: BigDecimal? = null
)
