package me.blf.myshoppinglist.model

import java.math.BigDecimal

data class PurchasingItem(
    val purchasing: Purchasing,
    val shoppingItem: ShoppingItem,
    val plannedQuantity: Int,
    val actualQuantity: Int,
    val price: BigDecimal,
    val fulfilmentState: FulfilmentState
)