package com.example.productcatalog.data.remote



import kotlin.coroutines.cancellation.CancellationException


inline fun <T> safeApiCall(block: () -> T): Result<T> = try {
    Result.success(block())
} catch (e: CancellationException) {
    throw e
} catch (e: Exception) {
    Result.failure(e)
}
