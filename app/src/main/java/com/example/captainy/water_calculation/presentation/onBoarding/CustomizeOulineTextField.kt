package com.example.captainy.water_calculation.presentation.onBoarding

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.captainy.ui.theme.babeBlue


@Composable
fun CustomizeOutlineTextField(
    value : String ,
    label: String,
    placeHolder: String,
    onTextChange : (String) -> Unit
){
    OutlinedTextField(
        value =value,
        onValueChange = { it ->
            onTextChange(it)
        },
        maxLines = 1,
        label = { Text( label) },
        placeholder = {
           Text( placeHolder)
        },
        modifier = Modifier.padding(10.dp) ,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number) ,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = babeBlue,
            unfocusedBorderColor = babeBlue,
            focusedLabelColor = babeBlue,
            cursorColor = babeBlue,
            focusedTextColor = Color.Black,
            unfocusedTextColor = Color.Black
        )
    )
}