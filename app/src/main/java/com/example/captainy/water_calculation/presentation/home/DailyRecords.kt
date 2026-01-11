package com.example.captainy.water_calculation.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.captainy.R
import com.example.captainy.water_calculation.domain.model.UserDailyRecord

@Composable
 fun DailyRecords(waterCalculationViewModel: WaterCalculationViewModel) {

     val records = waterCalculationViewModel.getDailyRecords.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        waterCalculationViewModel.getAllDailyRecords()
    }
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

        Card(
            modifier = Modifier
                .padding(10.dp)
                .height(200.dp)
                .fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(20.dp)
        ) {
            LazyColumn {
                itemsIndexed(records.value){ _ , record ->
                    RecordCard(record)
                }
            }
        }

    }
 }

@Composable
fun RecordCard(record: UserDailyRecord) {

    Row(
        modifier = Modifier.padding(10.dp)
            .fillMaxSize() ,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(painter = painterResource(record.image) , contentDescription = "drop-of-water"
         , modifier = Modifier.size(25.dp)
                .padding(start = 5.dp , end =  0.dp, top =  0.dp , bottom =  0.dp)
        )
        Spacer(Modifier.width(40.dp))
        Text(text = "${record.hour} : ${record.minuet}"
            , fontSize = 20.sp , textAlign = TextAlign.Center)
        Spacer(Modifier.weight(1f))
        Text(text = "100 ml" , fontSize = 20.sp )
    }
}