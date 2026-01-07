package com.example.captainy.water_calculation.presentation.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.captainy.R

@Composable
 fun DailyRecords (){

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.water_section_home_record),
            fontFamily = FontFamily(Font(R.font.sigmar)),
            color = Color.Black,
            fontSize = 20.sp,
            modifier = Modifier.padding(5.dp)
        )

    }
 }

// drop of water as image ,,, time ,,,, 100ml
@Composable
fun RecordCard(){}