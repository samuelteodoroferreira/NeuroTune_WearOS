package com.neurotune.mobile.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.neurotune.mobile.ui.screen.*
import com.neurotune.mobile.ui.viewmodel.MobileViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Health : Screen("health")
    object Chat : Screen("chat")
    object Weather : Screen("weather")
    object Motivation : Screen("motivation")
}

@Composable
fun MobileNavigation(viewModel: MobileViewModel) {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToHealth = { navController.navigate(Screen.Health.route) },
                onNavigateToChat = { navController.navigate(Screen.Chat.route) },
                onNavigateToWeather = { navController.navigate(Screen.Weather.route) },
                onNavigateToMotivation = { navController.navigate(Screen.Motivation.route) }
            )
        }
        
        composable(Screen.Health.route) {
            HealthScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Chat.route) {
            ChatScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Weather.route) {
            WeatherScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Motivation.route) {
            MotivationScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}


