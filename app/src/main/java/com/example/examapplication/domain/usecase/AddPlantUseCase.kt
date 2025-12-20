package com.example.examapplication.domain.usecase

import com.example.examapplication.domain.models.Plants
import com.example.examapplication.domain.repository.ExamRepository

class AddPlantUseCase(val repository: ExamRepository) {
    suspend operator fun invoke(plants: Plants): Boolean {
        return repository.addPlant(plants)
    }
}