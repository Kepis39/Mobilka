package com.example.maket.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onLeftButtonClick: () -> Unit,
    onRightButtonClick: () -> Unit,
    onMenuClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF2B2B2B)),
            contentAlignment = Alignment.Center
    ) {
        Row(
          modifier = Modifier
              .align(Alignment.Center)
              .padding(horizontal = 24.dp)
              .fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically


        ) {
            Button(
                onClick = onRightButtonClick,
                modifier = Modifier
                    .weight(1f)
                    .height(54.dp)
            ) {
                Text(text = "Лаба 6")
            }
            Button(
                onClick = onLeftButtonClick,
                modifier = Modifier
                    .weight(1f)
                    .height(54.dp)
            ) {
                Text(text = "Лаба 7")
            }
        }

    }
}


