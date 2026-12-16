package me.blf.myshoppinglist.model

import java.math.BigDecimal

data class Purchasing(
    val id: Long = 0,
    val store: Store,
    val date: String,
    val done: Boolean,
    val manualTotal: BigDecimal? = null)