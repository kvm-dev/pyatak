package ru.mykvm.pyatak.base.storage.dao

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToOneOrNull
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import ru.mykvm.pyatak.base.storage.db.AppDatabase
import ru.mykvm.pyatak.base.storage.db.Character

class CharacterDao(database: AppDatabase) {
    private val queries = database.databaseQueries

    fun observeCharacter(): Flow<Character?> =
        queries.selectCharacter()
            .asFlow()
            .mapToOneOrNull(Dispatchers.IO)

    suspend fun getCharacter(): Character? = withContext(Dispatchers.IO) {
        queries.selectCharacter().executeAsOneOrNull()
    }

    suspend fun createCharacter(
        communication: Int,
        endurance: Int,
        health: Int,
        luck: Int,
        trade: Int,
        money: Int
    ) = withContext(Dispatchers.IO) {
        queries.insertCharacter(
            communication = communication,
            endurance = endurance,
            health = health,
            luck = luck,
            trade = trade,
            money = money
        )
    }

    suspend fun updateStats(character: Character) = withContext(Dispatchers.IO) {
        queries.updateCharacterStats(
            communication = character.communication,
            endurance = character.endurance,
            health = character.health,
            luck = character.luck,
            trade = character.trade,
            money = character.money,
            userId = character.userId
        )
    }

    suspend fun updateCommunication(userId: Int, communication: Int) = withContext(Dispatchers.IO) {
        queries.updateCommunication(communication = communication, userId = userId)
    }

    suspend fun updateEndurance(userId: Int, endurance: Int) = withContext(Dispatchers.IO) {
        queries.updateEndurance(endurance = endurance, userId = userId)
    }

    suspend fun updateHealth(userId: Int, health: Int) = withContext(Dispatchers.IO) {
        queries.updateHealth(health = health, userId = userId)
    }

    suspend fun updateLuck(userId: Int, luck: Int) = withContext(Dispatchers.IO) {
        queries.updateLuck(luck = luck, userId = userId)
    }

    suspend fun updateTrade(userId: Int, trade: Int) = withContext(Dispatchers.IO) {
        queries.updateTrade(trade = trade, userId = userId)
    }

    suspend fun updateMoney(userId: Int, money: Int) = withContext(Dispatchers.IO) {
        queries.updateMoney(money = money, userId = userId)
    }

    suspend fun clear() = withContext(Dispatchers.IO) {
        queries.clearCharacter()
    }
}