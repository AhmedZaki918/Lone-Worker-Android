package com.example.loneworker.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.loneworker.presentation.home.HomeScreen
import com.example.loneworker.presentation.rescue_team.TeamScreen
import com.example.loneworker.presentation.timer.TimerScreen

@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.HOME_SCREEN.route
    ) {
        composable(route = Screen.HOME_SCREEN.route) {
            HomeScreen(navController = navController)
        }
        composable(route = Screen.TIMER_SCREEN.route) {
            TimerScreen(navController = navController)
        }

        composable(route = Screen.TEAM_SCREEN.route) {
            TeamScreen(navController = navController)
        }
    }
}