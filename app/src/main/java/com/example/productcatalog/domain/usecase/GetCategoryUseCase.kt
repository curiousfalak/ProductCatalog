package com.example.productcatalog.domain.usecase

import com.example.productcatalog.domain.model.Category
import com.example.productcatalog.domain.repository.ProductRepository
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: ProductRepository,
) {
    suspend operator fun invoke(): Result<List<Category>> = repository.getCategories()
}
