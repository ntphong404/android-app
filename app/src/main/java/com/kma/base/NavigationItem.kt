package com.kma.base

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class NavigationItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : NavigationItem (
        route = "Home",
        title = "Home",
        icon = Icons.Default.Home
    )
    object Profile : NavigationItem (
        route = "Profile",
        title = "Profile",
        icon = Icons.Default.Person
    )
    object Settings : NavigationItem (
        route = "Settings",
        title = "Settings",
        icon = Icons.Default.Settings
    )
}