package ru.mykvm.authorization.imp.domain.usecase

import ru.mykvm.authorization.api.domain.usecase.UpdateTicketUseCase
import ru.mykvm.authorization.api.model.TicketModel
import ru.mykvm.authorization.imp.data.repository.AuthorizationRepository

class UpdateTicketUseCaseImpl(
    private val repository: AuthorizationRepository
) : UpdateTicketUseCase {
    override suspend operator fun invoke(): Result<TicketModel> {
        return repository.updateTicket()
    }
}
