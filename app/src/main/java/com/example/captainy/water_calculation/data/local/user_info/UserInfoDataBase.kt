package com.example.captainy.water_calculation.data.local.user_info

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.captainy.water_calculation.domain.model.UserDailyRecord
import com.example.captainy.water_calculation.domain.model.UserInfoEntity

@Database(entities = [UserInfoEntity::class , UserDailyRecord::class]   , version = 1)
abstract class UserInfoDataBase : RoomDatabase() {

    abstract fun waterDao() : WaterDao

    companion object {
        @Volatile
        private var INSTANCE : UserInfoDataBase? = null
        fun getInstance(context: Context) : UserInfoDataBase {
            return INSTANCE ?: synchronized(this){
                val instance = Room.databaseBuilder(context , UserInfoDataBase::class.java
                , "captainyt-dp").build()
                INSTANCE = instance
                instance
            }
        }
    }
}