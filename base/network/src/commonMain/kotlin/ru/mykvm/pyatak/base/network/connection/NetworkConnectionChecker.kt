package ru.mykvm.pyatak.base.network.connection

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.http.HttpStatusCode
import ru.mykvm.pyatak.base.network.BaseUrl.baseUrl

interface NetworkConnectionChecker {
    suspend fun isNetworkAvailable(): Boolean
}

class NetworkConnectionCheckerImpl(
    private val httpClient: HttpClient
) : NetworkConnectionChecker {

    override suspend fun isNetworkAvailable(): Boolean {
        return try {
            val response = httpClient.get(NETWORK_CHECK_URL)
            response.status == HttpStatusCode.OK
        } catch (_: Throwable) {
            false
        }
    }

    companion object {
        const val NETWORK_CHECK_URL = "${baseUrl}network/"
    }
}
