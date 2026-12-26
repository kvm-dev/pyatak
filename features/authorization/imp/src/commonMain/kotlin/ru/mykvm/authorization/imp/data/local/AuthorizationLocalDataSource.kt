package ru.mykvm.authorization.imp.data.local

import ru.mykvm.pyatak.base.storage.dao.AvailableTicketsDao
import ru.mykvm.pyatak.base.storage.dao.GameSettingsDao
import ru.mykvm.pyatak.base.storage.db.AvailableTicket

open class AuthorizationLocalDataSource(
    private val availableTicketsDao: AvailableTicketsDao,
    private val gameSettingsDao: GameSettingsDao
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

    open suspend fun getSavedTicketQr(): String? {
        val settings = gameSettingsDao.getSettings()
        if (!settings?.ticketQR.isNullOrBlank()) {
            return settings.ticketQR
        }
        return availableTicketsDao.getAllTickets().firstOrNull()?.ticketQr
    }

    open suspend fun getSavedDevice(): String? {
        return availableTicketsDao.getAllTickets().firstOrNull()?.device
    }
}
