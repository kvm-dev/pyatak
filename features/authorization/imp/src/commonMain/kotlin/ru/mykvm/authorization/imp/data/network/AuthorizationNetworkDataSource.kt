package ru.mykvm.authorization.imp.data.network

import ru.mykvm.authorization.imp.data.network.Api.GET_TICKETS
import ru.mykvm.authorization.imp.model.GetAvailableTicketsResponse
import ru.mykvm.pyatak.base.network.client.NetworkClient
import ru.mykvm.pyatak.base.network.client.safeGet

class AuthorizationNetworkDataSource(
    private val networkClient: NetworkClient
) {
    suspend fun getAvailableTickets(): List<GetAvailableTicketsResponse> {
        return networkClient.safeGet(
            urlString = GET_TICKETS,
            isAuthorized = false
        )
    }
}
