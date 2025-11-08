package com.cafeteria.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.cafeteria.app.ui.screens.HomeScreen
import com.cafeteria.app.ui.screens.CartScreen
import com.cafeteria.app.ui.screens.RegionsScreen
import com.cafeteria.app.ui.screens.ReviewsScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Cart : Screen("cart")
    object Regions : Screen("regions")
    object Reviews : Screen("reviews")
}

@Composable
fun AppNavigation(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        // 🏠 Tela Inicial
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToHome = { navController.navigate(Screen.Home.route) },
                onNavigateToCart = { navController.navigate(Screen.Cart.route) },
                onNavigateToRegions = { navController.navigate(Screen.Regions.route) },
                onNavigateToReviews = { navController.navigate(Screen.Reviews.route) }
            )
        }

        // 🛒 Carrinho
        composable(Screen.Cart.route) {
            CartScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // 🌍 Regiões
        composable(Screen.Regions.route) {
            RegionsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // ⭐ Avaliações
        composable(Screen.Reviews.route) {
            ReviewsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
