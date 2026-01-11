package com.example.captainy.water_calculation.presentation.onBoarding

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import com.example.captainy.ui.theme.babeBlue
import com.example.captainy.water_calculation.domain.model.UserTime


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePickerDialog(
    onTimeSelected: (UserTime) -> Unit,
    onDismiss: () -> Unit
) {
    val timePickerState = rememberTimePickerState(
        initialHour = 12,
        initialMinute = 0,
        is24Hour = false
    )
    Column {
        AlertDialog(
            onDismissRequest = { onDismiss() },
            confirmButton = {
                TextButton(onClick = {
                    onTimeSelected(
                        UserTime(
                            hour = timePickerState.hour,
                            minute = timePickerState.minute
                        )
                    )
                    onDismiss()
                }, colors = ButtonDefaults.textButtonColors(
                    contentColor = babeBlue
                )) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { onDismiss() }, colors = ButtonDefaults.textButtonColors(
                    contentColor = babeBlue
                )) {
                    Text("Cancel")
                }
            },
            text = {
                TimePicker(state = timePickerState)
            }
        )
    }
}