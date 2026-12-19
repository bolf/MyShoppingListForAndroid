package me.blf.myshoppinglist.data.local.dto

import java.math.BigDecimal

data class PurchasingWithStoreDto(val id: Long, val date: String, val done: Boolean,
                                  val storeId: Long, val storeName: String,
                                  val comment: String?,
                                  val manualTotal: BigDecimal?)