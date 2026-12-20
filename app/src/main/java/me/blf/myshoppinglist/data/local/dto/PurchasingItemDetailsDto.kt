package me.blf.myshoppinglist.data.local.dto

import me.blf.myshoppinglist.model.FulfilmentState
import java.math.BigDecimal

data class PurchasingItemDetailsDto
    (
    val id: Long,
    val purchasingId: Long,
    val storeId: Long,
    val storeName: String,
    val date: String,
    val done: Boolean,
    val shoppingItemId: Long,
    val shoppingItemName: String,
    val shoppingItemCategoryId: Long,
    val shoppingItemCategoryName: String,
    val shoppingItemCategoryOrder: Int,
    val plannedQuantity: Int,
    val actualQuantity: Int,
    val price: BigDecimal,
    val fulfilmentState: FulfilmentState,
    val comment: String?,
    val manualTotal: BigDecimal
)