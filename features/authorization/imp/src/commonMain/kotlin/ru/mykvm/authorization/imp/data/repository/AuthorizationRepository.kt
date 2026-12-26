package ru.mykvm.authorization.imp.data.repository

import ru.mykvm.authorization.api.model.TicketModel
import ru.mykvm.authorization.imp.data.local.AuthorizationLocalDataSource
import ru.mykvm.authorization.imp.data.network.AuthorizationNetworkDataSource
import ru.mykvm.authorization.imp.mapper.Mapper.toDb
import ru.mykvm.authorization.imp.mapper.Mapper.toDomain

interface AuthorizationRepository {
    suspend fun getAvailableTickets(isNetworkAvailable: Boolean = true): Result<List<TicketModel>>
    suspend fun updateTicket(): Result<TicketModel>
}

class AuthorizationRepositoryImpl(
    private val networkDataSource: AuthorizationNetworkDataSource,
    private val localDataSource: AuthorizationLocalDataSource
) : AuthorizationRepository {
    override suspend fun getAvailableTickets(isNetworkAvailable: Boolean): Result<List<TicketModel>> {
        return runCatching {
            if (isNetworkAvailable) {
                val dtos = networkDataSource.getAvailableTickets()
                localDataSource.saveTickets(dtos.toDb())
                dtos.toDomain()
            } else {
                val localTickets = localDataSource.getTickets()
                localTickets.toDomain()
            }
        }
    }

    override suspend fun updateTicket(): Result<TicketModel> {
        return runCatching {
            val ticketQr = localDataSource.getSavedTicketQr()
                ?: throw IllegalStateException("Ticket QR not found in local database")
            val device = localDataSource.getSavedDevice()
                ?: "Unknown Device"

            val responseDto = networkDataSource.updateTicket(ticketQr = ticketQr, device = device)
            responseDto.toDomain()
        }
    }
}
