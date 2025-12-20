package com.example.examapplication.data.mapper

import com.example.examapplication.data.dto.PlantsDto
import com.example.examapplication.domain.models.Plants

object PlantsMapper {
    fun toDomain(dto: PlantsDto): Plants{
       val new =  Plants(
            id = dto.id,
            name = dto.name,
            description = dto.description,
           image = dto.image
        )
        return  new
    }

    fun toDomainList(dto:List<PlantsDto>): List<Plants>{
        return dto.map { toDomain(it) }
    }

    fun toData(plants: Plants): PlantsDto{
        val new = PlantsDto(
            plants.id,
            plants.name,
            plants.description,
            plants.image
        )
        return new
    }
}