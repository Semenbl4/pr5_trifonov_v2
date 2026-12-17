package com.example.pr5_trifonov.ui.navigation

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.pr5_trifonov.ui.screens.DetailScreen
import com.example.pr5_trifonov.ui.screens.ListScreen
import com.example.pr5_trifonov.ui.theme.DarkStoreColors
import com.example.pr5_trifonov.ui.theme.LightStoreColors

@Composable
fun AppNavHost(navController: NavHostController) {
    // Состояние темы теперь общее для всех экранов
    var isDark by rememberSaveable { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = if (isDark) DarkStoreColors else LightStoreColors
    ) {
        NavHost(navController = navController, startDestination = "list") {
            composable("list") {
                ListScreen(
                    navController = navController,
                    isDark = isDark,
                    onToggleTheme = { isDark = !isDark }
                )
            }
            composable("detail/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 1
                DetailScreen(productId = id, navController = navController)
            }
        }
    }
}