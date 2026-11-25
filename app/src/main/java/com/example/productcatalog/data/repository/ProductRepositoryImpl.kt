package com.example.productcatalog.data.repository



import com.example.productcatalog.data.mapper.toDomain
import com.example.productcatalog.data.remote.ProductApi
import com.example.productcatalog.data.remote.safeApiCall
import com.example.productcatalog.domain.model.Category
import com.example.productcatalog.domain.model.Product
import com.example.productcatalog.domain.repository.ProductRepository

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepositoryImpl @Inject constructor(
    private val api: ProductApi,
) : ProductRepository {

    @Volatile
    private var cachedCategories: List<Category>? = null

    override suspend fun getProducts(query: String, categorySlug: String?): Result<List<Product>> =
        safeApiCall {
            val dtos = when {
                query.isNotBlank() -> api.searchProducts(query).products
                    .let { list -> if (categorySlug != null) list.filter { it.category == categorySlug } else list }
                categorySlug != null -> api.getProductsByCategory(categorySlug).products
                else -> api.getProducts().products
            }
            dtos.map { it.toDomain() }
        }

    override suspend fun getProduct(id: Int): Result<Product> =
        safeApiCall { api.getProduct(id).toDomain() }

    override suspend fun getCategories(): Result<List<Category>> {
        cachedCategories?.let { return Result.success(it) }
        return safeApiCall { api.getCategories().map { it.toDomain() } }
            .onSuccess { cachedCategories = it }
    }
}
