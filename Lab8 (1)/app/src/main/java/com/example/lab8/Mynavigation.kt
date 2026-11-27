package com.example.lab8

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun MyNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.SignIn.route
    ) {
        composable(Screen.SignIn.route) {
            SignIn(navController)
        }

        composable(Screen.SignUp.route) {
            SignUp(navController)
        }

        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
    }
}