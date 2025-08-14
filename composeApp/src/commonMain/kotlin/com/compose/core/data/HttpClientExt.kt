package com.compose.core.data

import com.compose.core.domain.DataError
import com.compose.core.domain.Result
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse



suspend inline fun <reified T> onSafeApiCall(
    execute: () -> HttpResponse
): Result<T, DataError.Remote> {
    val response = try {
        execute()
    } catch (_: Exception) {
        return Result.Error(DataError.Remote.UNKNOWN)
    }

    return responseToResult(response)

}


suspend inline fun <reified T> responseToResult(
    response: HttpResponse
): Result<T, DataError.Remote> {

    return when (response.status.value) {
        in 200..299 -> {
            try {
                Result.Success(response.body<T>())
            } catch (e: Exception) {
                Result.Error(DataError.Remote.SERIALIZATION)
            }
        }

        in 500..599 -> Result.Error(DataError.Remote.SERVER)
        else -> Result.Error(DataError.Remote.UNKNOWN)

    }

}