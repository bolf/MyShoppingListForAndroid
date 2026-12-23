package me.blf.myshoppinglist.ui.screen.purchasing

import me.blf.myshoppinglist.model.Purchasing

data class PurchasingListUiState (
    val isLoading: Boolean = true,
    val purchasingList: List<Purchasing> = emptyList(),
    val purchasingToDelete: Purchasing? = null,
    val autoOpenPurchasingId: Long? = null
)