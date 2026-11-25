package com.example.productcatalog.domain.model



data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
    val discountPercentage: Double,
    val rating: Double,
    val stock: Int,
    val brand: String?,
    val tags: List<String>,
    val thumbnail: String,
    val images: List<String>,
    val reviews: List<Review>,
) {
    val hasDiscount: Boolean get() = discountPercentage >= 1.0
    val discountedPrice: Double get() = price * (1 - discountPercentage / 100.0)
    val isInStock: Boolean get() = stock > 0
}

data class Review(
    val rating: Int,
    val comment: String,
    val reviewerName: String,
)
