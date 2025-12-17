package com.example.examapplication.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examapplication.domain.usecase.LoginUseCase
import com.example.examapplication.presentation.utils.ValidEmail
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
 private val useCase: LoginUseCase
): ViewModel() {

    val exist = MutableStateFlow<Boolean?>(null)
    val isLoad = MutableStateFlow<Boolean>(false)
    val error = MutableStateFlow<String?>("")

    fun login(password:String, email:String){
        viewModelScope.launch {
val res = ValidEmail(email)
            if(password=="" || !res ){
error.value = "Поля введены неверно"
            }
            else{
                try {
                    isLoad.value = true
                    error.value = ""
                    val res = useCase(email,password)
                    exist.value = res
                }
                catch (e: Exception){
                    error.value = e.message
                } finally {
                    isLoad.value = false
                }
            }

            }
        }
    }
