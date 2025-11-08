package com.neurotune.wear.ui.navigation

import androidx.compose.runtime.Composable
import androidx.wear.compose.navigation.SwipeDismissableNavHost
import androidx.wear.compose.navigation.composable
import androidx.wear.compose.navigation.rememberSwipeDismissableNavController
import com.neurotune.wear.ui.screen.*
import com.neurotune.wear.ui.viewmodel.BreathingViewModel
import com.neurotune.wear.ui.viewmodel.MainViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Breathing : Screen("breathing")
    object Weather : Screen("weather")
    object Motivation : Screen("motivation")
    object Chat : Screen("chat")
}

@Composable
fun NeuroTuneNavigation(
    mainViewModel: MainViewModel,
    breathingViewModel: BreathingViewModel
) {
    val navController = rememberSwipeDismissableNavController()
    
    SwipeDismissableNavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                viewModel = mainViewModel,
                onNavigateToBreathing = {
                    navController.navigate(Screen.Breathing.route)
                },
                onNavigateToWeather = {
                    navController.navigate(Screen.Weather.route)
                },
                onNavigateToMotivation = {
                    navController.navigate(Screen.Motivation.route)
                },
                onNavigateToChat = {
                    navController.navigate(Screen.Chat.route)
                },
                onToggleFocusMode = {
                    mainViewModel.toggleFocusMode()
                }
            )
        }
        
        composable(Screen.Breathing.route) {
            BreathingScreen(
                viewModel = breathingViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Weather.route) {
            WeatherScreen(
                viewModel = mainViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Motivation.route) {
            MotivationScreen(
                viewModel = mainViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.Chat.route) {
            ChatScreen(
                viewModel = mainViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}


