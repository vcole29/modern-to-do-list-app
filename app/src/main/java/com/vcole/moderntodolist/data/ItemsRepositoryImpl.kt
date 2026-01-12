package com.vcole.moderntodolist.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Implementation of [ItemsRepository] using Room [ItemDao].
 */
class ItemsRepositoryImpl(
    private val itemDao: ItemDao
) : ItemsRepository {

    override fun getAllItemsStream(): Flow<List<Item>> {
        // Room already returns a Flow for observing the table
        return itemDao.getAllItems()
    }

    override fun getItemStream(id: Int): Flow<Item?> {
        // Map the Flow from DAO to nullable Item
        return itemDao.getItem(id)
            .map { it } // If the item doesn't exist, Flow will not emit null automatically
    }

    override suspend fun insertItem(item: Item) {
        itemDao.insert(item)
    }

    override suspend fun deleteItem(item: Item) {
        itemDao.delete(item)
    }

    override suspend fun updateItem(item: Item) {
        itemDao.update(item)
    }
}
