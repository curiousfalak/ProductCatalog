package com.example.productcatalog.domain.model



enum class SortOption {
    DEFAULT,
    PRICE_LOW_TO_HIGH,
    PRICE_HIGH_TO_LOW,
    RATING,
}

fun List<Product>.sortedByOption(option: SortOption): List<Product> = when (option) {
    SortOption.DEFAULT -> this
    SortOption.PRICE_LOW_TO_HIGH -> sortedBy { it.discountedPrice }
    SortOption.PRICE_HIGH_TO_LOW -> sortedByDescending { it.discountedPrice }
    SortOption.RATING -> sortedByDescending { it.rating }
}
