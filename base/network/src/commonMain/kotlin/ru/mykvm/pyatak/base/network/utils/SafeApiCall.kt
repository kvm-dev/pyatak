package ru.mykvm.pyatak.base.network.utils

import io.ktor.client.call.body
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.serialization.SerializationException
import ru.mykvm.pyatak.base.network.model.NetworkError

suspend inline fun <reified T> safeApiCall(
    crossinline block: suspend () -> HttpResponse
): T {
    val response = try {
        block()
    } catch (e: UnresolvedAddressException) {
        throw NetworkError.NoInternet("No internet connection", e)
    } catch (e: HttpRequestTimeoutException) {
        throw NetworkError.RequestTimeOut("Request execution interval exceeded", e)
    } catch (e: SerializationException) {
        throw NetworkError.Serialization("Failed to parse response", e)
    } catch (e: NetworkError) {
        throw e
    } catch (e: Throwable) {
        throw NetworkError.UnknownError(e.message ?: "Unknown error", e)
    }

    return handleResponse(response)
}

suspend inline fun <reified T> safeResultApiCall(
    crossinline block: suspend () -> HttpResponse
): Result<T> {
    return try {
        Result.success(safeApiCall<T>(block))
    } catch (e: NetworkError) {
        Result.failure(e)
    } catch (e: Throwable) {
        Result.failure(NetworkError.UnknownError(e.message ?: "Unknown error", e))
    }
}

suspend inline fun <reified T> handleResponse(response: HttpResponse): T {
    val statusCode = response.status.value
    if (statusCode in 200..299) {
        return try {
            response.body<T>()
        } catch (e: SerializationException) {
            throw NetworkError.Serialization("Failed to parse response body: ${e.message}", e)
        } catch (e: Throwable) {
            throw NetworkError.UnknownError("Failed to decode response: ${e.message}", e)
        }
    }

    val errorText = try {
        response.bodyAsText().ifBlank { response.status.description }
    } catch (_: Exception) {
        response.status.description
    }

    when (statusCode) {
        400 -> throw NetworkError.BadRequest(errorText)
        401 -> throw NetworkError.Unauthorized(errorText)
        403 -> throw NetworkError.Forbidden(errorText)
        404 -> throw NetworkError.NotFound(errorText)
        408, 504 -> throw NetworkError.RequestTimeOut(errorText)
        417 -> throw NetworkError.ExpectationFailed(errorText)
        in 500..599 -> throw NetworkError.InternalServerError(errorText)
        else -> throw NetworkError.UnknownError("HTTP $statusCode: $errorText")
    }
}
