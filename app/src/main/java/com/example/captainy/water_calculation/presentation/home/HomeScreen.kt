package com.example.captainy.water_calculation.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.captainy.R
import com.example.captainy.water_calculation.domain.model.UserInfoEntity


@Composable
fun HomeScreen(waterCalculationViewModel: WaterCalculationViewModel = hiltViewModel()){

    val userObj = waterCalculationViewModel.userInfoObj.collectAsState(
        UserInfoEntity(1,"0","0","0",false ,false ,
            "0","0","male")
    )
    LaunchedEffect(Unit) {
        waterCalculationViewModel.getUserInfo()
    }
    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.White)
    ) {
        Image(painterResource(R.drawable.talking_water_drop) , contentDescription = "water drop"
         , modifier = Modifier.height(200.dp)
                .fillMaxWidth())

        Text(text = userObj.value.height)
        Text(text = userObj.value.weight)
        Text(text= userObj.value.age)
        Text(text = userObj.value.gender)
        Text(text = userObj.value.wokeUpTime)
    }
}