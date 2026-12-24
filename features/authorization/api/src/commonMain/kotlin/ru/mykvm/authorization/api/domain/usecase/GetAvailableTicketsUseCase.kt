package ru.mykvm.authorization.api.domain.usecase

import ru.mykvm.authorization.api.model.TicketModel

interface GetAvailableTicketsUseCase {
    suspend operator fun invoke(isNetworkAvailable: Boolean = true): Result<List<TicketModel>>
}
