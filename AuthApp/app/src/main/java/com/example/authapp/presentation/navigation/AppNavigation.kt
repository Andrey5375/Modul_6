package com.example.authapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.authapp.presentation.detail.UserDetailScreen
import com.example.authapp.presentation.login.LoginScreen
import com.example.authapp.presentation.users.UsersListScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(onLoginSuccess = { token ->
                navController.navigate("users/$token") {
                    popUpTo("login") { inclusive = true }
                }
            })
        }
        composable(
            route = "users/{token}",
            arguments = listOf(navArgument("token") { type = NavType.StringType })
        ) { backStackEntry ->
            val token = backStackEntry.arguments?.getString("token") ?: return@composable
            UsersListScreen(
                token = token,
                onUserClick = { userId ->
                    navController.navigate("user_detail/$userId/$token")
                }
            )
        }
        composable(
            route = "user_detail/{userId}/{token}",
            arguments = listOf(
                navArgument("userId") { type = NavType.IntType },
                navArgument("token") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getInt("userId") ?: return@composable
            val token = backStackEntry.arguments?.getString("token") ?: return@composable
            UserDetailScreen(
                userId = userId,
                token = token,
                onBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
