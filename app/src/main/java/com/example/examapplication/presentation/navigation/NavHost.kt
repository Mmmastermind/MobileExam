package com.example.examapplication.presentation.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.examapplication.presentation.screens.AddScreen
import com.example.examapplication.presentation.screens.LoginScreen
import com.example.examapplication.presentation.screens.MainScreen

@Composable
fun NavHost(){
    val navController = rememberNavController()
    Surface(color = MaterialTheme.colorScheme.background) {
        Column(verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize()) {
            NavHost(navController = navController, startDestination = NavigationRoot.LOGIN) {
                composable(NavigationRoot.LOGIN){
                    LoginScreen(navController)
                }
                composable(NavigationRoot.MAIN){
                    MainScreen(navController)
                }

                composable(NavigationRoot.ADD){
                    AddScreen(navController)
                }
            }
        }
    }
}