package ru.mykvm.pyatak.base.storage.dao

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import ru.mykvm.pyatak.base.storage.db.AppDatabase
import ru.mykvm.pyatak.base.storage.db.Inventory

class InventoryDao(database: AppDatabase) {
    private val queries = database.databaseQueries

    fun observeInventory(): Flow<List<Inventory>> =
        queries.selectAllInventory()
            .asFlow()
            .mapToList(Dispatchers.IO)

    suspend fun getAllItems(): List<Inventory> = withContext(Dispatchers.IO) {
        queries.selectAllInventory().executeAsList()
    }

    suspend fun getItemById(itemId: Int): Inventory? = withContext(Dispatchers.IO) {
        queries.selectInventoryById(itemId).executeAsOneOrNull()
    }

    suspend fun getItemByQr(qr: String): Inventory? = withContext(Dispatchers.IO) {
        queries.selectInventoryByQr(qr).executeAsOneOrNull()
    }

    suspend fun addItem(
        name: String,
        count: Int,
        qr: String,
        type: String,
        defaultCost: Int = 0
    ) = withContext(Dispatchers.IO) {
        queries.insertInventoryItem(
            ItemName = name,
            ItemCount = count,
            ItemQr = qr,
            itemType = type,
            ItemDefaultCost = defaultCost
        )
    }

    suspend fun updateItemCount(itemId: Int, newCount: Int) = withContext(Dispatchers.IO) {
        if (newCount <= 0) {
            queries.deleteInventoryItemById(itemId)
        } else {
            queries.updateItemCount(ItemCount = newCount, itemId = itemId)
        }
    }

    suspend fun deleteItem(itemId: Int) = withContext(Dispatchers.IO) {
        queries.deleteInventoryItemById(itemId)
    }

    suspend fun clear() = withContext(Dispatchers.IO) {
        queries.clearInventory()
    }
}