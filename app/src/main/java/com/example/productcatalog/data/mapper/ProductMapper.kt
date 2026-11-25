package com.example.productcatalog.data.mapper
import com.example.productcatalog.data.remote.dto.CategoryDto
import com.example.productcatalog.data.remote.dto.ProductDto
import com.example.productcatalog.data.remote.dto.ReviewDto
import com.example.productcatalog.domain.model.Category
import com.example.productcatalog.domain.model.Product
import com.example.productcatalog.domain.model.Review


fun ProductDto.toDomain(): Product = Product(
    id = id,
    title = title,
    description = description,
    category = category,
    price = price,
    discountPercentage = discountPercentage,
    rating = rating,
    stock = stock,
    brand = brand,
    tags = tags,
    thumbnail = thumbnail,
    images = images.ifEmpty { listOfNotNull(thumbnail.takeIf { it.isNotBlank() }) },
    reviews = reviews.map { it.toDomain() },
)

fun ReviewDto.toDomain(): Review = Review(
    rating = rating,
    comment = comment,
    reviewerName = reviewerName,
)

fun CategoryDto.toDomain(): Category = Category(slug = slug, name = name)
