package ru.mykvm.authorization.imp.data.network

import ru.mykvm.pyatak.base.network.BaseUrl.baseUrl

object Api{
    const val GET_TICKETS = "${baseUrl}pyatak/get-tickets/"
    const val UPDATE_TICKET = "${baseUrl}pyatak/update-ticket/"
}
