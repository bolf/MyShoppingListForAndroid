package me.blf.myshoppinglist.ui.screen.store

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import me.blf.myshoppinglist.MyShoppingListApp
import me.blf.myshoppinglist.data.repository.StoreRepository
import me.blf.myshoppinglist.model.Store

class StoresViewModel(private val storeRep: StoreRepository) : ViewModel() {
    fun onAddClick() {
        _uiState.update { it.copy(isAddSheetOpen = true) }
    }

    fun onAddCancel() {
        _uiState.update { it.copy(isAddSheetOpen = false, newStoreName = "", errorMessage = null) }
    }

    fun setNewStoreName(newName: String) {
        _uiState.update { it.copy(newStoreName = newName, errorMessage = null) }
    }

    fun onSaveNewStore() {

        viewModelScope.launch { storeRep.insert(Store(name =_uiState.value.newStoreName)) }
        _uiState.update { it.copy(isAddSheetOpen = false, newStoreName = "") }
    }

    private val _uiState = MutableStateFlow(StoresUiState())
    val state: StateFlow<StoresUiState> = combine(
        storeRep.observeAll(),
        _uiState
    ) { storesList, localState ->
        localState.copy(stores = storesList)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = StoresUiState()
    )

    companion object {
        val factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as MyShoppingListApp
                StoresViewModel(app.container.storeRep)
            }
        }
    }
}