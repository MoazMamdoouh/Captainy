package com.example.captainy.water_calculation.domain.repo

import com.example.captainy.water_calculation.domain.model.UserInfoEntity

interface WaterCalculationRepo {

    suspend fun insertUserInfo(userInfoEntity: UserInfoEntity)
    suspend fun getUserInfo() : UserInfoEntity
    suspend fun calculateDailyWaterNeed(userInfoEntity: UserInfoEntity)
}