package com.example.examapplication.presentation.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examapplication.domain.models.Plants
import com.example.examapplication.domain.usecase.GetPlantsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MainViewModel @Inject constructor(
    private val useCase: GetPlantsUseCase
): ViewModel() {

    private val _plants = MutableStateFlow<List<Plants>>(emptyList())
    val plants: StateFlow<List<Plants>> = _plants
    val isLosd = MutableStateFlow<Boolean>(false)

    private var AllPlants: List<Plants> = emptyList()
    val error = MutableStateFlow<String?>("")
    init{
        getPlants()
    }

    fun getPlants() {

        viewModelScope.launch {
            isLosd.value = true
            try{
                val res = useCase()
                _plants.value = res
                AllPlants = res
            } catch (e: Exception){
error.value = e.message
            } finally {
                isLosd.value = false
            }

            {

            }
        }
    }

    fun Filter(search:String){
        val FilterPlants = if(search.isNullOrEmpty()){
            AllPlants
        } else{
            AllPlants.filter {  plants ->
                plants.name.contains(search, true)
                        || plants.description.toString().contains(search, true)
            }
        }
        _plants.value = FilterPlants
    }
}