package com.example.captainy.water_calculation.presentation.onBoarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.captainy.R
import com.example.captainy.water_calculation.domain.model.UserInfoEntity
import com.example.captainy.water_calculation.presentation.home.WaterCalculationViewModel

@Composable
fun OnBoardingDataScreenUI(
    waterCalculationViewModel: WaterCalculationViewModel = hiltViewModel()
) {

    val heightStr = remember { mutableStateOf("") }
    val weightStr = remember { mutableStateOf("") }
    val ageStr = remember { mutableStateOf("") }
    val isWorkOut = remember { mutableStateOf(false) }
    val isTakingCreatine = remember { mutableStateOf(false) }
    val showWokeUpTimerDialog = remember { mutableStateOf(false) }
    val showSleepTimerDialog = remember { mutableStateOf(false) }
    val wokeUpTimeStr = remember { mutableStateOf("") }
    val sleepTimeStr = remember { mutableStateOf("") }
    val genderStr = remember { mutableStateOf("") }
    val context = LocalContext.current
    val isGettingStart = waterCalculationViewModel.isGettingStart.value
    LaunchedEffect(
        heightStr.value,
        weightStr.value,
        ageStr.value,
        wokeUpTimeStr.value,
        sleepTimeStr.value ,
        genderStr.value
    ) {
        waterCalculationViewModel.validation(
            heightStr.value,
            weightStr.value,
            ageStr.value,
            wokeUpTimeStr.value,
            sleepTimeStr.value ,
            genderStr.value
        )
    }
    LaunchedEffect(isGettingStart) {
        if (isGettingStart) waterCalculationViewModel.insertUserInfo(
            weightStr.value , heightStr.value , ageStr.value , wokeUpTimeStr.value , sleepTimeStr.value ,
            genderStr.value , isWorkOut.value , isTakingCreatine.value
        )
        waterCalculationViewModel.resetGetStart()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {

        Text(
            text = stringResource(R.string.water_section_onBoarding_fill_the_form),
            fontSize = 22.sp,
            fontFamily = FontFamily(Font(R.font.sigmar)),
            modifier = Modifier.padding(vertical = 16.dp) ,
        )

        CustomizeOutlineTextField(
            value = heightStr.value,
            label = stringResource(R.string.water_section_onBoarding_height_label),
            placeHolder = stringResource(R.string.water_section_onBoarding_height_place_holder),
            onTextChange = { heightStr.value = it }
        )

        Spacer(Modifier.height(12.dp))

        CustomizeOutlineTextField(
            value = weightStr.value,
            label = stringResource(R.string.water_section_onBoarding_weight_label),
            placeHolder = stringResource(R.string.water_section_onBoarding_weight_place_holder),
            onTextChange = { weightStr.value = it }
        )

        Spacer(Modifier.height(12.dp))

        CustomizeOutlineTextField(
            value = ageStr.value,
            label = stringResource(R.string.water_section_onBoarding_age_label),
            placeHolder = stringResource(R.string.water_section_onBoarding_age_place_holder),
            onTextChange = { ageStr.value = it }
        )

        Spacer(Modifier.height(20.dp))

        CheckRow(
            text = stringResource(R.string.water_section_onBoarding_workOut_checkBox),
            checked = isWorkOut.value,
            onCheckedChange = { isWorkOut.value = it }
        )

        Spacer(Modifier.height(10.dp))

        CheckRow(
            text = stringResource(R.string.water_section_onBoarding_creatine_checkBox),
            checked = isTakingCreatine.value,
            onCheckedChange = { isTakingCreatine.value = it }
        )

        Spacer(Modifier.height(20.dp))

        TimeRow(
            title = stringResource(R.string.water_section_onBoarding_wokeUp_time_picker),
            time = wokeUpTimeStr.value,
            onClick = { showWokeUpTimerDialog.value = true }
        )

        Spacer(Modifier.height(12.dp))

        TimeRow(
            title = stringResource(R.string.water_section_onBoarding_sleep_time_picker),
            time = sleepTimeStr.value,
            onClick = { showSleepTimerDialog.value = true }
        )
        Spacer(Modifier.height(10.dp))

        GenderDropDownMenu(
            onClicked = {gender ->
                genderStr.value = context.getString(gender)
            }
        )

    }

    if (showWokeUpTimerDialog.value) {
        TimePickerDialog(
            onTimeSelected = {userTime ->
                wokeUpTimeStr.value = "${userTime.hour}:${userTime.minute}" },
            onDismiss = { showWokeUpTimerDialog.value = false }
        )
    }

    if (showSleepTimerDialog.value) {
        TimePickerDialog(
            onTimeSelected = { sleepTimeStr.value = "${it.hour}:${it.minute}" },
            onDismiss = { showSleepTimerDialog.value = false }
        )
    }
}
