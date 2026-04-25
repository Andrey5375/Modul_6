package com.example.nobellaureates.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.nobellaureates.presentation.detail.PrizeDetailScreen
import com.example.nobellaureates.presentation.list.PrizeListScreen
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "prize_list") {
        composable("prize_list") {
            PrizeListScreen(onPrizeClick = { year, category ->
                val encodedCategory = URLEncoder.encode(category, StandardCharsets.UTF_8.toString())
                navController.navigate("prize_detail/$year/$encodedCategory")
            })
        }
        composable(
            route = "prize_detail/{year}/{category}",
            arguments = listOf(
                navArgument("year") { type = NavType.StringType },
                navArgument("category") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val year = backStackEntry.arguments?.getString("year") ?: return@composable
            val category = URLDecoder.decode(
                backStackEntry.arguments?.getString("category") ?: "",
                StandardCharsets.UTF_8.toString()
            )
            PrizeDetailScreen(
                awardYear = year,
                category = category,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
