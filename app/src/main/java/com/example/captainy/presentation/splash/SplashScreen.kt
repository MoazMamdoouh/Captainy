package com.example.captainy.presentation.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color



@Composable
fun SplashScreen(){

    Box(
        modifier = Modifier.fillMaxSize()
            .background(color = Color.Black)
    ){
        Text(text = "Home page " , color = Color.White)
    }

}