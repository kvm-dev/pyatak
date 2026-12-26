package ru.mykvm.pyatak.base.network.client

import io.ktor.client.HttpClient
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import ru.mykvm.pyatak.base.network.utils.safeApiCall

interface NetworkClient {
    val authorizedClient: HttpClient
    val unauthorizedClient: HttpClient

    fun getClient(isAuthorized: Boolean): HttpClient =
        if (isAuthorized) authorizedClient else unauthorizedClient
}

class KtorNetworkClient(
    override val authorizedClient: HttpClient,
    override val unauthorizedClient: HttpClient
) : NetworkClient

suspend inline fun <reified T> NetworkClient.safeGet(
    urlString: String,
    isAuthorized: Boolean = true,
    noinline block: (HttpRequestBuilder.() -> Unit)? = null
): T = safeApiCall {
    getClient(isAuthorized).get(urlString) {
        block?.invoke(this)
    }
}

suspend inline fun <reified T, reified Body : Any> NetworkClient.safePost(
    urlString: String,
    body: Body? = null,
    isAuthorized: Boolean = true,
    noinline block: (HttpRequestBuilder.() -> Unit)? = null
): T = safeApiCall {
    getClient(isAuthorized).post(urlString) {
        body?.let {
            setBody(it)
            contentType(ContentType.Application.Json)
        }
        block?.invoke(this)
    }
}

suspend inline fun <reified T, reified Body : Any> NetworkClient.safePut(
    urlString: String,
    body: Body? = null,
    isAuthorized: Boolean = true,
    noinline block: (HttpRequestBuilder.() -> Unit)? = null
): T = safeApiCall {
    getClient(isAuthorized).put(urlString) {
        body?.let {
            setBody(it)
            contentType(ContentType.Application.Json)
        }
        block?.invoke(this)
    }
}

suspend inline fun <reified T, reified Body : Any> NetworkClient.safePatch(
    urlString: String,
    body: Body? = null,
    isAuthorized: Boolean = true,
    noinline block: (HttpRequestBuilder.() -> Unit)? = null
): T = safeApiCall {
    getClient(isAuthorized).patch(urlString) {
        body?.let {
            setBody(it)
            contentType(ContentType.Application.Json)
        }
        block?.invoke(this)
    }
}

suspend inline fun <reified T> NetworkClient.safeDelete(
    urlString: String,
    isAuthorized: Boolean = true,
    noinline block: (HttpRequestBuilder.() -> Unit)? = null
): T = safeApiCall {
    getClient(isAuthorized).delete(urlString) {
        block?.invoke(this)
    }
}
