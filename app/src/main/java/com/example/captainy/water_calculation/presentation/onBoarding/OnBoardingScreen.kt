package com.example.captainy.water_calculation.presentation.onBoarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.example.captainy.core.routes.Routes
import com.example.captainy.water_calculation.presentation.home.WaterCalculationViewModel
import com.example.captainy.water_calculation.presentation.onBoarding.sharedPreference.OnBoardingSharedPreference
import kotlinx.coroutines.launch


@Composable
fun OnBoardingScreen(
    navController: NavHostController ,
    waterCalculationViewModel: WaterCalculationViewModel = hiltViewModel()
) {

    val pages  = listOf(
        OnBoardingModel.IntroductionScreen,
        OnBoardingModel.MiddleScreen
    ) + 1

    val pageState = rememberPagerState { pages.size }
    val scope = rememberCoroutineScope()
    val isLastPage = pageState.currentPage == pages.lastIndex
    val isValid = waterCalculationViewModel.onBoardingValidation.collectAsState()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {

        HorizontalPager(
            state = pageState,
            modifier = Modifier.weight(1f) ,
            beyondViewportPageCount = 0
        ) { index ->
            if (index == pages.lastIndex){
                OnBoardingDataScreenUI(waterCalculationViewModel = waterCalculationViewModel)
            }
            else {
                OnBoardingUI(pages[index] , pageState )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            if (pageState.currentPage != 0) {
                ButtonsUI(
                    buttonText = "Previous",
                    onClick = {
                        scope.launch {
                            pageState.animateScrollToPage(
                                pageState.currentPage - 1
                            )
                        }
                    },
                    enableButton = true,
                )
            } else {
                Spacer(modifier = Modifier.width(80.dp))
            }

            IndicatorUI(
                pageSize = pages.size,
                currentPage = pageState.currentPage
            )
            ButtonsUI(
                buttonText = if (isLastPage) "Get Started" else "Next",
                onClick = {
                    if (isLastPage) {
                        OnBoardingSharedPreference.saveOnBoardingState(context , true)
                        navController.navigate(Routes.WATER.name) {
                            popUpTo(Routes.WATERBOARDING.name) {
                                inclusive = true
                            }
                        }
                        waterCalculationViewModel.getStart()
                    } else {
                        scope.launch {
                            pageState.animateScrollToPage(
                                pageState.currentPage + 1
                            )
                        }
                    }
                } ,
                enableButton = if (isLastPage) isValid.value else true
            )
        }
    }
}
