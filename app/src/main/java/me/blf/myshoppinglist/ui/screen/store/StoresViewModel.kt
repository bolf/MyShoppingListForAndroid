package me.blf.myshoppinglist.ui.screen.store

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import me.blf.myshoppinglist.MyShoppingListApp
import me.blf.myshoppinglist.data.repository.StoreRepository

class StoresViewModel(private val storeRep: StoreRepository) : ViewModel() {
    val state = storeRep.observeAll().map { list ->
        StoresUiState(stores = list) }
        .stateIn(scope = viewModelScope, started = SharingStarted.WhileSubscribed(5000),
            initialValue = StoresUiState())

    companion object {
        val factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MyShoppingListApp
                StoresViewModel(app.container.storeRep)
            }
        }
    }
}