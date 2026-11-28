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
fun WantOneScreen() {
    Box(
        modifier = Modifier.fillMaxSize().background(Color(0xFF1B3B2B)),
        contentAlignment = Alignment.Center
    ) {
        Text("Страница 4: WANT ONE", color = Color.White, fontSize = 24.sp)
    }
}