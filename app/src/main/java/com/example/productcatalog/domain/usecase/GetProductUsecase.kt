package com.example.productcatalog.domain.usecase



import com.example.productcatalog.domain.model.Product
import com.example.productcatalog.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository,
) {
    suspend operator fun invoke(query: String, categorySlug: String?): Result<List<Product>> =
        repository.getProducts(query.trim(), categorySlug)
}
