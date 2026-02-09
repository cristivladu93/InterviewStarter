package com.example.productsapp.domain.usecase

import com.example.productsapp.domain.model.Product
import com.example.productsapp.domain.repository.ProductRepository

class GetProductsUseCase(
    private val repository: ProductRepository
) {

    // TODO 8: Implement the invoke operator function.
    //         - It should accept an optional category: String? parameter
    //         - If category is null → fetch all products from the repository
    //         - If category is provided → fetch products filtered by that category
    //         - Return the Result<List<Product>> from the repository
    //
}
