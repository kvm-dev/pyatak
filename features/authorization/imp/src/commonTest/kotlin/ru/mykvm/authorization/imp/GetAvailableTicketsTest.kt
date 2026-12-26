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
import ru.mykvm.authorization.imp.domain.usecase.GetAvailableTicketsUseCaseImpl
import ru.mykvm.pyatak.base.network.client.KtorNetworkClient
import ru.mykvm.pyatak.base.storage.dao.AvailableTicketsDao
import ru.mykvm.pyatak.base.storage.dao.GameSettingsDao
import ru.mykvm.pyatak.base.storage.db.AvailableTicket
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class FakeLocalDataSource : AuthorizationLocalDataSource(
    availableTicketsDao = AvailableTicketsDao(database = null),
    gameSettingsDao = GameSettingsDao(database = null)
) {
    private val memoryStorage = mutableListOf<AvailableTicket>()

    override suspend fun getTickets(): List<AvailableTicket> {
        return memoryStorage
    }

    override suspend fun saveTickets(tickets: List<AvailableTicket>) {
        memoryStorage.clear()
        memoryStorage.addAll(tickets)
    }

    override suspend fun clearTickets() {
        memoryStorage.clear()
    }
}

class GetAvailableTicketsTest {

    @Test
    fun getAvailableTickets_networkAvailable_fetchesFromNetworkAndSavesToLocal() = runTest {
        val mockJson = """
            [
              {
                "ticketId": 1,
                "ticketQr": "some_qr_data_here",
                "gameDate": 1735052400,
                "device": "iPhone 15"
              },
              {
                "ticketId": 2,
                "ticketQr": "another_qr_code",
                "gameDate": 1735138800,
                "device": "Android"
              }
            ]
        """.trimIndent()

        val mockEngine = MockEngine { request ->
            assertEquals("https://foolstack.ru/pyatak/get-tickets/", request.url.toString())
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
        val localDataSource = FakeLocalDataSource()
        val repository = AuthorizationRepositoryImpl(dataSource, localDataSource)
        val useCase = GetAvailableTicketsUseCaseImpl(repository)

        // 1. Из сети (isNetworkAvailable = true)
        val result = useCase(isNetworkAvailable = true)
        assertTrue(result.isSuccess)

        val tickets = result.getOrNull()!!
        assertEquals(2, tickets.size)

        assertEquals(1, tickets[0].ticketId)
        assertEquals("some_qr_data_here", tickets[0].ticketQr)
        assertEquals(1735052400L, tickets[0].gameDate)
        assertEquals("iPhone 15", tickets[0].device)

        assertEquals(2, tickets[1].ticketId)
        assertEquals("another_qr_code", tickets[1].ticketQr)
        assertEquals(1735138800L, tickets[1].gameDate)
        assertEquals("Android", tickets[1].device)

        // 2. Из локальной БД (isNetworkAvailable = false)
        val localResult = useCase(isNetworkAvailable = false)
        assertTrue(localResult.isSuccess)
        val localTickets = localResult.getOrNull()!!
        assertEquals(2, localTickets.size)
        assertEquals(1, localTickets[0].ticketId)
    }
}
