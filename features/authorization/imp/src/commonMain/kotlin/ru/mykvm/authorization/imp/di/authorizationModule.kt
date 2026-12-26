package ru.mykvm.authorization.imp.di

import org.koin.dsl.module
import ru.mykvm.authorization.api.domain.usecase.GetAvailableTicketsUseCase
import ru.mykvm.authorization.api.domain.usecase.UpdateTicketUseCase
import ru.mykvm.authorization.imp.data.local.AuthorizationLocalDataSource
import ru.mykvm.authorization.imp.data.network.AuthorizationNetworkDataSource
import ru.mykvm.authorization.imp.data.repository.AuthorizationRepository
import ru.mykvm.authorization.imp.data.repository.AuthorizationRepositoryImpl
import ru.mykvm.authorization.imp.domain.usecase.GetAvailableTicketsUseCaseImpl
import ru.mykvm.authorization.imp.domain.usecase.UpdateTicketUseCaseImpl

val authorizationModule = module {
    single { AuthorizationNetworkDataSource(get()) }
    single { AuthorizationLocalDataSource(get(), get()) }
    single<AuthorizationRepository> { AuthorizationRepositoryImpl(get(), get()) }
    factory<GetAvailableTicketsUseCase> { GetAvailableTicketsUseCaseImpl(get()) }
    factory<UpdateTicketUseCase> { UpdateTicketUseCaseImpl(get()) }
}
