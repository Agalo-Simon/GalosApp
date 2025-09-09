//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.DrawerValue
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.FloatingActionButton
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.rememberDrawerState
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.rememberCoroutineScope
//import androidx.compose.ui.Modifier
//import androidx.navigation.compose.NavHost
//import androidx.navigation.compose.composable
//import androidx.navigation.compose.rememberNavController
//import com.galos.galosapp.components.MyBottomBar
//import com.galos.galosapp.components.MyNavigationDrawer
//import com.galos.galosapp.components.MyTopAppBar
//import kotlinx.coroutines.launch
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun MainScreen() {
//  val navController = rememberNavController()
//  val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
//  val scope = rememberCoroutineScope()
//
//  MyNavigationDrawer(
//    drawerState = drawerState,
//    navController = navController
//  ) {
//    Scaffold(
//      topBar = {
//        MyTopAppBar(
//          title = "My App",
//          onNavigationIconClick = {
//            scope.launch {
//              drawerState.apply {
//                if (isClosed) open() else close()
//              }
//            }
//          }
//        )
//      },
//      bottomBar = { MyBottomBar(navController) },
//      floatingActionButton = {
//        FloatingActionButton(onClick = {}) {
//          Text(text = "Add")
//
//        }
//      }
//    ) { paddingValues ->
//      NavHost(
//        navController = navController,
//        startDestination = "Home",
//        modifier = Modifier.padding(paddingValues)
//      ) {
//        composable("Home") {
//          // Your Home screen composable
//          Text(text = "Home Screen", modifier = Modifier.padding(paddingValues))
//        }
//        composable("Profile") {
//          // Your Profile screen composable
//          Text(text = "Profile Screen", modifier = Modifier.padding(paddingValues))
//        }
//        composable("Settings") {
//          // Your Settings screen composable
//          Text(text = "Settings Screen", modifier = Modifier.padding(paddingValues))
//        }
//        composable("Dashboard") {
//          // Your Dashboard screen composable from the drawer
//          Text(text = "Dashboard Screen", modifier = Modifier.padding(paddingValues))
//        }
//      }
//    }
//  }
//}