package com.example.captainy.water_calculation.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class WaterCalculationViewModel : ViewModel() {


    private val _onBoardingValidation = MutableStateFlow(false)
    val onBoardingValidation = _onBoardingValidation


     fun validation(height : String, weight : String , age : String , wokeUpTime : String , sleepTime : String   ) {
         _onBoardingValidation.value =
             height.isNotEmpty() &&
                     weight.isNotEmpty() &&
                     age.isNotEmpty() &&
                     wokeUpTime.isNotEmpty() &&
                     sleepTime.isNotEmpty()
    }

}