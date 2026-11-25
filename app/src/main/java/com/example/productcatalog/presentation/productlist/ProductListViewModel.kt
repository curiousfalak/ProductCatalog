package com.example.productcatalog.presentation.productlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.productcatalog.domain.model.Product
import com.example.productcatalog.domain.model.SortOption
import com.example.productcatalog.domain.model.sortedByOption
import com.example.productcatalog.domain.usecase.GetCategoriesUseCase
import com.example.productcatalog.domain.usecase.GetProductsUseCase
import com.example.productcatalog.presentation.util.toUiError
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class ProductListViewModel @Inject constructor(
    private val getProducts: GetProductsUseCase,
    private val getCategories: GetCategoriesUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductListUiState())
    val uiState: StateFlow<ProductListUiState> = _uiState.asStateFlow()

    private val query = MutableStateFlow("")
    private val category = MutableStateFlow<String?>(null)
    private val retryTick = MutableStateFlow(0)

    /** Last fetched list in server order, so switching back to DEFAULT sort restores it. */
    private var unsorted: List<Product> = emptyList()

    init {
        loadCategories()
        observeProducts()
    }

    @OptIn(FlowPreview::class)
    private fun observeProducts() {
        val debouncedQuery = query
            .debounce { if (it.isBlank()) 0L else SEARCH_DEBOUNCE_MS }
            .map { it.trim() }
            .distinctUntilChanged()

        viewModelScope.launch {
            combine(debouncedQuery, category, retryTick) { q, c, _ -> q to c }
                .collectLatest { (q, c) -> fetch(q, c) }
        }
    }

    private suspend fun fetch(query: String, category: String?) {
        _uiState.update { it.copy(isLoading = true, error = null) }
        getProducts(query, category).fold(
            onSuccess = { list ->
                unsorted = list
                _uiState.update { it.copy(products = list.sortedByOption(it.sort), isLoading = false) }
            },
            onFailure = { e ->
                unsorted = emptyList()
                _uiState.update { it.copy(products = emptyList(), isLoading = false, error = e.toUiError()) }
            },
        )
    }

    private fun loadCategories() {
        viewModelScope.launch {
            getCategories().onSuccess { list -> _uiState.update { it.copy(categories = list) } }
        }
    }

    fun onQueryChange(value: String) {
        _uiState.update { it.copy(query = value) }
        query.value = value
    }

    fun onCategorySelected(slug: String?) {
        val newValue = if (slug == _uiState.value.selectedCategory) null else slug
        _uiState.update { it.copy(selectedCategory = newValue) }
        category.value = newValue
    }

    fun onSortSelected(option: SortOption) {
        _uiState.update { it.copy(sort = option, products = unsorted.sortedByOption(option)) }
    }

    fun onRetry() {
        retryTick.update { it + 1 }
    }

    private companion object {
        const val SEARCH_DEBOUNCE_MS = 300L
    }
}
