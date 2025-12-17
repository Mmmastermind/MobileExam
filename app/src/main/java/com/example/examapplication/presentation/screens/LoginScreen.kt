package com.example.examapplication.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.examapplication.R
import com.example.examapplication.presentation.navigation.NavigationRoot
import com.example.examapplication.presentation.viewmodel.LoginViewModel

@Composable
fun LoginScreen(navController: NavHostController, viewModel: LoginViewModel = hiltViewModel()){
    var password by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    val exist = viewModel.exist.collectAsState()
    val isLoad = viewModel.isLoad.collectAsState()
    val error = viewModel.error.collectAsState()

    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){

        TextField(
            value = email,
            onValueChange = {email=it},
            label = {Text("Email")}
        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            value = password,
            onValueChange = {password=it},
            label = {Text("Password")}
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(error.value.toString(), color = Color.Red)
        Spacer(modifier = Modifier.height(10.dp))
        if(isLoad.value){
            CircularProgressIndicator()
        } else{
            Button(onClick = {viewModel.login(password, email)}) {
                Text("Войти")
            }
        }
        exist?.let {
            if(it.value == true){
                navController.navigate(NavigationRoot.MAIN)
            }
        }

    }
}