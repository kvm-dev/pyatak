package ru.mykvm.pyatak.base.network.model

sealed class NetworkError(
    override val message: String,
    override val cause: Throwable? = null
) : Throwable(message, cause) {
    class BadRequest(message: String = "Request Incorrect", cause: Throwable? = null) : NetworkError(message, cause)
    class Unauthorized(message: String = "Unauthorized", cause: Throwable? = null) : NetworkError(message, cause)
    class Forbidden(message: String = "Access forbidden", cause: Throwable? = null) : NetworkError(message, cause)
    class NotFound(message: String = "Method not found", cause: Throwable? = null) : NetworkError(message, cause)
    class RequestTimeOut(message: String = "Request execution interval exceeded", cause: Throwable? = null) : NetworkError(message, cause)
    class InternalServerError(message: String = "Internal server error", cause: Throwable? = null) : NetworkError(message, cause)
    class ExpectationFailed(message: String = "Header request incorrect", cause: Throwable? = null) : NetworkError(message, cause)
    class TokenExpired(message: String = "User token is expired", cause: Throwable? = null) : NetworkError(message, cause)
    class NoInternet(message: String = "No internet connection", cause: Throwable? = null) : NetworkError(message, cause)
    class Serialization(message: String = "Data serialization error", cause: Throwable? = null) : NetworkError(message, cause)
    class UnknownError(message: String = "Unknown error", cause: Throwable? = null) : NetworkError(message, cause)
}
