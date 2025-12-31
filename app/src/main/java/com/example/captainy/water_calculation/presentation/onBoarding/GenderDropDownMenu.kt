package com.example.captainy.water_calculation.presentation.onBoarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.captainy.R
import com.example.captainy.ui.theme.babeBlue

@Composable
fun GenderDropDownMenu(
    onClicked : (Int) -> Unit
) {

    val expanded = remember { mutableStateOf(false) }
    val selectedGender = remember { mutableIntStateOf(R.string.water_section_onBoarding_gender) }

    Box(modifier = Modifier.padding(16.dp)) {

        Button(
            modifier = Modifier.width(200.dp),
            onClick = { expanded.value = !expanded.value },
            shape = RoundedCornerShape(4.dp),
            colors = ButtonDefaults.buttonColors(containerColor = babeBlue)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Icon(
                    imageVector = if (expanded.value)
                        Icons.Filled.KeyboardArrowUp
                    else
                        Icons.Filled.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Color.White
                )

                Text(
                    text = stringResource(selectedGender.intValue),
                    color = Color.White
                )
            }
        }

        DropdownMenu(
            expanded = expanded.value,
            onDismissRequest = { expanded.value = false }
        ) {

            DropdownMenuItem(
                text = { Text(stringResource(R.string.water_section_onBoarding_gender_male)) },
                onClick = {
                    selectedGender.intValue = R.string.water_section_onBoarding_gender_male
                    expanded.value = false
                    onClicked(R.string.water_section_onBoarding_gender_male)
                }
            )

            DropdownMenuItem(
                text = { Text(stringResource(R.string.water_section_onBoarding_gender_female)) },
                onClick = {
                    selectedGender.intValue = R.string.water_section_onBoarding_gender_female
                    expanded.value = false
                    onClicked(R.string.water_section_onBoarding_gender_female)
                }
            )
        }
    }
}
