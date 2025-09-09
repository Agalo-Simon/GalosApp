package com.galos.galosapp.admin.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboard(navController: NavController) {
  Scaffold(
    topBar = { TopAppBar(title = { Text("Admin Dashboard") },
        colors = TopAppBarDefaults.topAppBarColors(
        containerColor = MaterialTheme.colorScheme.primary,
      titleContentColor = MaterialTheme.colorScheme.onPrimary,
      navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
    )
    ) }
  ) {paddingValues->

    Column(
      modifier = Modifier.fillMaxSize().padding(paddingValues)
    ) {
      Card(
        modifier = Modifier
          .fillMaxWidth()
          .padding(8.dp)
          .clickable {

          }
      ) {
        Text(
          text = "Dashboard",
          modifier = Modifier.padding(vertical = 8.dp, horizontal = 8.dp),
          fontWeight = FontWeight.Bold,
          fontSize = 18.sp
        )

      }

    }
  }
}

@Preview(showSystemUi = true)
@Composable
fun AdminDashboardPreview() {
  AdminDashboard(navController = rememberNavController())

}