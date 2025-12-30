package com.example.captainy.water_calculation.presentation.onBoarding

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.example.captainy.ui.theme.babeBlue


@Composable
fun TimeRow(
    title: String,
    time: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.weight(0.5f)
        )

        TextButton(onClick = onClick) {
            Text(
                text = if (time.isEmpty()) "Select time" else time,
                color = babeBlue,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
