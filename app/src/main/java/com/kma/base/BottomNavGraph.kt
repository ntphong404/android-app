package com.kma.base

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.kma.base.screen.HomeScreen
import com.kma.base.screen.ProfileScreen
import com.kma.base.screen.SettingsScreen

@Composable
fun BottomNavGraph(
    navHostController: NavHostController,
    darkTheme: Boolean,
    themeMode: String,
    onThemeSelected: (String) -> Unit
) {
    NavHost(
        navController = navHostController,
        startDestination = NavigationItem.Home.route,
        enterTransition = { slideInHorizontally(initialOffsetX = { it }) },
        exitTransition = { slideOutHorizontally(targetOffsetX = { -it }) },
        popExitTransition = { slideOutHorizontally(targetOffsetX = { it }) },
        popEnterTransition = { slideInHorizontally(initialOffsetX = { -it }) },
    ) {
        composable(route = NavigationItem.Home.route) {
            HomeScreen()
        }
        composable(route = NavigationItem.Profile.route) {
            ProfileScreen()
        }
        composable(route = NavigationItem.Settings.route) {
            SettingsScreen(
                themeMode = themeMode,
                onThemeSelected = onThemeSelected
            )
        }
    }
}
