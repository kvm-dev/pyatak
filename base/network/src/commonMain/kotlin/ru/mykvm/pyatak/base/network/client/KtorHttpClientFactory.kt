package ru.mykvm.pyatak.base.network.client

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import ru.mykvm.pyatak.base.network.engine.createHttpEngine
import ru.mykvm.pyatak.base.network.provider.TokenProvider

object KtorHttpClientFactory {

    fun createUnauthorizedClient(
        baseUrl: String = "",
        enableLogging: Boolean = true
    ): HttpClient {
        return createBaseClient(baseUrl = baseUrl, enableLogging = enableLogging)
    }

    fun createAuthorizedClient(
        tokenProvider: TokenProvider,
        baseUrl: String = "",
        enableLogging: Boolean = true
    ): HttpClient {
        return createBaseClient(baseUrl = baseUrl, enableLogging = enableLogging) {
            install(Auth) {
                bearer {
                    loadTokens {
                        val token = tokenProvider.getToken()
                        if (!token.isNullOrBlank()) {
                            BearerTokens(accessToken = token, refreshToken = "")
                        } else null
                    }
                    refreshTokens {
                        val newToken = tokenProvider.refreshToken()
                        if (!newToken.isNullOrBlank()) {
                            BearerTokens(accessToken = newToken, refreshToken = "")
                        } else null
                    }
                }
            }
        }
    }

    private fun createBaseClient(
        baseUrl: String = "",
        enableLogging: Boolean = true,
        block: (HttpClientConfig<*>.() -> Unit)? = null
    ): HttpClient {
        val engine = createHttpEngine()
        return HttpClient(engine) {
            expectSuccess = false

            install(ContentNegotiation) {
                json(Json {
                    prettyPrint = true
                    isLenient = true
                    ignoreUnknownKeys = true
                    encodeDefaults = true
                })
            }

            install(HttpTimeout) {
                requestTimeoutMillis = 30_000L
                connectTimeoutMillis = 15_000L
                socketTimeoutMillis = 30_000L
            }

            if (enableLogging) {
                install(Logging) {
                    logger = Logger.DEFAULT
                    level = LogLevel.ALL
                }
            }

            defaultRequest {
                if (baseUrl.isNotEmpty()) {
                    url(baseUrl)
                }
                contentType(ContentType.Application.Json)
            }

            block?.invoke(this)
        }
    }
}
