package com.example.maket.ui.screens
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun TheGrainScreen() {
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFF4A3B32)),
        contentAlignment = Alignment.Center
    ) {
        Text("Страница 5: THE GRAIN", color = Color.White, fontSize = 24.sp)
    }
}
