package ru.mykvm.pyatak.base.network.engine

import io.ktor.client.engine.HttpClientEngine

expect fun createHttpEngine(): HttpClientEngine
