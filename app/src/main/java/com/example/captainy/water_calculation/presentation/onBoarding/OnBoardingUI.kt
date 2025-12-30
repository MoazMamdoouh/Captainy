package com.example.captainy.water_calculation.presentation.onBoarding

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.captainy.R


@Composable
fun OnBoardingUI(onBoardingModel: Any, pageState: PagerState){
    onBoardingModel as OnBoardingModel
    Column(modifier = Modifier.fillMaxWidth()
    , verticalArrangement = Arrangement.Center) {
        Image(painter = painterResource(onBoardingModel.image) , contentDescription = "onBoarding" ,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .padding(15.dp))
        Spacer(
            modifier = Modifier.size(30.dp)
        )
        Text(
            text =  stringResource(id = onBoardingModel.title) ,
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            fontSize = 20.sp ,
            textAlign = TextAlign.Center ,
            fontFamily = FontFamily(Font(R.font.sigmar))
        )
        Spacer(
            modifier = Modifier.size(10.dp)
        )

        val lottieAnimation by rememberLottieComposition(
            LottieCompositionSpec.RawRes(onBoardingModel.animation))
        val progress by animateLottieCompositionAsState(
            composition = lottieAnimation,
            isPlaying = true,
            iterations = LottieConstants.IterateForever
        )

        LottieAnimation(
            composition = lottieAnimation, progress, modifier = Modifier
                .height(200.dp)
                .fillMaxWidth()
        )
        Spacer(
            modifier = Modifier.size(10.dp)
        )
        Text(
            text = stringResource(onBoardingModel.shortWords) ,
            modifier = Modifier.fillMaxWidth() ,
            fontSize = 16.sp ,
            textAlign = TextAlign.Center
        )

        if(pageState.currentPage == 1){
            Spacer(
                modifier = Modifier.size(5.dp)
            )
                Text(
                    text = "Track your water intake easily" ,
                    modifier = Modifier.fillMaxWidth() ,
                    fontSize = 16.sp ,
                    textAlign = TextAlign.Center
                )
        }

    }

}