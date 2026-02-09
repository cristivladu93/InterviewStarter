package com.example.productsapp.presentation.products

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.productsapp.di.ServiceLocator
import com.example.productsapp.presentation.theme.ProductsAppTheme

class MainActivity : ComponentActivity() {

    private val viewModel: ProductsViewModel by viewModels {
        ProductsViewModel.Factory(
            getProductsUseCase = ServiceLocator.provideGetProductsUseCase()
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProductsAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ProductsScreen(viewModel = viewModel)
                }
            }
        }
    }
}
