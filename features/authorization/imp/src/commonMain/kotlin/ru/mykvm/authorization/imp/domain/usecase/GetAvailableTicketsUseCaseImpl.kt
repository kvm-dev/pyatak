package ru.mykvm.authorization.imp.domain.usecase

import ru.mykvm.authorization.api.domain.usecase.GetAvailableTicketsUseCase
import ru.mykvm.authorization.api.model.TicketModel
import ru.mykvm.authorization.imp.data.repository.AuthorizationRepository

class GetAvailableTicketsUseCaseImpl(
    private val repository: AuthorizationRepository
) : GetAvailableTicketsUseCase {
    override suspend operator fun invoke(isNetworkAvailable: Boolean): Result<List<TicketModel>> {
        return repository.getAvailableTickets(isNetworkAvailable)
    }
}
