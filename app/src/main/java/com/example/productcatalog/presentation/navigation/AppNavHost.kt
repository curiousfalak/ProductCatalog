package com.example.productcatalog.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.productcatalog.presentation.productdetail.ProductDetailScreen
import com.example.productcatalog.presentation.productlist.ProductListScreen
import kotlinx.serialization.Serializable

sealed interface Route {
    @Serializable
    data object ProductList : Route

    @Serializable
    data class ProductDetail(val productId: Int) : Route
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Route.ProductList) {
        composable<Route.ProductList> {
            ProductListScreen(
                onProductClick = { id -> navController.navigate(Route.ProductDetail(id)) },
            )
        }
        composable<Route.ProductDetail> {
            ProductDetailScreen(onBack = { navController.navigateUp() })
        }
    }
}
