package com.example.captainy.water_calculation.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.captainy.R


@Composable
fun HomeScreen(){

    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.White)
    ) {
        Image(painterResource(R.drawable.talking_water_drop) , contentDescription = "water drop"
         , modifier = Modifier.height(200.dp)
                .fillMaxWidth())
    }
}