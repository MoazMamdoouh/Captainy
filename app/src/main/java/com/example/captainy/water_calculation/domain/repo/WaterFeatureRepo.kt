package com.example.captainy.water_calculation.domain.repo

import com.example.captainy.water_calculation.domain.model.UserInfoEntity

interface WaterFeatureRepo {

    suspend fun calculateDailyWaterNeed(userInfoEntity: UserInfoEntity)

}