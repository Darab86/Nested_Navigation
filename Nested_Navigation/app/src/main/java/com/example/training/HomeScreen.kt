package com.example.training

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController

@Composable
fun HomeScreen(navController: NavController) {
    val modifier = Modifier
    Column(modifier = Modifier
        .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(text = "Home Screen", fontSize = 40.sp)
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            navController.navigate(Screens.ScreenARoute.route)
        }
        ) {
            Text(text = "go to A", fontSize = 25.sp)
        }
        Spacer(modifier = Modifier.height(40.dp))
        Button(onClick = {
            navController.navigate(Screens.ScreenBRoute.route)
        }
        ) {
            Text(text = "go to B", fontSize = 25.sp)
        }
    }
}