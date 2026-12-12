package me.blf.myshoppinglist.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.ColumnTypeConverters
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.Index
import androidx.room3.PrimaryKey
import me.blf.myshoppinglist.model.FulfilmentState
import me.blf.myshoppinglist.util.BigDecimalConverters
import me.blf.myshoppinglist.util.FulfilmentStateConverters
import java.math.BigDecimal

@Entity(
    tableName = "purchasing_items", foreignKeys = [ForeignKey(
        entity = PurchasingEntity::class,
        parentColumns = ["id"],
        childColumns = ["purchasing_id"],
        onDelete = ForeignKey.RESTRICT,
        onUpdate = ForeignKey.CASCADE
    ), ForeignKey(
        entity = ShoppingItemEntity::class,
        parentColumns = ["id"],
        childColumns = ["shopping_item_id"],
        onDelete = ForeignKey.RESTRICT,
        onUpdate = ForeignKey.CASCADE
    )], indices = [Index(value = ["purchasing_id"]), Index(value = ["shopping_item_id"])]
)
data class PurchasingItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo(name = "purchasing_id") val purchasingId: Long,
    @ColumnInfo(name = "shopping_item_id") val shoppingItemId: Long,
    @ColumnInfo(name = "planned_quantity") val plannedQuantity: Int,
    @ColumnInfo(name = "actual_quantity") val actualQuantity: Int,
    val price: BigDecimal,
    @ColumnInfo(name = "fulfilment_state") val fulfilmentState: FulfilmentState
)
