package com.example.examapplication.presentation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.examapplication.presentation.components.PlantCard
import com.example.examapplication.presentation.navigation.NavigationRoot
import com.example.examapplication.presentation.viewmodel.MainViewModel

@Composable
fun MainScreen(navController: NavController, viewModel: MainViewModel = hiltViewModel()){

    var Search by remember{ mutableStateOf<String>("")}

    val plants = viewModel.plants.collectAsState()
    val isLoad = viewModel.isLosd.collectAsState()
    val error = viewModel.error.collectAsState()

    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "Все растения",
            modifier = Modifier.padding(15.dp),
            style = MaterialTheme.typography.bodyLarge
            )
        Text(error.value.toString(), color = Color.Red)
        TextField(
            Search,
            onValueChange = { newText->
                Search = newText
viewModel.Filter(Search)
            }
        )
        Spacer(modifier = Modifier.height(10.dp))
        Button(onClick = {navController.navigate(NavigationRoot.ADD)}) {
            Text("Добавить")
        }
        Spacer(modifier = Modifier.height(10.dp))
        if(isLoad.value) CircularProgressIndicator()
        LazyColumn {
             items(plants.value){ plant->
                 PlantCard(plant)

             }




        }
    }
}