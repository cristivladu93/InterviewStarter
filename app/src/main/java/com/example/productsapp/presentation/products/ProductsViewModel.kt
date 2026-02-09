package com.example.productsapp.presentation.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.productsapp.domain.usecase.GetProductsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductsViewModel(
    private val getProductsUseCase: GetProductsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ProductsUiState>(ProductsUiState.Loading)
    val uiState: StateFlow<ProductsUiState> = _uiState.asStateFlow()

    private var allCategories: List<String> = emptyList()
    private var selectedCategory: String? = null

    init {
        loadProducts()
    }

    // TODO 9: Implement loadProducts().
    //         - Use viewModelScope to call getProductsUseCase(selectedCategory)
    //         - Set _uiState.value to Loading before the call
    //         - On success: extract unique categories from the products list,
    //           store them in allCategories, then set state to Success
    //         - On failure: set state to Error with the exception message
    fun loadProducts() {
        // Your implementation here
    }

    // TODO 10: Implement filterByCategory(category: String?).
    //          - Store the selected category
    //          - Call loadProducts() to reload with the new filter
    fun filterByCategory(category: String?) {
        // Your implementation here
    }

    class Factory(
        private val getProductsUseCase: GetProductsUseCase
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(ProductsViewModel::class.java)) {
                return ProductsViewModel(getProductsUseCase) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
