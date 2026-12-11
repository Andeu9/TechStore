package com.example.techstore.ui.screens.product

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

// Glue: connects the ViewModel to the UI. Contains no layout.
@Composable
fun ProductRoute(
    onBack: () -> Unit,
    viewModel: ProductViewModel = viewModel()   // never call the constructor yourself
) {
    ProductScreen(
        product = viewModel.product,
        quantity = viewModel.quantity,
        totalPrice = viewModel.totalPrice,
        isFavorite = viewModel.isFavorite,
        onIncrease = viewModel::increaseQuantity,
        onDecrease = viewModel::decreaseQuantity,
        onFavoriteClick = viewModel::toggleFavorite,
        onBack = onBack
    )
}