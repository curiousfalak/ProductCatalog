package com.example.productcatalog.presentation.util

import androidx.annotation.StringRes
import com.example.productcatalog.R
import retrofit2.HttpException
import java.io.IOException

enum class UiError(@StringRes val messageRes: Int) {
    NETWORK(R.string.error_network),
    SERVER(R.string.error_server),
    UNKNOWN(R.string.error_unknown),
}

fun Throwable.toUiError(): UiError = when (this) {
    is IOException -> UiError.NETWORK
    is HttpException -> UiError.SERVER
    else -> UiError.UNKNOWN
}
