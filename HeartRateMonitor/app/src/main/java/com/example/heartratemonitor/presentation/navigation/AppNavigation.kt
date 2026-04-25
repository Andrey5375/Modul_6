package com.example.heartratemonitor.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.heartratemonitor.presentation.scanner.ScannerScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "scanner") {
        composable("scanner") {
            ScannerScreen()
        }
    }
}
