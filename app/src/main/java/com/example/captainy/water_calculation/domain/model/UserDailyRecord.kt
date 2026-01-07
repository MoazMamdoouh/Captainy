package com.example.captainy.water_calculation.domain.model

import androidx.annotation.DrawableRes
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "daily_records")
data class UserDailyRecord(
    @PrimaryKey(autoGenerate = true)
    val id : Int = 0  ,
    val hour : Int ,
    val minuet : Int ,
    @DrawableRes val image : Int
)
