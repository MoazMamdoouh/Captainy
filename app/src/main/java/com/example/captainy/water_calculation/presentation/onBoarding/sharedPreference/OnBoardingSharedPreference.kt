package com.example.captainy.water_calculation.presentation.onBoarding.sharedPreference

import android.content.Context
import android.content.Context.MODE_PRIVATE

object OnBoardingSharedPreference {

    private const val PREF_NAME = "UserPreferences"
    private const val KEY_ONBOARDING_DONE = "onboarding_done"

    fun saveOnBoardingState(context: Context, isCompleted: Boolean) {
        val sharedPreferences =
            context.getSharedPreferences(PREF_NAME, MODE_PRIVATE)

        sharedPreferences.edit()
            .putBoolean(KEY_ONBOARDING_DONE, isCompleted)
            .apply()
    }

    fun getOnBoardingState(context: Context): Boolean {
        val sharedPreferences =
            context.getSharedPreferences(PREF_NAME, MODE_PRIVATE)

        return sharedPreferences.getBoolean(KEY_ONBOARDING_DONE, false)
    }
}
