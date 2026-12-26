package ru.mykvm.authorization.imp.data.network

import ru.mykvm.authorization.imp.data.network.Api.GET_TICKETS
import ru.mykvm.authorization.imp.data.network.Api.UPDATE_TICKET
import ru.mykvm.authorization.imp.model.GetAvailableTicketsResponse
import ru.mykvm.authorization.imp.model.UpdateTicketRequestDto
import ru.mykvm.pyatak.base.network.client.NetworkClient
import ru.mykvm.pyatak.base.network.client.safeGet
import ru.mykvm.pyatak.base.network.client.safePost

class AuthorizationNetworkDataSource(
    private val networkClient: NetworkClient
) {
    suspend fun getAvailableTickets(): List<GetAvailableTicketsResponse> {
        return networkClient.safeGet(
            urlString = GET_TICKETS,
            isAuthorized = false
        )
    }

    suspend fun updateTicket(ticketQr: String, device: String): GetAvailableTicketsResponse {
        val request = UpdateTicketRequestDto(ticketQr = ticketQr, device = device)
        return networkClient.safePost(
            urlString = UPDATE_TICKET,
            body = request,
            isAuthorized = false
        )
    }
}
