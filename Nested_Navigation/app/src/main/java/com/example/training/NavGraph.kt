package com.example.training

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun Nav() {
    var navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screens.AuthRoute.route) {
        authGraph(navController)

        appGraph(navController)
    }
}