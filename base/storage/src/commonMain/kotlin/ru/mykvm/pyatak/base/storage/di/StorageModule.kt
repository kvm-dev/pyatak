package ru.mykvm.pyatak.base.storage.di

import app.cash.sqldelight.adapter.primitive.IntColumnAdapter
import org.koin.core.module.Module
import org.koin.dsl.module
import ru.mykvm.pyatak.base.storage.DatabaseDriverFactory
import ru.mykvm.pyatak.base.storage.dao.AvailableTicketsDao
import ru.mykvm.pyatak.base.storage.dao.CharacterDao
import ru.mykvm.pyatak.base.storage.dao.GameSettingsDao
import ru.mykvm.pyatak.base.storage.dao.InventoryDao
import ru.mykvm.pyatak.base.storage.db.AppDatabase
import ru.mykvm.pyatak.base.storage.db.AvailableTicket
import ru.mykvm.pyatak.base.storage.db.Character
import ru.mykvm.pyatak.base.storage.db.GameSettings
import ru.mykvm.pyatak.base.storage.db.Inventory

expect val platformStorageModule: Module

val storageModule = module {
    includes(platformStorageModule)

    single {
        val driver = get<DatabaseDriverFactory>().createDriver()
        AppDatabase(
            driver = driver,
            GameSettingsAdapter = GameSettings.Adapter(
                ticketIdAdapter = IntColumnAdapter
            ),
            CharacterAdapter = Character.Adapter(
                userIdAdapter = IntColumnAdapter,
                communicationAdapter = IntColumnAdapter,
                enduranceAdapter = IntColumnAdapter,
                healthAdapter = IntColumnAdapter,
                luckAdapter = IntColumnAdapter,
                tradeAdapter = IntColumnAdapter,
                moneyAdapter = IntColumnAdapter
            ),
            InventoryAdapter = Inventory.Adapter(
                itemIdAdapter = IntColumnAdapter,
                ItemCountAdapter = IntColumnAdapter,
                ItemDefaultCostAdapter = IntColumnAdapter
            ),
            AvailableTicketAdapter = AvailableTicket.Adapter(
                ticketIdAdapter = IntColumnAdapter
            )
        )
    }

    single { GameSettingsDao(get()) }
    single { CharacterDao(get()) }
    single { InventoryDao(get()) }
    single { AvailableTicketsDao(get()) }
}