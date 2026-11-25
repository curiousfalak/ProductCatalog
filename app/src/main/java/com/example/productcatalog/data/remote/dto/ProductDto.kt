package com.example.productcatalog.data.remote.dto



import kotlinx.serialization.Serializable

@Serializable
data class ProductsResponseDto(
    val products: List<ProductDto> = emptyList(),
    val total: Int = 0,
)

@Serializable
data class ProductDto(
    val id: Int,
    val title: String,
    val description: String = "",
    val category: String = "",
    val price: Double = 0.0,
    val discountPercentage: Double = 0.0,
    val rating: Double = 0.0,
    val stock: Int = 0,
    val brand: String? = null,
    val tags: List<String> = emptyList(),
    val thumbnail: String = "",
    val images: List<String> = emptyList(),
    val reviews: List<ReviewDto> = emptyList(),
)

@Serializable
data class ReviewDto(
    val rating: Int = 0,
    val comment: String = "",
    val reviewerName: String = "",
)

@Serializable
data class CategoryDto(
    val slug: String,
    val name: String,
)
