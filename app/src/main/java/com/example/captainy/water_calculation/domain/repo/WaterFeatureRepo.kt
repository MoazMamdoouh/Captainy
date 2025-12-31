package com.example.captainy.water_calculation.domain.repo

import com.example.captainy.water_calculation.domain.model.UserInfo

interface WaterFeatureRepo {

    suspend fun calculateDailyWaterNeed(userInfo: UserInfo)

}