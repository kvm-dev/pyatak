package ru.mykvm.authorization.imp.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UpdateTicketRequestDto(
    @SerialName("ticketQr") val ticketQr: String,
    @SerialName("device") val device: String
)
