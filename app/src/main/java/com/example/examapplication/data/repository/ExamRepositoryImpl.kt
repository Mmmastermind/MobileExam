package com.example.examapplication.data.repository

import com.example.examapplication.data.dto.RequestDto
import com.example.examapplication.data.mapper.PlantsMapper
import com.example.examapplication.data.remote.ExamApi
import com.example.examapplication.domain.models.Plants
import com.example.examapplication.domain.repository.ExamRepository

class ExamRepositoryImpl(private  val api: ExamApi): ExamRepository {
    override suspend fun login(password: String, email: String): Boolean {

        val res = api.login(RequestDto (password,email))
        return res.record?.id!=null
    }

    override suspend fun getListPlants():List<Plants>{
        val res = api.getListPlants()
        val y = res.items
        val PlantList = PlantsMapper.toDomainList(y)
        return PlantList
    }

    override suspend fun addPlant(plants: Plants): Boolean {
        val NewPlant = PlantsMapper.toData(plants)
        val res = api.addPlant(NewPlant)
        return res.id!=null
    }
}