package com.example.captainy.water_calculation.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.captainy.R
import com.example.captainy.ui.theme.babeBlue

@Composable
fun DailyWater(waterCalculationViewModel: WaterCalculationViewModel, mills: State<Int>) {

    val progress = waterCalculationViewModel.waterProgress.collectAsStateWithLifecycle()
    val dailyWaterNeed = waterCalculationViewModel.dailyWaterNeed.collectAsStateWithLifecycle()
    val progressRatio = mills.value.toFloat() / dailyWaterNeed.value.toFloat()

    LaunchedEffect(Unit) {
        waterCalculationViewModel.getDailyWaterNeed()
    }
    BoxWithConstraints(
        contentAlignment = Alignment.Center,
        modifier = Modifier.padding(20.dp)
    ) {
        val circleSize = minOf(maxWidth, maxHeight) * 0.6f
        Box(
            modifier = Modifier
                .size(circleSize)
                .shadow(8.dp, CircleShape)
                .background(Color.White, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row {
                    Text("${mills.value}", color = babeBlue, fontSize = 30.sp)
                    Text("/${dailyWaterNeed.value}", fontSize = 30.sp)
                }
                Text(text = stringResource(R.string.water_section_home_target))
            }
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .offset(y = (-circleSize * 0f))
                    .size(
                        width = circleSize * 0.75f,
                        height = circleSize * 0.22f
                    )
                    .drawBehind {
                        val path = Path().apply {
                            // Start bottom-left
                            moveTo(0f, size.height)

                            // Left curve up
                            cubicTo(
                                size.width * 0.15f, size.height * 0.1f,
                                size.width * 0.35f, 0f,
                                size.width * 0.5f, 0f
                            )

                            // Right curve down
                            cubicTo(
                                size.width * 0.65f, 0f,
                                size.width * 0.85f, size.height * 0.1f,
                                size.width, size.height
                            )

                            // Close shape
                            lineTo(size.width, size.height)
                            lineTo(0f, size.height)
                            close()
                        }

                        drawPath(path, color = if (progress.value < progressRatio) babeBlue else Color.LightGray)
                    }
                    .pointerInput(Unit) {
                        detectTapGestures {
                            if (progress.value < progressRatio) {
                                waterCalculationViewModel.increaseWaterProgressBar()
                            }                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "+100 ml",
                    color = Color.Black,
                    fontSize = 16.sp ,
                    fontWeight = FontWeight.Bold
                )
            }


        }
    }
}
