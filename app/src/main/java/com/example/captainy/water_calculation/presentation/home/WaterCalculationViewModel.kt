package com.example.captainy.water_calculation.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import com.example.captainy.water_calculation.domain.repo.WaterFeatureRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class WaterCalculationViewModel(
   private val waterFeatureRepo: WaterFeatureRepo
) : ViewModel() {


    private val _onBoardingValidation = MutableStateFlow(false)
    val onBoardingValidation = _onBoardingValidation


     fun validation(
         height: String,
         weight: String,
         age: String,
         wokeUpTime: String,
         sleepTime: String,
         gender: String
     ) {
         _onBoardingValidation.value =
             height.isNotEmpty() &&
                     weight.isNotEmpty() &&
                     age.isNotEmpty() &&
                     wokeUpTime.isNotEmpty() &&
                     sleepTime.isNotEmpty() &&
                     gender.isNotEmpty()
    }

     fun calculateDailyWaterNeed(
         weight : String,height : String, age : String , wokeUpTime : String , sleepTime : String
        ,gender : String , isWorkout : Boolean , isTakingCreatine : Boolean  ){
        viewModelScope.launch {
            waterFeatureRepo.calculateDailyWaterNeed(
                UserInfoEntity(height , weight ,age,isWorkout , isTakingCreatine , wokeUpTime ,sleepTime ,gender)
            )
        }
    }

}