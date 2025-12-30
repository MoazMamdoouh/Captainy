package com.example.captainy.water_calculation.presentation.onBoarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.captainy.ui.theme.babeBlue


@Composable
fun IndicatorUI (
    pageSize : Int,
    currentPage : Int,
    isSelected: Color = babeBlue,
    notSelected: Color = Color.Black
){
    Row(
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        repeat(pageSize){
            Spacer(Modifier.size(2.5.dp))
            Box(
                modifier = Modifier.height(14.dp)
                    .width(width = if(it == currentPage) 32.dp else 16.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(color =if(it == currentPage) isSelected else notSelected )
            ) {
            }
        }
    }
}