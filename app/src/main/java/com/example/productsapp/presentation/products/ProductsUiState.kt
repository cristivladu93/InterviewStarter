package com.example.productsapp.presentation.products

import com.example.productsapp.domain.model.Product

sealed class ProductsUiState {
    data object Loading : ProductsUiState()
    data class Success(
        val products: List<Product>,
        val categories: List<String>,
        val selectedCategory: String?
    ) : ProductsUiState()
    data class Error(val message: String) : ProductsUiState()
}
