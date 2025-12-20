package com.example.examapplication.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.examapplication.presentation.navigation.NavigationRoot
import com.example.examapplication.presentation.viewmodel.AddViewModel

@Composable
fun AddScreen(
    controller: NavHostController,
    viewModel: AddViewModel = hiltViewModel()
){
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    val isLoad = viewModel.isLoad.collectAsState()
    val error = viewModel.error.collectAsState()
    val res = viewModel.res.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 20.dp)
    ) {
        Text(
            "Добавьте новое растение"
        )
        Spacer(modifier = Modifier.height(30.dp))

        TextField(
            value = name,
            onValueChange = {name = it},
            label = { Text("Название") }
        )
        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = description,
            onValueChange = {description = it},
            label = { Text("Описание") }
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(error.value, color = Color.Red)
        Spacer(modifier = Modifier.height(10.dp))
        if(isLoad.value){
            CircularProgressIndicator()
        }
        else{
            Button(onClick ={ viewModel.addPlant(name,description)}) {
                Text("Добавить")
            }
        }

        if(res.value){
            controller.navigate(NavigationRoot.MAIN)
        }


    }
}