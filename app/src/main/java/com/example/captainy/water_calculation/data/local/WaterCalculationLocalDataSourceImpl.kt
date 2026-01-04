package com.example.captainy.water_calculation.data.local

import com.example.captainy.water_calculation.data.local.user_info.WaterDao
import com.example.captainy.water_calculation.domain.model.UserInfoEntity

class WaterCalculationLocalDataSourceImpl(
    private val waterDao: WaterDao
) : WaterCalculationLocalDataSource {
    override suspend fun insertUserInfo(userInfoEntity: UserInfoEntity) {
        waterDao.insertUserInfo(userInfoEntity)
    }

    override suspend fun getUserInfo(): UserInfoEntity {
        TODO("Not yet implemented")
    }
}