package com.example.maket.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.maket.ui.screens.HomeScreen
import com.example.maket.ui.screens.OurBikesScreen
import com.example.maket.ui.screens.TheGrainScreen
import com.example.maket.ui.screens.WantOneScreen
import com.example.maket.ui.screens.WhyWoodScreen


@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf("HOME") }
    var isMenuOpen by remember { mutableStateOf(false) }
    BackHandler(enabled = isMenuOpen || currentScreen != "HOME") {
        if (isMenuOpen) {
            isMenuOpen = false
        } else {
            currentScreen = "HOME"
        }
    }
    Box(modifier = Modifier.fillMaxSize()){
        AnimatedContent(targetState = currentScreen,label = "screen_switch")
        {
            screen ->
            when(screen){
                "HOME" -> HomeScreen(
                    onLeftButtonClick = {currentScreen="WHY_WOOD"},
                    onRightButtonClick = {currentScreen="GRAIN_SCREEN"},
                    onMenuClick = { isMenuOpen = true }
                )
                "WHY_WOOD" -> WhyWoodScreen()
                "GRAIN_SCREEN" -> TheGrainScreen()
                "OUR_BIKES" -> OurBikesScreen()
                "WANT_ONE" -> WantOneScreen()

            }
        }
    }
}