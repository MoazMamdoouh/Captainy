package com.example.captainy.water_calculation.presentation.home

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.captainy.R
import com.example.captainy.water_calculation.domain.model.UserDailyRecord
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import com.example.captainy.water_calculation.domain.repo.WaterCalculationRepo
import com.example.captainy.water_calculation.domain.use_case.CalculateDailyWaterNeed
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject

private const val DRINK_AMOUNT = 100

@HiltViewModel
class WaterCalculationViewModel @Inject constructor(
    private val waterCalculationRepo: WaterCalculationRepo,
    private val calculateDailyWaterNeed: CalculateDailyWaterNeed
) : ViewModel() {


    private val _onBoardingValidation = MutableStateFlow(false)
    val onBoardingValidation = _onBoardingValidation

    private val _isGettingStart = mutableStateOf(false)
    val isGettingStart = _isGettingStart

    private val _waterProgress = MutableStateFlow(0f)
    val waterProgress = _waterProgress.asStateFlow()

    private val _waterInMills = MutableStateFlow(0)
    val waterInMills = _waterInMills.asStateFlow()

    private val _dailyWaterNeed = MutableStateFlow(0)
    val dailyWaterNeed = _dailyWaterNeed.asStateFlow()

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
            height.isNotEmpty() && weight.isNotEmpty() && age.isNotEmpty() && gender.isNotEmpty() && timeValidation(
                wokeUpTime,
                sleepTime
            )
    }

    private fun timeValidation(wokeUpTime: String, sleepTime: String): Boolean {
        val wakeParts = wokeUpTime.split(":")
        val sleepParts = sleepTime.split(":")

        val wakeHour = wakeParts[0].toInt()
        val wakeMinute = wakeParts[1].toInt()
        val sleepHour = sleepParts[0].toInt()
        val sleepMinute = sleepParts[1].toInt()

        val wakeInMinutes = wakeHour * 60 + wakeMinute
        val sleepInMinutes = sleepHour * 60 + sleepMinute

        val awakeMinutes = if (sleepInMinutes > wakeInMinutes) {
            sleepInMinutes - wakeInMinutes
        } else {
            (24 * 60 - wakeInMinutes) + sleepInMinutes
        }

        return awakeMinutes >= 6 * 60
    }

    fun getStart() {
        _isGettingStart.value = true
    }

    fun resetGetStart() {
        _isGettingStart.value = false
    }


    fun insertUserInfo(
        weight: String,
        height: String,
        age: String,
        wokeUpTime: String,
        sleepTime: String,
        gender: String,
        isWorkout: Boolean,
        isTakingCreatine: Boolean
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            waterCalculationRepo.insertUserInfo(
                UserInfoEntity(
                    1,
                    height,
                    weight,
                    age,
                    isWorkout,
                    isTakingCreatine,
                    wokeUpTime,
                    sleepTime,
                    gender,
                    0f,
                    0
                )
            )
        }
    }

    fun getDailyWaterNeed() {
        viewModelScope.launch(Dispatchers.IO) {
            waterCalculationRepo.getUserInfo().collect { userInfo ->
                _dailyWaterNeed.emit(calculateDailyWaterNeed(userInfo))
            }
        }
    }

    fun getProgressAndMills() {
        viewModelScope.launch(Dispatchers.IO) {
            waterCalculationRepo.getProgressAndMills().collect { progressAndMills ->
                _waterProgress.emit(progressAndMills.progress)
                _waterInMills.emit(progressAndMills.dailyMillyLiters)
            }
        }
    }

    fun increaseWaterProgressBar() {
        val dailyNeed = _dailyWaterNeed.value
        if (dailyNeed <= 0) return

        val newMills = (_waterInMills.value + DRINK_AMOUNT)
            .coerceAtMost(dailyNeed)

        val newProgress = newMills.toFloat() / dailyNeed.toFloat()

        _waterInMills.value = newMills
        _waterProgress.value = newProgress
        val time = LocalDateTime.now()
        addNewDailyRecord(time)
        viewModelScope.launch(Dispatchers.IO) {
            waterCalculationRepo.updateProgressAndMills(
                progress = _waterProgress.value,
                _waterInMills.value
            )
        }
    }

    private fun addNewDailyRecord(time: LocalDateTime) {
        viewModelScope.launch(Dispatchers.IO) {
            val record = UserDailyRecord(
                hour = time.hour, minuet = time.minute, image = R.drawable.smill_drop_of_water
            )
            waterCalculationRepo.addNewDailyRecord(record)
        }
    }

    fun getAllDailyRecords() {
        viewModelScope.launch(Dispatchers.IO) {
            waterCalculationRepo.getAllDailyRecords().collect { records ->
                _getDailyRecords.emit(records)
            }
        }
    }


}