package com.galos.galosapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter.Companion.tint
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.galos.galosapp.components.MyBottomBar
import com.galos.galosapp.components.MyNavigationDrawer
import com.galos.galosapp.components.MyTopAppBar
import com.galos.galosapp.navigation.Routes
import kotlinx.coroutines.launch

@Composable
fun BottomNav(navController: NavController) {

  val navController1 = rememberNavController()
  val scope = rememberCoroutineScope()
  val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

  MyNavigationDrawer(
    drawerState = drawerState,
    navController = navController
  ) {
    Scaffold(
      topBar = {
        MyTopAppBar(
          title = "Galos App",
          onNavigationIconClick = {
            scope.launch {
              drawerState.apply {
                if (isClosed) open() else close()
              }
            }
          }
        )
      },
      bottomBar = { MyBottomBar(navController1) },
      floatingActionButton = {
        FloatingActionButton(onClick = {},
          shape = CircleShape,
          containerColor = MaterialTheme.colorScheme.primary
          ) {
          Icon(Icons.Default.Add, contentDescription = "null",
            tint = MaterialTheme.colorScheme.background
            )
        }
      }
    ) { paddingValues ->
      Column (modifier = Modifier.padding(paddingValues)){  }

      NavHost(
        navController = navController1,
        startDestination = Routes.Home.route,
        modifier = Modifier.padding(paddingValues)
      ) {
        composable(Routes.Home.route) {
          Home(navController)
        }
        composable(Routes.Profile.route) {
          Profile(navController)
        }
        composable(Routes.Settings.route) {
          Settings(navController)
        }
      }

    }
  }
}


