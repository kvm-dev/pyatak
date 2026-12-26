package ru.mykvm.authorization.api.domain.usecase

import ru.mykvm.authorization.api.model.TicketModel

interface UpdateTicketUseCase {
    suspend operator fun invoke(): Result<TicketModel>
}
