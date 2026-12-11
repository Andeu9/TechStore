package com.example.techstore.ui.screens.product

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.techstore.model.Product
import com.example.techstore.ui.components.formatPrice

// Pure UI: no ViewModel, no NavController, no remember-state.
@Composable
fun ProductScreen(
    product: Product?,
    quantity: Int,
    totalPrice: Int,
    isFavorite: Boolean,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit,
    onFavoriteClick: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (product == null) {
            // Unknown id: show a message instead of crashing
            Text(
                text = "Товар не найден",
                fontSize = 20.sp
            )
        } else {
            Text(
                text = product.name,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Цена за единицу: ${formatPrice(product.price)}",
                fontSize = 18.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                text = product.description,
                fontSize = 16.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 8.dp)
            )

            Text(
                text = "Количество",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(top = 24.dp)
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Button(onClick = onDecrease) {
                    Text("−")
                }
                Text(
                    text = "$quantity",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                Button(onClick = onIncrease) {
                    Text("+")
                }
            }

            Text(
                text = "Итого: ${formatPrice(totalPrice)}",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 24.dp)
            )

            Button(
                onClick = onFavoriteClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp),
                colors = ButtonDefaults.buttonColors(
                    // The color also depends on the state
                    containerColor = if (isFavorite) Color(0xFF2E7D32)
                    else MaterialTheme.colorScheme.primary
                )
            ) {
                Text(if (isFavorite) "В избранном" else "В избранное")
            }
        }

        Button(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
        ) {
            Text("Назад")
        }
    }
}

// Preview works without a ViewModel or NavController: we pass fake values
@Preview(showBackground = true)
@Composable
fun ProductScreenPreview() {
    ProductScreen(
        product = Product(1, "Ноутбук", 50000, "Для работы и учёбы"),
        quantity = 2,
        totalPrice = 100000,
        isFavorite = false,
        onIncrease = {},
        onDecrease = {},
        onFavoriteClick = {},
        onBack = {}
    )
}