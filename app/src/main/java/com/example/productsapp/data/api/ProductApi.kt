package com.example.productsapp.data.api

import com.example.productsapp.data.api.dto.ProductsResponseDto
import retrofit2.http.GET

interface ProductApi {

    // TODO 1: Add a suspend function to fetch all products from the "products" endpoint.
    //         It should return a ProductsResponseDto.

    // TODO 2: Add a suspend function to fetch products filtered by category.
    //         Endpoint: "products/category/{categoryName}"
    //         Hint: use @Path for the category name parameter.

    companion object {
        const val BASE_URL = "https://dummyjson.com/"
    }
}
