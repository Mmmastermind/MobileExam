package com.example.examapplication.domain.repository

import com.example.examapplication.domain.models.Plants

interface ExamRepository {
    suspend fun login(password:String,email:String):Boolean
    suspend fun getListPlants(): List<Plants>
    suspend fun addPlant(plants: Plants): Boolean
}