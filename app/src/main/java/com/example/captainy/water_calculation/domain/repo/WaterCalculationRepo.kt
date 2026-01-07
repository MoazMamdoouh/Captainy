package com.example.captainy.water_calculation.domain.repo

import com.example.captainy.water_calculation.domain.model.UserDailyRecord
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import kotlinx.coroutines.flow.Flow

interface WaterCalculationRepo {

    suspend fun insertUserInfo(userInfoEntity: UserInfoEntity)
    suspend fun getUserInfo() : UserInfoEntity
    suspend fun calculateDailyWaterNeed(userInfoEntity: UserInfoEntity)
    suspend fun addNewDailyRecord(userDailyRecord: UserDailyRecord)
    suspend fun getAllDailyRecords() : Flow<List<UserDailyRecord>>
}