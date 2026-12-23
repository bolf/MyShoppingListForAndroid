package me.blf.myshoppinglist.ui.screen.store

import me.blf.myshoppinglist.model.Store

class StoresUiState(
    val stores: List<Store> = emptyList(),
    val isAddDialogOpen: Boolean = false,
    val storeToDelete: Store? = null,
)