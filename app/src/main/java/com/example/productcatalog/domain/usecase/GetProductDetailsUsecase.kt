package com.example.productcatalog.domain.usecase

import com.example.productcatalog.domain.model.Product
import com.example.productcatalog.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductDetailUseCase @Inject constructor(
    private val repository: ProductRepository,
) {
    suspend operator fun invoke(id: Int): Result<Product> = repository.getProduct(id)
}
