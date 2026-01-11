package com.example.captainy.water_calculation.data.local.user_info

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.captainy.water_calculation.domain.model.ProgressAndMills
import com.example.captainy.water_calculation.domain.model.UserDailyRecord
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WaterDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserInfo(userInfoEntity: UserInfoEntity)

    @Insert
    suspend fun addNewDailyRecord(userDailyRecord: UserDailyRecord)


    @Query("SELECT * FROM user_info")
    fun getUserInfo() : Flow<UserInfoEntity>

    @Query("SELECT * FROM daily_records")
    fun getAllDailyRecords() : Flow<List<UserDailyRecord>>

    @Query("SELECT progress , dailyMillyLiters FROM user_info WHERE id = 1  ")
    fun getProgressAndMills() : Flow<ProgressAndMills>

    @Query("UPDATE user_info SET progress =:progress, dailyMillyLiters =:mills WHERE id = 1 ")
    suspend fun updateProgressAndMills(progress : Float , mills : Int)

}