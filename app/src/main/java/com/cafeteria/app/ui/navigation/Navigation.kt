package com.cafeteria.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.cafeteria.app.ui.screens.CartScreen
import com.cafeteria.app.ui.screens.HomeScreen
import com.cafeteria.app.ui.screens.RegionsScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Cart : Screen("cart")
    object Regions : Screen("regions")
}

@Composable
fun CafeteriaNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToCart = {
                    navController.navigate(Screen.Cart.route)
                },
                onNavigateToRegions = {
                    navController.navigate(Screen.Regions.route)
                }
            )
        }

        composable(Screen.Cart.route) {
            CartScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Regions.route) {
            RegionsScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}