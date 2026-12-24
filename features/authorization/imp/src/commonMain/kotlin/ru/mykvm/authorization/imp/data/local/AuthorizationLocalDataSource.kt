package ru.mykvm.authorization.imp.data.local

import ru.mykvm.pyatak.base.storage.dao.AvailableTicketsDao
import ru.mykvm.pyatak.base.storage.db.AvailableTicket

open class AuthorizationLocalDataSource(
    private val availableTicketsDao: AvailableTicketsDao
) {
    open suspend fun getTickets(): List<AvailableTicket> {
        return availableTicketsDao.getAllTickets()
    }

    open suspend fun saveTickets(tickets: List<AvailableTicket>) {
        availableTicketsDao.replaceAllTickets(tickets)
    }

    open suspend fun clearTickets() {
        availableTicketsDao.clearTickets()
    }
}
