package com.galos.galosapp.navigation

sealed class Routes(val route: String){
  object Home: Routes("home")
  object Profile: Routes("profile")
  object Settings: Routes("settings")

  object BottomNav: Routes("bottom_nav")
  object AdminDashboard: Routes("admin_dashboard")

}