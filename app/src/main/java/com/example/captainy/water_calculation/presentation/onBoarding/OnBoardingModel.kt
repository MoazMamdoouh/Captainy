package com.example.captainy.water_calculation.presentation.onBoarding

import androidx.annotation.DrawableRes
import com.example.captainy.R

sealed class OnBoardingModel(
    @DrawableRes val image : Int ,
    val title : Int ,
    val animation : Int ,
    val shortWords : Int
) {

    object IntroductionScreen : OnBoardingModel(
        image = R.drawable.muscles_water_drop ,
        title = R.string.water_section_onBoarding_intro_title ,
        animation = R.raw.glass_water ,
        shortWords = R.string.water_section_onBoarding_intro_short_words
    )
    object MiddleScreen : OnBoardingModel(
        image = R.drawable.intro_water_drop ,
        title = R.string.water_section_onBoarding_middle_title ,
        animation = R.raw.times_up ,
        shortWords = R.string.water_section_onBoarding_middle_short_words
    )

}