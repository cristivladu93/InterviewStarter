package com.example.productsapp.data.repository

import com.example.productsapp.data.api.ProductApi
import com.example.productsapp.domain.repository.ProductRepository

class ProductRepositoryImpl(
    private val api: ProductApi
) : ProductRepository {

    companion object {
        private const val TAG = "ProductRepository"
    }

    // TODO 6: Implement getProducts().
    //         - Call the API to fetch products
    //         - Map the DTOs to domain models (use your mapper from TODO 3)
    //         - Log the number of products received using Log.d(TAG, ...)
    //         - Wrap the result in Result.success / Result.failure for error handling

    // TODO 7: Implement getProductsByCategory(category).
    //         - Call the API with the category parameter
    //         - Map and return the result, same pattern as above
    //         - Log which category was requested and how many results came back

}
