package ru.mykvm.pyatak.base.storage.dao

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import ru.mykvm.pyatak.base.storage.db.AppDatabase
import ru.mykvm.pyatak.base.storage.db.AvailableTicket

open class AvailableTicketsDao(
    private val database: AppDatabase? = null
) {
    private val queries get() = database?.databaseQueries ?: error("No database provided")

    open suspend fun getAllTickets(): List<AvailableTicket> = withContext(Dispatchers.IO) {
        queries.selectAllAvailableTickets().executeAsList()
    }

    open suspend fun replaceAllTickets(tickets: List<AvailableTicket>) = withContext(Dispatchers.IO) {
        queries.transaction {
            queries.deleteAllAvailableTickets()
            tickets.forEach { ticket ->
                queries.insertOrReplaceAvailableTicket(
                    ticketId = ticket.ticketId,
                    ticketQr = ticket.ticketQr,
                    gameDate = ticket.gameDate,
                    device = ticket.device
                )
            }
        }
    }

    open suspend fun clearTickets() = withContext(Dispatchers.IO) {
        queries.deleteAllAvailableTickets()
    }
}
