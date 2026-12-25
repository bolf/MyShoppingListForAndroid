package me.blf.myshoppinglist.ui.screen.purchasing

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import me.blf.myshoppinglist.MyShoppingListApp
import me.blf.myshoppinglist.data.repository.PurchasingRepository
import me.blf.myshoppinglist.data.repository.StoreRepository
import me.blf.myshoppinglist.model.Purchasing
import me.blf.myshoppinglist.model.Store
import java.math.BigDecimal

class PurchasingListViewModel(private val purchasingRep: PurchasingRepository,
                              private val storeRep: StoreRepository
): ViewModel() {
    val state = purchasingRep.observeAll().map { list ->
        PurchasingListUiState(isLoading = false, purchasingList = list) }
        .stateIn(scope = viewModelScope, started = SharingStarted.WhileSubscribed(5000),
            initialValue = PurchasingListUiState())

    companion object {
        val factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MyShoppingListApp
                PurchasingListViewModel(app.container.purchasingRep, app.container.storeRep)
            }
        }
    }

    init {
        viewModelScope.launch {
            if (storeRep.getAll().isEmpty()) {
                val storeId = storeRep.insert(Store(name = "Лента"))
                val store = Store(id = storeId, name = "Лента")
                purchasingRep.insert(Purchasing(store = store, date = "2026-12-21", done = false))
                purchasingRep.insert(Purchasing(store = store, date = "2026-12-18", done = true,
                    manualTotal = BigDecimal("1450.00")
                ))
            }
        }
    }
}
