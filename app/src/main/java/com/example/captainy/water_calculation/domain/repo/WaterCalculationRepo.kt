package com.example.captainy.water_calculation.domain.repo

import com.example.captainy.water_calculation.domain.model.ProgressAndMills
import com.example.captainy.water_calculation.domain.model.UserDailyRecord
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import kotlinx.coroutines.flow.Flow

interface WaterCalculationRepo {

    suspend fun insertUserInfo(userInfoEntity: UserInfoEntity)
    suspend fun getUserInfo() : Flow<UserInfoEntity>
    suspend fun addNewDailyRecord(userDailyRecord: UserDailyRecord)
    suspend fun getAllDailyRecords() : Flow<List<UserDailyRecord>>
    suspend fun getProgressAndMills() : Flow<ProgressAndMills>
    suspend fun updateProgressAndMills(progress:Float , mills : Int)
}