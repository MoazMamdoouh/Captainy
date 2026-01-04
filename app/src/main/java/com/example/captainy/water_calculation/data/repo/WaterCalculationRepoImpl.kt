package com.example.captainy.water_calculation.data.repo

import com.example.captainy.water_calculation.data.local.WaterCalculationLocalDataSource
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import com.example.captainy.water_calculation.domain.repo.WaterCalculationRepo

class WaterCalculationRepoImpl(
    private val waterCalculationLocalDataSource: WaterCalculationLocalDataSource
) : WaterCalculationRepo {
    override suspend fun insertUserInfo(userInfoEntity: UserInfoEntity) {
        waterCalculationLocalDataSource.insertUserInfo(userInfoEntity)
    }

    override suspend fun getUserInfo(): UserInfoEntity {
        TODO("Not yet implemented")
    }

    override suspend fun calculateDailyWaterNeed(userInfoEntity: UserInfoEntity) {
        TODO("Not yet implemented")
    }


}