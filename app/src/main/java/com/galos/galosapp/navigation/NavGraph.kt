package com.galos.galosapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.galos.galosapp.admin.screen.AdminDashboard
import com.galos.galosapp.screens.BottomNav
import com.galos.galosapp.screens.Home
import com.galos.galosapp.screens.Profile
import com.galos.galosapp.screens.Settings

@Composable
fun NavGraph(navController: NavHostController) {

  val isAdmin = false

  NavHost(navController = navController,
    startDestination = if (isAdmin)Routes.AdminDashboard.route else Routes.BottomNav.route
    ){
    composable(Routes.BottomNav.route) {
      BottomNav(navController)
    }
    composable(Routes.Home.route) {
      Home(navController)
    }
    composable(Routes.Profile.route) {
      Profile(navController)
    }
    composable(Routes.Settings.route) {
      Settings(navController)
    }
    composable(Routes.AdminDashboard.route) {
      AdminDashboard(navController)
    }
  }
}