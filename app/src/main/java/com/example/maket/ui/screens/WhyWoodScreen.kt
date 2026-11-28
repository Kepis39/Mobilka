package com.example.maket.ui.screens

import android.service.autofill.OnClickAction
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.maket.R
import kotlinx.coroutines.delay
import java.nio.file.WatchEvent


@Composable
fun WhyWoodScreen(
    onNavigate: (String) -> Unit = {}
) {
    val backspaceImages = listOf(
        R.drawable.imag,
        R.drawable.imawee,
        R.drawable.imagopf
    )

    var currentIndex by remember { mutableIntStateOf(0) }
    var isMenuOpen by remember { mutableStateOf(false) }
    BackHandler(enabled = isMenuOpen) {
        isMenuOpen = false
    }

    LaunchedEffect(key1 = Unit) {
        while (true) {
            delay(timeMillis = 4000)
            currentIndex = (currentIndex + 1) % backspaceImages.size
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Crossfade(
            targetState = backspaceImages[currentIndex],
            animationSpec = tween(durationMillis = 1200),
            label = "background_crossfade"
        ) { imageRes ->
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        Row(
            modifier = Modifier
                .statusBarsPadding()
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .align(Alignment.TopCenter),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "WOODELO",
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )
            TextButton(onClick = { isMenuOpen = true }) {
                Text(text = "=", color = Color.White, fontSize = 28.sp)
            }
        }
        AnimatedVisibility(
            visible = isMenuOpen,
            enter = fadeIn(tween(250)),
            exit = fadeOut(tween(200))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { isMenuOpen = false }
            )
        }
        AnimatedVisibility(
            visible = isMenuOpen,
            modifier = Modifier.align(Alignment.TopCenter),
            enter = slideInVertically(
                initialOffsetY = { fullHeight -> -fullHeight },
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessMediumLow
                )
            ) + fadeIn(tween(200)),
            exit = slideOutVertically(
                targetOffsetY = { fullHeight -> -fullHeight },
                animationSpec = tween(250)
            ) + fadeOut(tween(200))
        ) {
            WoodeloMenuCard(
                onClose = { isMenuOpen = false },
                onItemClick = { selectedRoute ->
                    isMenuOpen = false
                    onNavigate(selectedRoute)
                }
            )
        }
    }
    Box(modifier = Modifier.fillMaxSize())
    {
       Row(
           modifier = Modifier
               .align(Alignment.Center),
                verticalAlignment = Alignment.CenterVertically
       ) {
           Image(
            painter = painterResource(id = R.drawable.gruopg),
               contentDescription = "Play",
               modifier = Modifier
                   .size(60.dp)
                   .offset(y = 80.dp)
                   .clip(androidx.compose.foundation.shape.CircleShape)
           )

       }
        Row(
            modifier = Modifier
                .align(Alignment.Center)
                .offset(y = 139.dp)
        ) {
            Text(
                text = "ABOUT\nWOODELO",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp,
                lineHeight = 22.sp,
                textAlign = TextAlign.Center
            )
        }
        Button(
            onClick = { },
            colors  = ButtonDefaults.buttonColors(containerColor = Color(0xFFD2A68E)),
            modifier = Modifier
                .width(320.dp)
                .height(64.dp)
                .align(Alignment.BottomCenter)
                .offset(y = -70.dp)

        ) {
          Text(
              text = "SIGN UP WITH FACEBOOK"
          )
            Spacer(modifier = Modifier.width(12.dp))
            Image(
                painter = painterResource(id = R.drawable.vector),
                contentDescription = "Face",
                modifier = Modifier
                    .size(24.dp)
            )
        }
    }
}
@Composable
fun WoodeloMenuCard(
    onClose: () -> Unit,
    onItemClick: (String) -> Unit
) {
    val menuItems = listOf(
        "HOME" to "HOME",
        "WHY WOOD" to "WHY_WOOD",
        "OUR BIKES" to "OUR_BIKES",
        "WANT ONE" to "WANT_ONE",
        "THE GRAIN" to "GRAIN_SCREEN"
    )

    androidx.compose.material3.Surface(
        modifier = Modifier
            .statusBarsPadding()
            .fillMaxWidth(),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(28.dp),
        color = Color.White,
        shadowElevation = 12.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "WOODELO",
                    color = Color.Black,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                TextButton(onClick = onClose) {
                    Text(text = "✕", fontSize = 18.sp, color = Color.Black)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            menuItems.forEach { (title, route) ->
                Text(
                    text = title,
                    color = Color.Black,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 2.sp,
                    modifier = Modifier
                        .clickable { onItemClick(route) }
                        .padding(vertical = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "HOW TO ORDER",
                    fontSize = 12.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "FB  TW  INS",
                    fontSize = 12.sp,
                    color = Color(0xFFC8A992),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}