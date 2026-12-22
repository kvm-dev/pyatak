package ru.mykvm.pyatak.base.storage.di

import org.koin.dsl.module
import ru.mykvm.pyatak.base.storage.DatabaseDriverFactory

actual val platformStorageModule = module {
    single { DatabaseDriverFactory() }
}