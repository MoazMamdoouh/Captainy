package com.example.captainy.water_calculation.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.captainy.R
import com.example.captainy.water_calculation.domain.model.UserDailyRecord
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import com.example.captainy.water_calculation.domain.repo.WaterCalculationRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class WaterCalculationViewModel @Inject constructor(
   private val waterCalculationRepo: WaterCalculationRepo
) : ViewModel() {


    private val _onBoardingValidation = MutableStateFlow(false)
    val onBoardingValidation = _onBoardingValidation

    private val _waterProgress = MutableStateFlow(0f)
    val waterProgress = _waterProgress

    private val _getDailyRecords = MutableStateFlow<List<UserDailyRecord>>(emptyList())
    val getDailyRecords = _getDailyRecords.asStateFlow()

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

    fun increaseWaterProgressBar() {
        if (_waterProgress.value < 1f){
            val time = LocalDateTime.now()
            addNewDailyRecord(time)
            _waterProgress.value += (0.1f).coerceAtMost(1f)
        }
    }

    private fun addNewDailyRecord(time : LocalDateTime){
        viewModelScope.launch(Dispatchers.IO) {
            val record = UserDailyRecord( hour =  time.hour , minuet =  time.minute , image =  R.drawable.smill_drop_of_water )
            waterCalculationRepo.addNewDailyRecord(record)
        }
    }

    fun getAllDailyRecords() {
        viewModelScope.launch(Dispatchers.IO) {
            waterCalculationRepo.getAllDailyRecords().collect{ records ->
                _getDailyRecords.emit(records)
            }
        }
    }


}