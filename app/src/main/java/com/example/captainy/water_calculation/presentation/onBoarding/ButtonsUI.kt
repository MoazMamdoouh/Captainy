package com.example.captainy.water_calculation.presentation.onBoarding

import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.captainy.ui.theme.babeBlue

@Composable
fun ButtonsUI (
    buttonText: String,
    onClick: () -> Unit,
    enableButton: Boolean,
) {

    Button(
        onClick = onClick ,
        modifier = Modifier.clip(RoundedCornerShape(10.dp)) ,
        colors = ButtonDefaults.buttonColors(babeBlue) ,
        enabled = enableButton
    ) {
        Text(text = buttonText)
    }
}