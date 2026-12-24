package ru.mykvm.authorization.api.model

data class TicketModel(
    val ticketId: Int,
    val ticketQr: String,
    val gameDate: Long,
    val device: String
)
