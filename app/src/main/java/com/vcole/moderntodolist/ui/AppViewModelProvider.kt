package com.vcole.moderntodolist.ui

import android.app.Application
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.vcole.moderntodolist.ToDoListApplication
import com.vcole.moderntodolist.ui.home.HomeViewModel
import com.vcole.moderntodolist.ui.item.ItemDetailsViewModel
import com.vcole.moderntodolist.ui.item.ItemEditViewModel
import com.vcole.moderntodolist.ui.item.ItemEntryViewModel

/**
 * Provides Factory to create instance of ViewModel for the entire Modern To Do List app
 */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        // Initializer for ItemEditViewModel
        initializer {
            ItemEditViewModel(
                this.createSavedStateHandle()
            )
        }
        // Initializer for ItemEntryViewModel
        initializer {
            ItemEntryViewModel(todoListApplication().container.itemsRepository)
        }

        // Initializer for ItemDetailsViewModel
        initializer {
            ItemDetailsViewModel(
                this.createSavedStateHandle()
            )
        }

// Initializer for HomeViewModel
        initializer {
            HomeViewModel(
                todoListApplication().container.itemsRepository
            )
        }

    }
}

/**
 * Extension function to queries for [Application] object and returns an instance of
 * [ToDoListApplication].
 */
fun CreationExtras.todoListApplication(): ToDoListApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as ToDoListApplication)
