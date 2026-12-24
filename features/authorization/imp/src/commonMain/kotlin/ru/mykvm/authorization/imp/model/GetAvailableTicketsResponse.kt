package ru.mykvm.authorization.imp.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class GetAvailableTicketsResponse(
    @SerialName("ticketId") val ticketId: Int,
    @SerialName("ticketQr") val ticketQr: String,
    @SerialName("gameDate") val gameDate: Long,
    @SerialName("device") val device: String? = null
)
