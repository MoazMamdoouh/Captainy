package com.example.captainy.water_calculation.data.local

import com.example.captainy.water_calculation.domain.model.UserInfoEntity

interface WaterCalculationLocalDataSource {
    suspend fun insertUserInfo(userInfoEntity: UserInfoEntity)
    suspend fun getUserInfo() : UserInfoEntity
}