package com.example.examapplication.di

import com.example.examapplication.data.remote.ExamApi
import com.example.examapplication.data.remote.ExamApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModul {

    @Provides
    @Singleton
    fun ProvidesExamApi(): ExamApi{
        return ExamApiService.create()
    }
}