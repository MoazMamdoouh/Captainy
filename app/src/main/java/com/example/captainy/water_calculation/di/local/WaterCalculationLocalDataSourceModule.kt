package com.example.captainy.water_calculation.di.local

import com.example.captainy.water_calculation.data.local.WaterCalculationLocalDataSource
import com.example.captainy.water_calculation.data.local.WaterCalculationLocalDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class WaterCalculationLocalDataSourceModule {

    @Binds
    @Singleton
    abstract fun bindsWaterCalculationLocalDataSource(localDataSourceImpl: WaterCalculationLocalDataSourceImpl)
    : WaterCalculationLocalDataSource
}