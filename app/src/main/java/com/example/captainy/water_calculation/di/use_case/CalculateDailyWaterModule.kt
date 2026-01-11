package com.example.captainy.water_calculation.di.use_case

import com.example.captainy.water_calculation.domain.use_case.CalculateDailyWaterNeed
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object CalculateDailyWaterModule {

    @Provides
    @Singleton
    fun providesCalculateDailyWater() : CalculateDailyWaterNeed{
        return CalculateDailyWaterNeed()
    }

}