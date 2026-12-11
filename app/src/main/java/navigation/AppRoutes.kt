package com.example.techstore.navigation

import kotlinx.serialization.Serializable

@Serializable
object Home

@Serializable
object Favorites

// A route WITH an argument: a data class, not an object
@Serializable
data class ProductDetails(
    val productId: Int
)
