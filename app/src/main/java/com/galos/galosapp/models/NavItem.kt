package com.galos.galosapp.models

import androidx.compose.ui.graphics.vector.ImageVector

data class NavItem(
  val title: String,
  val icon: ImageVector
)

data class BottomNavItem(
  val title: String,
  val icon: ImageVector,
  val route: String
)
