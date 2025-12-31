package com.example.captainy.water_calculation.domain.model

data class UserInfo(
    val height : String ,
    val weight : String ,
    val age  : String ,
    val isWorkOut : Boolean = false ,
    val isTakingCreatine : Boolean = false ,
    val wokeUpTime : String ,
    val sleepTime : String ,
    val gender : String
)
