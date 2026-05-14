package com.example.kabaddiarena.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kabaddiarena.ui.screens.HomeScreen
import com.example.kabaddiarena.ui.screens.SplashScreen
import com.example.kabaddiarena.ui.viewmodel.MatchViewModel

@Composable
fun AppNavigation(viewModel: MatchViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") { SplashScreen(navController) }
        composable("home") { HomeScreen(navController) }
        
        composable("start_match") { 
            com.example.kabaddiarena.ui.screens.StartMatchScreen(navController, viewModel)
        }
        composable("live_match") { 
            com.example.kabaddiarena.ui.screens.LiveMatchScreen(navController, viewModel)
        }
        composable("heatmap") { 
            com.example.kabaddiarena.ui.screens.HeatmapScreen(navController, viewModel)
        }
        composable("history") { 
            com.example.kabaddiarena.ui.screens.MatchHistoryScreen(navController, viewModel)
        }
        composable("analytics") { 
            com.example.kabaddiarena.ui.screens.AnalyticsScreen(navController, viewModel)
        }
        composable("share_card") { 
            com.example.kabaddiarena.ui.screens.ShareCardScreen(navController, viewModel)
        }
        composable("settings") { 
            com.example.kabaddiarena.ui.screens.SettingsScreen(navController)
        }
    }
}
