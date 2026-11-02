package com.example.porradam.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.porradam.ui.theme.MontserratFontFamily

@Composable
fun Partido(modifier: Modifier = Modifier, equipoLocal: String, equipoVisitante: String) {
    var golesLocal by remember { mutableStateOf(0) }
    var golesVisitante by remember { mutableStateOf(0) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = equipoLocal,
            color = Color.Black,
            fontFamily = MontserratFontFamily,
            fontSize = 12.sp,
            modifier = Modifier.weight(1f)
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "$golesLocal",
                color = Color.Black,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(end = 8.dp)
            )
            TextButton(
                onClick = { if (golesLocal > 0) golesLocal-- },
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Text("-", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
            TextButton(
                onClick = { golesLocal++ },
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Text("+", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = equipoVisitante,
            color = Color.Black,
            fontFamily = MontserratFontFamily,
            fontSize = 12.sp,
            modifier = Modifier.weight(1f)
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "$golesVisitante",
                color = Color.Black,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(end = 8.dp)
            )
            TextButton(
                onClick = { if (golesVisitante > 0) golesVisitante-- },
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Text("-", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
            TextButton(
                onClick = { golesVisitante++ },
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                Text("+", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            }
        }

    }
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 8.dp),
        thickness = 1.dp,
        color = Color.LightGray
    )
}