package com.example.examapplication.data.remote

import com.example.examapplication.data.dto.PlantsDto
import com.example.examapplication.data.dto.PlantsResponse
import com.example.examapplication.data.dto.RequestDto
import com.example.examapplication.data.dto.ResponceDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST

interface ExamApi {

    @POST("api/collections/users/auth-with-password")
    suspend fun login(@Body requestDto: RequestDto): ResponceDto

    @GET("api/collections/plants/records")
    suspend fun getListPlants(): PlantsResponse

    @POST("api/collections/plants/records")
    suspend fun addPlant(@Body plant: PlantsDto): PlantsDto
}