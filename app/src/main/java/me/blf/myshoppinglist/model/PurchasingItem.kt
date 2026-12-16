package me.blf.myshoppinglist.model

import java.math.BigDecimal

data class PurchasingItem(
    val id: Long = 0,
    val purchasing: Purchasing,
    val shoppingItem: ShoppingItem,
    val plannedQuantity: Int,
    val actualQuantity: Int,
    val price: BigDecimal,
    val fulfilmentState: FulfilmentState
)