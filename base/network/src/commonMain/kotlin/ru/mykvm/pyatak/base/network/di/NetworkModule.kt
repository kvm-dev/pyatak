package ru.mykvm.pyatak.base.network.di

import org.koin.core.qualifier.named
import org.koin.dsl.module
import ru.mykvm.pyatak.base.network.client.KtorHttpClientFactory
import ru.mykvm.pyatak.base.network.client.KtorNetworkClient
import ru.mykvm.pyatak.base.network.client.NetworkClient
import ru.mykvm.pyatak.base.network.provider.DefaultTokenProvider
import ru.mykvm.pyatak.base.network.provider.TokenProvider
import kotlin.coroutines.EmptyCoroutineContext.get

val QUALIFIER_AUTHORIZED_HTTP_CLIENT = named("AuthorizedHttpClient")
val QUALIFIER_UNAUTHORIZED_HTTP_CLIENT = named("UnauthorizedHttpClient")

val networkModule = module {
    single<TokenProvider> { DefaultTokenProvider() }

    single(QUALIFIER_UNAUTHORIZED_HTTP_CLIENT) {
        KtorHttpClientFactory.createUnauthorizedClient()
    }

    single(QUALIFIER_AUTHORIZED_HTTP_CLIENT) {
        KtorHttpClientFactory.createAuthorizedClient(
            tokenProvider = get()
        )
    }

    single<NetworkClient> {
        KtorNetworkClient(
            authorizedClient = get(QUALIFIER_AUTHORIZED_HTTP_CLIENT),
            unauthorizedClient = get(QUALIFIER_UNAUTHORIZED_HTTP_CLIENT)
        )
    }
}
