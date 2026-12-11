package com.example.techstore

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.techstore.navigation.AppNavigation

@Composable
fun App() {
    Surface(modifier = Modifier.fillMaxSize()) {
        // safeDrawingPadding keeps content out of the status/navigation bars
        Box(modifier = Modifier.fillMaxSize().safeDrawingPadding()) {
            AppNavigation()
        }
    }
}