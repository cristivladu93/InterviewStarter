package com.example.productsapp.di

import com.example.productsapp.data.api.ProductApi
import com.example.productsapp.data.repository.ProductRepositoryImpl
import com.example.productsapp.domain.repository.ProductRepository
import com.example.productsapp.domain.usecase.GetProductsUseCase
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Simple dependency provider. Already wired — no changes needed.
 */
object ServiceLocator {

    private val productApi: ProductApi by lazy { createProductApi() }

    fun provideGetProductsUseCase(): GetProductsUseCase {
        return GetProductsUseCase(provideProductRepository())
    }

    private fun provideProductRepository(): ProductRepository {
        return ProductRepositoryImpl(productApi)
    }

    private fun createProductApi(): ProductApi {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build()

        return Retrofit.Builder()
            .baseUrl(ProductApi.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ProductApi::class.java)
    }
}
