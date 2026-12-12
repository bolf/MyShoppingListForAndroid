package me.blf.myshoppinglist.model

data class Purchasing(val store: Store, val date: String,
                      val purchasingItems: List<PurchasingItem>, val done: Boolean)