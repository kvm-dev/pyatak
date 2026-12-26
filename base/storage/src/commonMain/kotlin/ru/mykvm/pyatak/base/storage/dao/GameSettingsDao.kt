package ru.mykvm.pyatak.base.storage.dao

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToOneOrNull
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import ru.mykvm.pyatak.base.storage.db.AppDatabase
import ru.mykvm.pyatak.base.storage.db.GameSettings

open class GameSettingsDao(
    private val database: AppDatabase? = null
) {
    private val queries get() = database?.databaseQueries ?: error("No database provided")

    open fun observeSettings(): Flow<GameSettings?> =
        queries.selectGameSettings()
            .asFlow()
            .mapToOneOrNull(Dispatchers.IO)

    open suspend fun getSettings(): GameSettings? = withContext(Dispatchers.IO) {
        queries.selectGameSettings().executeAsOneOrNull()
    }

    open suspend fun saveSettings(
        ticketQR: String,
        userName: String,
        stage: String,
        gameDate: String
    ) = withContext(Dispatchers.IO) {
        queries.insertGameSettings(
            ticketQR = ticketQR,
            userName = userName,
            stage = stage,
            gameDate = gameDate
        )
    }

    open suspend fun updateStage(ticketId: Int, newStage: String) = withContext(Dispatchers.IO) {
        queries.updateStage(stage = newStage, ticketId = ticketId)
    }

    open suspend fun clear() = withContext(Dispatchers.IO) {
        queries.clearGameSettings()
    }
}
