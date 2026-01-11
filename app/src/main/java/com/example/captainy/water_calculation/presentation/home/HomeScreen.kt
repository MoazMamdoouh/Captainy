package com.example.captainy.water_calculation.presentation.home

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.captainy.R

@Composable
fun HomeScreen(waterCalculationViewModel: WaterCalculationViewModel = hiltViewModel()){

    val progress = waterCalculationViewModel.waterProgress.collectAsStateWithLifecycle()
    val mills = waterCalculationViewModel.waterInMills.collectAsStateWithLifecycle()
    val animatedProgress by animateFloatAsState(
        targetValue = progress.value,
        animationSpec = tween(
            durationMillis = 800,
            easing = FastOutSlowInEasing
        )
    )
    LaunchedEffect(Unit) {
        waterCalculationViewModel.getProgressAndMills()
    }
    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.White) ,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Image(painterResource(R.drawable.talking_water_drop) , contentDescription = "water drop"
         , modifier = Modifier.height(150.dp)
                .fillMaxWidth())

        Box(
            contentAlignment = Alignment.Center
        ) {
            CircleProgress(animatedProgress)
            DailyWater(waterCalculationViewModel , mills)
        }
        Image(painter = painterResource(R.drawable.bleck_up_arrow) , contentDescription = "up-arrow"
        , modifier = Modifier.padding(10.dp))
        Text(stringResource(R.string.water_section_home_confirm))

        Spacer(Modifier.height(8.dp))
        DailyRecords(waterCalculationViewModel)
    }
}