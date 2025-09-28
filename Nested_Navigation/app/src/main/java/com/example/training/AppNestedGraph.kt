package com.example.training

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation

fun NavGraphBuilder.appGraph(navController: NavController){
    navigation(startDestination = Screens.ScreenHomeRoute.route, route = Screens.AppRoute.route){
        composable(route = Screens.ScreenHomeRoute.route){
            HomeScreen(navController = navController)
        }
        composable(route = Screens.ScreenARoute.route){
            ScreenA(navController = navController)
        }
        composable(route = Screens.ScreenBRoute.route){
            ScreenB(navController = navController)
        }
    }
}