package com.example.unibeacon.Presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.unibeacon.Data.Screens
import com.example.unibeacon.Presentation.UI.DirectoryUI
import com.example.unibeacon.Presentation.UI.VisibilitySettingsScreen

@Composable
fun MainControl(){
    val navController = rememberNavController()
    
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerpadding ->
        NavHost(
            navController = navController,
            startDestination = Screens.DirectoryScreen.name,
            modifier = Modifier.fillMaxSize()
        ) {
            composable(Screens.DirectoryScreen.name) {
                DirectoryUI()
            }
            composable(Screens.MyVisibilityScreen.name) {
                VisibilitySettingsScreen()
            }
            // Add other screens as they are implemented
        }
    }
}
