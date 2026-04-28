package com.example.streamflix

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.streamflix.ui.components.BottomNavigationBar
import com.example.streamflix.ui.navigation.Screen
import com.example.streamflix.ui.screens.*
import com.example.streamflix.ui.theme.StreamFlixTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StreamFlixTheme {
                val navController = rememberNavController()

                Scaffold(
                    bottomBar = { BottomNavigationBar(navController = navController) },
                    containerColor = com.example.streamflix.ui.theme.BackgroundLight
                ) { innerPadding ->
                    // Configuración del Navigation Graph
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Home.route,
                        modifier = Modifier.padding(innerPadding) // Respeta el espacio del BottomNav
                    ) {
                        composable(Screen.Home.route) { HomeScreen() }
                        composable(Screen.Search.route) { SearchScreen() }
                        composable(Screen.Favorites.route) { FavoritesScreen() }
                        composable(Screen.Downloads.route) { DownloadsScreen() }
                        composable(Screen.Settings.route) { SettingsScreen() }
                    }
                }
            }
        }
    }
}