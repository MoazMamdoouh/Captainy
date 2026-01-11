package com.example.captainy.water_calculation.data.repo

import com.example.captainy.water_calculation.data.local.WaterCalculationLocalDataSource
import com.example.captainy.water_calculation.domain.model.ProgressAndMills
import com.example.captainy.water_calculation.domain.model.UserDailyRecord
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import com.example.captainy.water_calculation.domain.repo.WaterCalculationRepo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class WaterCalculationRepoImpl @Inject constructor(
    private val waterCalculationLocalDataSource: WaterCalculationLocalDataSource
) : WaterCalculationRepo {
    override suspend fun insertUserInfo(userInfoEntity: UserInfoEntity) {
        waterCalculationLocalDataSource.insertUserInfo(userInfoEntity)
    }
    override suspend fun getUserInfo(): Flow<UserInfoEntity> {
        return waterCalculationLocalDataSource.getUserInfo()
    }
    override suspend fun addNewDailyRecord(userDailyRecord: UserDailyRecord) {
        waterCalculationLocalDataSource.addNEwDailyRecord(userDailyRecord)
    }

    override suspend fun getAllDailyRecords(): Flow<List<UserDailyRecord>> {
        return waterCalculationLocalDataSource.getAllDailyRecords()
    }

    override suspend fun getProgressAndMills(): Flow<ProgressAndMills> {
        return waterCalculationLocalDataSource.getProgressAndMills()
    }

    override suspend fun updateProgressAndMills(progress: Float, mills: Int) {
        waterCalculationLocalDataSource.updateProgressAndMills(progress , mills)
    }

}