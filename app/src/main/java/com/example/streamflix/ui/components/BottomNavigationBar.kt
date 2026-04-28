package com.example.streamflix.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.streamflix.ui.navigation.Screen
import com.example.streamflix.ui.theme.AccentBlue
import com.example.streamflix.ui.theme.NavInactive

@Composable
fun BottomNavigationBar(navController: NavController) {
    val items = listOf(
        Screen.Home,
        Screen.Search,
        Screen.Favorites,
        Screen.Downloads,
        Screen.Settings
    )

    NavigationBar(
        modifier = Modifier
            .padding(horizontal = 20.dp, vertical = 20.dp) // Márgenes para hacerla flotante
            .shadow(elevation = 8.dp, shape = RoundedCornerShape(30.dp)) // Sombra suave
            .clip(RoundedCornerShape(30.dp)), // Bordes ultra redondeados
        containerColor = Color.White,
        tonalElevation = 0.dp
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        items.forEach { screen ->
            NavigationBarItem(
                icon = { Icon(imageVector = screen.icon, contentDescription = screen.title) },
                selected = currentRoute == screen.route,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AccentBlue,
                    unselectedIconColor = NavInactive,
                    indicatorColor = Color.Transparent // Quita el "pill" por defecto de M3 para un look más limpio
                ),
                onClick = {
                    if (currentRoute != screen.route) {
                        navController.navigate(screen.route) {
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }
    }
}