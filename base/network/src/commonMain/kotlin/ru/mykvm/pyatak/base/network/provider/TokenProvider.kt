package ru.mykvm.pyatak.base.network.provider

interface TokenProvider {
    suspend fun getToken(): String?
    suspend fun refreshToken(): String? = null
}

class DefaultTokenProvider(
    private val tokenGetter: (suspend () -> String?)? = null,
    private val tokenRefresher: (suspend () -> String?)? = null
) : TokenProvider {
    override suspend fun getToken(): String? = tokenGetter?.invoke()
    override suspend fun refreshToken(): String? = tokenRefresher?.invoke()
}
