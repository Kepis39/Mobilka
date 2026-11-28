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
fun OurBikesScreen() {
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFF263238)),
        contentAlignment = Alignment.Center
    ) {
        Text("Страница 3: OUR BIKES", color = Color.White, fontSize = 24.sp)
    }
}