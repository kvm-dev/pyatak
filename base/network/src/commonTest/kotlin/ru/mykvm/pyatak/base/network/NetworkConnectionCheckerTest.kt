package ru.mykvm.pyatak.base.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpStatusCode
import kotlinx.coroutines.test.runTest
import ru.mykvm.pyatak.base.network.connection.NetworkConnectionCheckerImpl
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class NetworkConnectionCheckerTest {

    @Test
    fun isNetworkAvailable_returnsTrue_whenStatus200() = runTest {
        val mockEngine = MockEngine { request ->
            assertEquals("https://foolstack.ru/network/", request.url.toString())
            respond(
                content = "OK",
                status = HttpStatusCode.OK
            )
        }
        val client = HttpClient(mockEngine)
        val checker = NetworkConnectionCheckerImpl(client)

        val isAvailable = checker.isNetworkAvailable()
        assertTrue(isAvailable)
    }

    @Test
    fun isNetworkAvailable_returnsFalse_whenStatus404() = runTest {
        val mockEngine = MockEngine { _ ->
            respond(
                content = "Not Found",
                status = HttpStatusCode.NotFound
            )
        }
        val client = HttpClient(mockEngine)
        val checker = NetworkConnectionCheckerImpl(client)

        val isAvailable = checker.isNetworkAvailable()
        assertFalse(isAvailable)
    }

    @Test
    fun isNetworkAvailable_returnsFalse_onException() = runTest {
        val mockEngine = MockEngine { _ ->
            throw RuntimeException("Network down")
        }
        val client = HttpClient(mockEngine)
        val checker = NetworkConnectionCheckerImpl(client)

        val isAvailable = checker.isNetworkAvailable()
        assertFalse(isAvailable)
    }
}
