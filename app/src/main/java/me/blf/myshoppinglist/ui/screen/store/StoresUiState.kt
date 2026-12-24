package me.blf.myshoppinglist.ui.screen.store

import me.blf.myshoppinglist.model.Store

data class StoresUiState(
    val stores: List<Store> = emptyList(),
    val isAddSheetOpen: Boolean = false,
    val storeToDelete: Store? = null,
    val newStoreName: String = "",
    val errorMessage: String? = null,
)