package me.blf.myshoppinglist.ui.screen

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
import me.blf.myshoppinglist.data.repository.PurchasingRepository

class PurchasingListViewModel(private val purchasingRep: PurchasingRepository): ViewModel() {
    val state = purchasingRep.observeAll().map { list ->
        PurchasingListUiState(isLoading = false, purchasingList = list) }
        .stateIn(scope = viewModelScope, started = SharingStarted.WhileSubscribed(5000),
            initialValue = PurchasingListUiState())

    companion object {
        val factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MyShoppingListApp
                PurchasingListViewModel(app.container.purchasingRep)
            }
        }
    }
}
