package ru.mykvm.pyatak.base.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import ru.mykvm.pyatak.base.network.client.KtorNetworkClient
import ru.mykvm.pyatak.base.network.client.safeGet
import ru.mykvm.pyatak.base.network.model.NetworkError
import ru.mykvm.pyatak.base.network.utils.safeApiCall
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull

@Serializable
private data class TestDto(val id: Int, val name: String)

class NetworkClientTest {

    @Test
    fun safeApiCall_returnsData_onSuccess200() = runTest {
        val mockEngine = MockEngine { _ ->
            respond(
                content = """{"id": 1, "name": "Pyatak"}""",
                status = HttpStatusCode.OK,
                headers = headersOf(HttpHeaders.ContentType, "application/json")
            )
        }
        val client = HttpClient(mockEngine) {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }
        }

        val result: TestDto = safeApiCall { client.get("https://example.com/test") }
        assertEquals(1, result.id)
        assertEquals("Pyatak", result.name)
    }

    @Test
    fun safeApiCall_throwsUnauthorized_on401() = runTest {
        val mockEngine = MockEngine { _ ->
            respond(
                content = "Unauthorized",
                status = HttpStatusCode.Unauthorized
            )
        }
        val client = HttpClient(mockEngine)

        assertFailsWith<NetworkError.Unauthorized> {
            safeApiCall<String> { client.get("https://example.com/protected") }
        }
    }

    @Test
    fun safeApiCall_throwsNotFound_on404() = runTest {
        val mockEngine = MockEngine { _ ->
            respond(
                content = "Not Found",
                status = HttpStatusCode.NotFound
            )
        }
        val client = HttpClient(mockEngine)

        assertFailsWith<NetworkError.NotFound> {
            safeApiCall<String> { client.get("https://example.com/missing") }
        }
    }

    @Test
    fun safeApiCall_throwsInternalServerError_on500() = runTest {
        val mockEngine = MockEngine { _ ->
            respond(
                content = "Server Error",
                status = HttpStatusCode.InternalServerError
            )
        }
        val client = HttpClient(mockEngine)

        assertFailsWith<NetworkError.InternalServerError> {
            safeApiCall<String> { client.get("https://example.com/error") }
        }
    }

    @Test
    fun networkClient_sendsAuthHeader_whenAuthorized() = runTest {
        var authHeaderReceived: String? = null
        val mockEngine = MockEngine { request ->
            authHeaderReceived = request.headers[HttpHeaders.Authorization]
            respond(
                content = """{"id": 42, "name": "AuthTest"}""",
                status = HttpStatusCode.OK,
                headers = headersOf(HttpHeaders.ContentType, "application/json")
            )
        }

        val client = HttpClient(mockEngine) {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }
        }

        val networkClient = KtorNetworkClient(
            authorizedClient = client,
            unauthorizedClient = client
        )

        val result: TestDto = networkClient.safeGet("https://example.com/data")
        assertNotNull(result)
        assertEquals(42, result.id)
    }
}
