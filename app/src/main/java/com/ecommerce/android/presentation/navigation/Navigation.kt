package com.ecommerce.android.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Home : Screen("home")
    object ProductDetail : Screen("product/{productId}") {
        fun createRoute(productId: Long) = "product/$productId"
    }
    object Cart : Screen("cart")
    object Checkout : Screen("checkout")
    object Orders : Screen("orders")
    object OrderDetail : Screen("order/{orderId}") {
        fun createRoute(orderId: Long) = "order/$orderId"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            // LoginScreen(navController)
            // TODO: Implement LoginScreen
        }

        composable(Screen.Home.route) {
            // HomeScreen(navController)
            // TODO: Implement HomeScreen
        }

        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.LongType })
        ) {
            // ProductDetailScreen(navController)
            // TODO: Implement ProductDetailScreen
        }

        composable(Screen.Cart.route) {
            // CartScreen(navController)
            // TODO: Implement CartScreen
        }

        composable(Screen.Checkout.route) {
            // CheckoutScreen(navController)
            // TODO: Implement CheckoutScreen
        }

        composable(Screen.Orders.route) {
            // OrdersScreen(navController)
            // TODO: Implement OrdersScreen
        }

        composable(
            route = Screen.OrderDetail.route,
            arguments = listOf(navArgument("orderId") { type = NavType.LongType })
        ) {
            // OrderDetailScreen(navController)
            // TODO: Implement OrderDetailScreen
        }
    }
}
