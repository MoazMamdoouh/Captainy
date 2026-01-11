package com.example.captainy.water_calculation.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_info")
data class UserInfoEntity(
    @PrimaryKey
    val id : Int ,
    val height : String ,
    val weight : String ,
    val age  : String ,
    val isWorkOut : Boolean  ,
    val isTakingCreatine : Boolean  ,
    val wokeUpTime : String ,
    val sleepTime : String ,
    val gender : String ,
    val progress : Float ,
    val dailyMillyLiters : Int
)
