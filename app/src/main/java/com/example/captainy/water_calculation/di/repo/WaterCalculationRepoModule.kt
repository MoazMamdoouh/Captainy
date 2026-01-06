package com.example.captainy.water_calculation.di.repo

import com.example.captainy.water_calculation.data.repo.WaterCalculationRepoImpl
import com.example.captainy.water_calculation.domain.repo.WaterCalculationRepo
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class WaterCalculationRepoModule {
    @Binds
    @Singleton
    abstract fun bindsWaterCalculationRepo(waterCalculationRepoImpl: WaterCalculationRepoImpl) : WaterCalculationRepo
}