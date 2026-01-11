package com.example.captainy.water_calculation.data.local

import com.example.captainy.water_calculation.data.local.user_info.WaterDao
import com.example.captainy.water_calculation.domain.model.ProgressAndMills
import com.example.captainy.water_calculation.domain.model.UserDailyRecord
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class WaterCalculationLocalDataSourceImpl @Inject constructor(
    private val waterDao: WaterDao
) : WaterCalculationLocalDataSource {
    override suspend fun insertUserInfo(userInfoEntity: UserInfoEntity) {
        waterDao.insertUserInfo(userInfoEntity)
    }

    override suspend fun getUserInfo(): Flow<UserInfoEntity> {
        return waterDao.getUserInfo()
    }

    override suspend fun addNEwDailyRecord(userDailyRecord: UserDailyRecord) {
        waterDao.addNewDailyRecord(userDailyRecord)
    }

    override suspend fun getAllDailyRecords(): Flow<List<UserDailyRecord>> {
        return waterDao.getAllDailyRecords()
    }

    override suspend fun getProgressAndMills(): Flow<ProgressAndMills> {
        return waterDao.getProgressAndMills()
    }

    override suspend fun updateProgressAndMills(progress: Float, mills: Int) {
        waterDao.updateProgressAndMills(progress , mills)
    }

}