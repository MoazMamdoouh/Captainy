package com.example.captainy.water_calculation.data.local

import com.example.captainy.water_calculation.domain.model.ProgressAndMills
import com.example.captainy.water_calculation.domain.model.UserDailyRecord
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import kotlinx.coroutines.flow.Flow

interface WaterCalculationLocalDataSource {
    suspend fun insertUserInfo(userInfoEntity: UserInfoEntity)
    suspend fun getUserInfo() : Flow<UserInfoEntity>
    suspend fun addNEwDailyRecord(userDailyRecord: UserDailyRecord)
    suspend fun getAllDailyRecords() : Flow<List<UserDailyRecord>>
    suspend fun getProgressAndMills() : Flow<ProgressAndMills>
    suspend fun updateProgressAndMills(progress:Float , mills : Int)
}