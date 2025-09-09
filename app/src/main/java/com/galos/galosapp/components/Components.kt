package com.galos.galosapp.components

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.R
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.galos.galosapp.models.BottomNavItem
import com.galos.galosapp.models.NavItem
import com.galos.galosapp.navigation.Routes
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopAppBar(
  title: String,
  onNavigationIconClick: () -> Unit,
) {
  TopAppBar(
    title = { Text(text = title) },
    navigationIcon = {
      IconButton(onClick = onNavigationIconClick) {
        Icon(
          imageVector = Icons.Default.Menu,
          contentDescription = "Menu"
        )
      }
    },
    colors = TopAppBarDefaults.topAppBarColors(
      containerColor = MaterialTheme.colorScheme.primary,
      titleContentColor = MaterialTheme.colorScheme.onPrimary,
      navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
    )
  )
}

@Composable
fun MyBottomBar(
  navController: NavController,
) {
  val navBackStackEntry = navController.currentBackStackEntryAsState()

  val items = listOf(
    BottomNavItem("Home", Icons.Default.Home, Routes.Home.route),
    BottomNavItem("Profile", Icons.Default.Person, Routes.Profile.route),
    BottomNavItem("Settings", Icons.Default.Settings, Routes.Settings.route)
  )

  NavigationBar(
    containerColor = MaterialTheme.colorScheme.primary,
    contentColor = MaterialTheme.colorScheme.onPrimary
  ) {
    items.forEach { screen ->
      val currentRoute = screen.route
      val otherRoute = try {
        navBackStackEntry.value!!.destination.route
      } catch (e: Exception) {
        Routes.Home.route
      }
      val isSelected = currentRoute == otherRoute

      NavigationBarItem(
        icon = {
          Icon(imageVector = screen.icon,
            contentDescription = screen.title,
            tint = MaterialTheme.colorScheme.onPrimary
          )
        },
        label = { Text(screen.title, color = MaterialTheme.colorScheme.onPrimary) },
        selected = isSelected,
        onClick = {
          navController.navigate(screen.route) {
            // Pop up to the start destination to avoid a large back stack
            popUpTo(navController.graph.findStartDestination().id) {
              saveState = true
            }
            // Avoid multiple copies of the same destination when re-selecting the same item
            launchSingleTop = true
            // Restore state when re-selecting a previously selected item
            restoreState = true
          }
        }
      )
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyNavigationDrawer(
  drawerState: DrawerState,
  navController: NavController,
  content: @Composable () -> Unit,
) {
  val selectedIndex by remember { mutableIntStateOf(0) }
  val context = LocalContext.current
  val scope = rememberCoroutineScope()


  val list = listOf(
    NavItem("Home", Icons.Default.Home),
    NavItem("Profile", Icons.Default.Person),
    NavItem("Settings", Icons.Default.Settings)
  )

  ModalNavigationDrawer(
    drawerState = drawerState,
    drawerContent = {
      ModalDrawerSheet {
        Spacer(Modifier.height(12.dp))
        // Drawer items
        Text(
          text = "Drawer Header",
          style = MaterialTheme.typography.headlineSmall,
          modifier = Modifier.padding(16.dp)
        )
        Divider()
        Text(text = "")

        list.forEachIndexed { index, items ->
          NavigationDrawerItem(
            label = { Text(text = items.title) },
            icon = { Icon(items.icon, contentDescription = items.title) },
            selected = selectedIndex == index,
            onClick = {
//              navController.navigate("dashboard")
              // Close the drawer after navigation
              Toast.makeText(context, items.title, Toast.LENGTH_SHORT).show()
              scope.launch {
                drawerState.close()
              }
            }
          )
        }
        // Add more NavigationDrawerItems here
      }
    },
    gesturesEnabled = drawerState.isOpen, // Only allow gestures when the drawer is open
    content = content
  )
}

