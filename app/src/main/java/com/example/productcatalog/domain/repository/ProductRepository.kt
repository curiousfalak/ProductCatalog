package com.example.productcatalog.domain.repository



import com.example.productcatalog.domain.model.Category
import com.example.productcatalog.domain.model.Product

interface ProductRepository {

    suspend fun getProducts(query: String, categorySlug: String?): Result<List<Product>>

    suspend fun getProduct(id: Int): Result<Product>

    suspend fun getCategories(): Result<List<Category>>
}
