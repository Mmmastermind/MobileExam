package com.example.examapplication.di

import com.example.examapplication.data.remote.ExamApi
import com.example.examapplication.data.repository.ExamRepositoryImpl
import com.example.examapplication.domain.repository.ExamRepository
import com.example.examapplication.domain.usecase.AddPlantUseCase
import com.example.examapplication.domain.usecase.GetPlantsUseCase
import com.example.examapplication.domain.usecase.LoginUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModul {

    @Provides
    @Singleton
    fun ProvidesRepository(api: ExamApi): ExamRepository{
        return ExamRepositoryImpl(api)
    }

    @Provides
    @Singleton
    fun ProvidesLoginUseCase(repository: ExamRepository): LoginUseCase{
        return LoginUseCase(repository)
    }

    @Provides
    @Singleton
    fun providesPlantsUseCase(repository: ExamRepository): GetPlantsUseCase{
        return GetPlantsUseCase(repository)
    }

    @Provides
    @Singleton
    fun ProvidesAddPlantUseCase(repository: ExamRepository): AddPlantUseCase{
        return AddPlantUseCase(repository)
    }

}