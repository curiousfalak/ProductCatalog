package com.example.productcatalog.presentation.util

import java.util.Locale

fun Double.asPrice(): String = String.format(Locale.US, "$%.2f", this)

fun Double.asRating(): String = String.format(Locale.US, "%.1f", this)
