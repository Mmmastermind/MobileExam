package com.example.examapplication.presentation.viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examapplication.domain.models.Plants
import com.example.examapplication.domain.usecase.AddPlantUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddViewModel @Inject constructor(
val useCase: AddPlantUseCase
): ViewModel() {

    var error = MutableStateFlow("")
    var isLoad = MutableStateFlow(false)
    var res = MutableStateFlow(false)

    fun addPlant(name: String, descr:String){
       viewModelScope.launch {
           if(name.isNullOrEmpty()||descr.isNullOrEmpty()){
               error.value = "Заполните все поля"
           } else{
               try {
                   isLoad.value = true
                   error.value = ""
                   val plants: Plants = Plants(null,name,descr,null)
                   res.value = useCase(plants)
               }
               catch (e: Exception){
                   error.value = e.message.toString()
               }
               finally {
                   isLoad.value = false
               }
           }



       }

    }
}