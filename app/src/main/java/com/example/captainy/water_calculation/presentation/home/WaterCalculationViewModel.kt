package com.example.captainy.water_calculation.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import com.example.captainy.water_calculation.domain.repo.WaterCalculationRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WaterCalculationViewModel @Inject constructor(
   private val waterCalculationRepo: WaterCalculationRepo
) : ViewModel() {


    private val _onBoardingValidation = MutableStateFlow(false)
    val onBoardingValidation = _onBoardingValidation

    private val _userInfoObj = MutableSharedFlow <UserInfoEntity>()
    val userInfoObj = _userInfoObj.asSharedFlow()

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

     fun insertUserInfo(
         weight : String,height : String, age : String , wokeUpTime : String , sleepTime : String
        ,gender : String , isWorkout : Boolean , isTakingCreatine : Boolean  ){
        viewModelScope.launch(Dispatchers.IO) {
            waterCalculationRepo.insertUserInfo(
                UserInfoEntity(1,height , weight ,age,isWorkout , isTakingCreatine , wokeUpTime ,sleepTime ,gender)
            )
        }
    }

     fun getUserInfo() {
        viewModelScope.launch(Dispatchers.IO) {
         _userInfoObj.emit(waterCalculationRepo.getUserInfo())
        }
    }

}