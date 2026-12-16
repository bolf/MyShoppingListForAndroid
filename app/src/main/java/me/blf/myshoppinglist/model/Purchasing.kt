package me.blf.myshoppinglist.model

data class Purchasing(
    val id: Long = 0,
    val store: Store,
    val date: String,
    val done: Boolean)