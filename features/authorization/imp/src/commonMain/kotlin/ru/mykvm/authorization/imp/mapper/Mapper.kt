package ru.mykvm.authorization.imp.mapper

import ru.mykvm.authorization.api.model.TicketModel
import ru.mykvm.authorization.imp.model.GetAvailableTicketsResponse
import ru.mykvm.pyatak.base.storage.db.AvailableTicket
import kotlin.jvm.JvmName

object Mapper{
    fun GetAvailableTicketsResponse.toDomain(): TicketModel {
        return TicketModel(
            ticketId = ticketId,
            ticketQr = ticketQr,
            gameDate = gameDate,
            device = device ?: ""
        )
    }

    fun GetAvailableTicketsResponse.toDb(): AvailableTicket {
        return AvailableTicket(
            ticketId = ticketId,
            ticketQr = ticketQr,
            gameDate = gameDate,
            device = device ?: ""
        )
    }

    fun AvailableTicket.toDomain(): TicketModel {
        return TicketModel(
            ticketId = ticketId,
            ticketQr = ticketQr,
            gameDate = gameDate,
            device = device
        )
    }

    @JvmName("dtoListToDomain")
    fun List<GetAvailableTicketsResponse>.toDomain(): List<TicketModel> {
        return map { it.toDomain() }
    }

    fun List<GetAvailableTicketsResponse>.toDb(): List<AvailableTicket> {
        return map { it.toDb() }
    }

    @JvmName("dbListToDomain")
    fun List<AvailableTicket>.toDomain(): List<TicketModel> {
        return map { it.toDomain() }
    }
}