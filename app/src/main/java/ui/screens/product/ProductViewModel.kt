package com.example.techstore.ui.screens.product

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.example.techstore.data.ProductCatalog
import com.example.techstore.navigation.ProductDetails

class ProductViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    // 1. Read the route (with productId) that opened this screen
    private val route = savedStateHandle.toRoute<ProductDetails>()

    // 2. Find the product; null if the id doesn't exist
    val product = ProductCatalog.findById(route.productId)

    // 3. Observable state (no remember: this is not a composable).
    //    "private set": the UI can read but not assign
    var quantity by mutableIntStateOf(1)
        private set

    var isFavorite by mutableStateOf(false)
        private set

    // 4. Computed, not stored: can never go out of sync with quantity
    val totalPrice: Int
        get() = (product?.price ?: 0) * quantity

    // 5. The only ways to change the state
    fun increaseQuantity() {
        quantity++
    }

    fun decreaseQuantity() {
        if (quantity > 1) {
            quantity--
        }
    }

    fun toggleFavorite() {
        isFavorite = !isFavorite
    }
}