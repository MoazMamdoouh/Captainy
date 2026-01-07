package com.example.captainy.water_calculation.presentation.home

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.captainy.ui.theme.babeBlue

@Composable
fun CircleProgress(
    progress: Float,
    modifier: Modifier = Modifier.size(300.dp)
){

    Canvas(modifier = modifier) {
        val strokeWidth = 10.dp.toPx()
        drawArc(
            color = Color.LightGray,
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            style = Stroke(
                width = strokeWidth,
                cap = StrokeCap.Round
            )
        )
        drawArc(
            color = babeBlue,
            startAngle = 180f,
            sweepAngle = 180f * progress,
            useCenter = false,
            style = Stroke(
                width = strokeWidth,
                cap = StrokeCap.Round
            )
        )
    }

}