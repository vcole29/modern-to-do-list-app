package com.vcole.moderntodolist.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.vcole.moderntodolist.data.ItemsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

/**
 * ViewModel to retrieve all items from Room as a Flow
 */
class HomeViewModel(
    repository: ItemsRepository
) : ViewModel() {

    // Expose a StateFlow of HomeUiState
    val homeUiState: StateFlow<HomeUiState> = repository.getAllItemsStream()
        .map { items -> HomeUiState(itemList = items) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState()
        )
}

/**
 * Ui State for HomeScreen
 */
data class HomeUiState(val itemList: List<com.vcole.moderntodolist.data.Item> = listOf())

/**
 * Factory to create HomeViewModel with a repository
 */
class HomeViewModelFactory(
    private val repository: ItemsRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
