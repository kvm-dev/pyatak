package ru.mykvm.authorization.imp

import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import ru.mykvm.authorization.imp.data.local.AuthorizationLocalDataSource
import ru.mykvm.authorization.imp.data.network.AuthorizationNetworkDataSource
import ru.mykvm.authorization.imp.data.repository.AuthorizationRepositoryImpl
import ru.mykvm.authorization.imp.domain.usecase.UpdateTicketUseCaseImpl
import ru.mykvm.pyatak.base.network.client.KtorNetworkClient
import ru.mykvm.pyatak.base.storage.dao.AvailableTicketsDao
import ru.mykvm.pyatak.base.storage.dao.GameSettingsDao
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class FakeLocalDataSourceForUpdate : AuthorizationLocalDataSource(
    availableTicketsDao = AvailableTicketsDao(database = null),
    gameSettingsDao = GameSettingsDao(database = null)
) {
    var savedQr: String? = "qr_code_test"
    var savedDevice: String? = "Android Device"

    override suspend fun getSavedTicketQr(): String? {
        return savedQr
    }

    override suspend fun getSavedDevice(): String? {
        return savedDevice
    }
}

class UpdateTicketTest {

    @Test
    fun updateTicket_takesTicketQrAndDeviceFromLocalDb_andSendsPostRequest() = runTest {
        val mockJson = """
            {
              "ticketId": 10,
              "ticketQr": "qr_code_test",
              "gameDate": 1735052400,
              "device": "Android Device"
            }
        """.trimIndent()

        val mockEngine = MockEngine { request ->
            assertEquals("https://foolstack.ru/pyatak/update-ticket/", request.url.toString())
            assertEquals("POST", request.method.value)
            respond(
                content = mockJson,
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

        val dataSource = AuthorizationNetworkDataSource(networkClient)
        val localDataSource = FakeLocalDataSourceForUpdate()
        val repository = AuthorizationRepositoryImpl(dataSource, localDataSource)
        val useCase = UpdateTicketUseCaseImpl(repository)

        val result = useCase()
        if (result.isFailure) {
            result.exceptionOrNull()?.printStackTrace()
        }
        assertTrue(result.isSuccess)

        val ticket = result.getOrNull()!!
        assertEquals(10, ticket.ticketId)
        assertEquals("qr_code_test", ticket.ticketQr)
        assertEquals(1735052400L, ticket.gameDate)
        assertEquals("Android Device", ticket.device)
    }
}
