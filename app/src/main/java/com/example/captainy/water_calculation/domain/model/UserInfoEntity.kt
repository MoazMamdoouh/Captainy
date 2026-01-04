package com.example.captainy.water_calculation.domain.model

import androidx.room.Entity

@Entity(tableName = "user_info")
data class UserInfoEntity(
    val height : String ,
    val weight : String ,
    val age  : String ,
    val isWorkOut : Boolean  ,
    val isTakingCreatine : Boolean  ,
    val wokeUpTime : String ,
    val sleepTime : String ,
    val gender : String
)
