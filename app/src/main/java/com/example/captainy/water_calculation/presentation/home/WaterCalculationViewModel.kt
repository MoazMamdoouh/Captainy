package com.example.captainy.water_calculation.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.captainy.water_calculation.domain.model.UserInfo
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
        ,gender : String , isWorkout : Boolean = false  , isTakingCreatine : Boolean = false ){
        viewModelScope.launch {
            waterFeatureRepo.calculateDailyWaterNeed(
                UserInfo(height , weight ,age,isWorkout , isTakingCreatine , wokeUpTime ,sleepTime ,gender)
            )
        }
    }

}