package me.blf.myshoppinglist.model

import java.math.BigDecimal

data class Purchasing(
    val id: Long = 0,
    val store: Store,
    val date: String,
    val done: Boolean,
    val comment: String? = null,
    val itemsCount: Int? = 0,
    val manualTotal: BigDecimal? = null,
    val autoTotal: BigDecimal? = null) {
    val effectiveTotal: BigDecimal
        get() = manualTotal ?: autoTotal ?: BigDecimal.ZERO
}

