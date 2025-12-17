package com.example.examapplication.domain.usecase

import com.example.examapplication.domain.models.Plants
import com.example.examapplication.domain.repository.ExamRepository

class GetPlantsUseCase(private val repository: ExamRepository) {
    suspend operator fun invoke():List<Plants>{
        return repository.getListPlants()
    }
}