package com.example.captainy.core.routes

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.captainy.core.home.HomeScreen
import com.example.captainy.water_calculation.presentation.home.HomeScreen
import com.example.captainy.water_calculation.presentation.onBoarding.OnBoardingScreen


@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(navController , startDestination = Routes.HOME.toString()) {
        composable(Routes.HOME.toString()) {
            HomeScreen(navController)
        }
        composable(Routes.WATERBOARDING.toString()) {
            OnBoardingScreen(navController)
        }
        composable(Routes.WATER.toString()) { backStackEntry ->
            HomeScreen(waterCalculationViewModel = hiltViewModel(backStackEntry))
        }
    }
}