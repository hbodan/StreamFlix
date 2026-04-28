package com.example.streamflix.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Home", Icons.Filled.Home)
    object Search : Screen("search", "Buscar", Icons.Filled.Search)
    object Favorites : Screen("favorites", "Favoritos", Icons.Filled.Favorite)
    object Downloads : Screen("downloads", "Descargas", Icons.Filled.KeyboardArrowDown) // Usar un icono de descarga apropiado
    object Settings : Screen("settings", "Config.", Icons.Filled.Settings)
}