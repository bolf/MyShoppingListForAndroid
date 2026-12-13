package me.blf.myshoppinglist.data.local.dto

data class PurchasingWithStoreDto(val id: Long, val date: String, val done: Boolean,
                                  val storeId: Long, val storeName: String)