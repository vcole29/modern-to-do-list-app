package com.vcole.moderntodolist.data

import com.vcole.moderntodolist.data.ItemsRepository
import com.vcole.moderntodolist.data.OfflineItemsRepository
import android.content.Context

/**
 * App container for Dependency injection.
 */
interface AppContainer {
    val itemsRepository: ItemsRepository
}

/**
 * [AppContainer] implementation that provides instance of [OfflineItemsRepository]
 */
class AppDataContainer(private val context: Context) : AppContainer {
    /**
     * Implementation for [ItemsRepository]
     */
    override val itemsRepository: ItemsRepository by lazy {
        OfflineItemsRepository(ToDoListDatabase.getDatabase(context).itemDao())
    }
}
