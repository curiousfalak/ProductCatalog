package com.example.productcatalog.presentation.productlist

import com.example.productcatalog.domain.model.Category
import com.example.productcatalog.domain.model.Product
import com.example.productcatalog.domain.model.SortOption
import com.example.productcatalog.presentation.util.UiError

data class ProductListUiState(
    val query: String = "",
    val selectedCategory: String? = null,
    val categories: List<Category> = emptyList(),
    val sort: SortOption = SortOption.DEFAULT,
    val products: List<Product> = emptyList(),
    val isLoading: Boolean = true,
    val error: UiError? = null,
)
