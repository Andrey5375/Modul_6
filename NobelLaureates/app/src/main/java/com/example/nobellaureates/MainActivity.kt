package com.example.nobellaureates

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.nobellaureates.presentation.navigation.AppNavigation
import com.example.nobellaureates.ui.theme.NobelLaureatesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NobelLaureatesTheme {
                AppNavigation()
            }
        }
    }
}
