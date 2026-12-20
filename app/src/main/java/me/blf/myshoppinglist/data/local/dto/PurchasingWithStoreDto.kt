package me.blf.myshoppinglist.data.local.dto

import java.math.BigDecimal

data class PurchasingWithStoreDto(val id: Long,
                                  val storeId: Long,
                                  val storeName: String,
                                  val date: String,
                                  val done: Boolean,
                                  val comment: String?,
                                  val itemsCount: Int?,
                                  val autoTotal: BigDecimal?,
                                  val manualTotal: BigDecimal?,)