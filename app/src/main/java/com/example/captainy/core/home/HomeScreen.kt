package com.example.captainy.core.home


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.captainy.R
import com.example.captainy.core.routes.Routes
import com.example.captainy.water_calculation.presentation.onBoarding.sharedPreference.OnBoardingSharedPreference


@Composable
fun HomeScreen(navController: NavHostController) {

    val featureList = arrayListOf("water", "food", "workout")
    Column(
        modifier = Modifier
            .background(color = Color.White)
            .fillMaxSize() ,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Your only limit is you \uD83D\uDCAA\uD83D\uDD25\uD83D\uDE80 "
            ,textAlign = TextAlign.Center
            , fontSize = 25.sp ,
            fontStyle = FontStyle.Italic ,
            fontWeight = FontWeight.W600 ,
            color = Color.Black
        )
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(30.dp)
        ) {
            items(featureList) { featureName ->
                FeaturesCard(featureName , navController)
            }
        }
    }
}

@Composable
fun FeaturesCard(featureName: String, navController: NavHostController) {

    val context = LocalContext.current
    when (featureName) {
        "water" -> {
            val waterAnimation
            by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.water_animation))
            val progress by animateLottieCompositionAsState(
                composition = waterAnimation,
                isPlaying = true,
                iterations = LottieConstants.IterateForever
            )
            Card(
                modifier = Modifier
                    .padding(20.dp)
                    .height(100.dp)
                    .aspectRatio(3f),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(20.dp) ,
                onClick = {
                    if (OnBoardingSharedPreference.getOnBoardingState(context))
                        navController.navigate(Routes.WATER.toString())else
                    navController.navigate(Routes.WATERBOARDING.toString())
                }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    LottieAnimation(
                        composition = waterAnimation, progress, modifier = Modifier.fillMaxSize()
                            .graphicsLayer(
                                scaleX = 3.0f
                            )
                    )
                    Text(
                        "Water Calculator",
                        fontSize = 20.sp,
                        fontFamily = FontFamily(Font(R.font.sigmar)),
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        "food" -> {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .height(100.dp)
                    .aspectRatio(3f),
                colors = CardDefaults.cardColors(containerColor = Color.Black),
                elevation = CardDefaults.cardElevation(20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Food Section",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        "workout" -> {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .height(100.dp)
                    .aspectRatio(3f), colors = CardDefaults.cardColors(containerColor = Color.Gray),
                elevation = CardDefaults.cardElevation(20.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "WorkOut",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}