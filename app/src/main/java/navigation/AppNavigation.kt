package com.example.techstore.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.techstore.ui.screens.FavoritesScreen
import com.example.techstore.ui.screens.HomeScreen
import com.example.techstore.ui.screens.product.ProductRoute

@Composable
fun AppNavigation() {
    // The ONLY NavController in the app
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Home
    ) {
        composable<Home> {
            HomeScreen(
                onProductClick = { productId ->
                    navController.navigate(ProductDetails(productId = productId))
                },
                onOpenFavorites = {
                    navController.navigate(Favorites)
                }
            )
        }

        composable<ProductDetails> {
            // ProductViewModel reads productId itself via SavedStateHandle
            ProductRoute(
                onBack = { navController.popBackStack() }
            )
        }

        composable<Favorites> {
            FavoritesScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}