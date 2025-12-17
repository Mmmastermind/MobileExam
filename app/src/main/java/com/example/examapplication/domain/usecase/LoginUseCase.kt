package com.example.examapplication.domain.usecase

import com.example.examapplication.domain.repository.ExamRepository

class LoginUseCase(private val repository: ExamRepository) {
    suspend operator fun invoke(password:String, email:String):Boolean{
       return repository.login(password,email)
    }
}