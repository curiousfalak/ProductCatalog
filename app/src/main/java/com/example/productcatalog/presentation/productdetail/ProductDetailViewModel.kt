package com.example.productcatalog.presentation.productdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute

import com.example.productcatalog.domain.model.Product
import com.example.productcatalog.domain.usecase.GetProductDetailUseCase
import com.example.productcatalog.presentation.navigation.Route
import com.example.productcatalog.presentation.util.UiError
import com.example.productcatalog.presentation.util.toUiError
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProductDetailUiState(
    val product: Product? = null,
    val isLoading: Boolean = true,
    val error: UiError? = null,
)

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getProductDetail: GetProductDetailUseCase,
) : ViewModel() {

    private val productId: Int = savedStateHandle.toRoute<Route.ProductDetail>().productId

    private val _uiState = MutableStateFlow(ProductDetailUiState())
    val uiState: StateFlow<ProductDetailUiState> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            getProductDetail(productId).fold(
                onSuccess = { product -> _uiState.update { it.copy(product = product, isLoading = false) } },
                onFailure = { e -> _uiState.update { it.copy(isLoading = false, error = e.toUiError()) } },
            )
        }
    }
}
