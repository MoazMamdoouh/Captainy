package com.example.captainy.water_calculation.di.local

import android.content.Context
import com.example.captainy.water_calculation.data.local.user_info.UserInfoDataBase
import com.example.captainy.water_calculation.data.local.user_info.WaterDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class UserInfoDataBaseModule {

    @Provides
    @Singleton
    fun providesUserInfoDataBase(@ApplicationContext context: Context) : UserInfoDataBase{
        return UserInfoDataBase.getInstance(context)
    }
    @Provides
    fun providesWaterDao(userInfoDataBase: UserInfoDataBase): WaterDao {
        return userInfoDataBase.waterDao()
    }
}