package com.slothy.core.network

sealed class NetworkResult<out T> {
    data class Success<out T>(val data: T) : NetworkResult<T>()
    data class Error(val code: Int, val message: String) : NetworkResult<Nothing>()
    data class Exception(val throwable: Throwable) : NetworkResult<Nothing>()
}

suspend fun <T : Any> handleApi(
    execute: suspend () -> T
): NetworkResult<T> {
    return try {
        NetworkResult.Success(execute())
    } catch (e: retrofit2.HttpException) {
        NetworkResult.Error(e.code(), e.message ?: "Unknown HTTP error")
    } catch (e: java.io.IOException) {
        NetworkResult.Exception(e)
    } catch (e: Exception) {
        NetworkResult.Exception(e)
    }
}
