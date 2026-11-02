package com.example.porradam.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.porradam.R
import com.example.porradam.ui.theme.MontserratFontFamily
import com.example.porradam.ui.theme.components.Background
import com.example.porradam.ui.theme.components.Partido

@Composable
fun Jornada(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize()) {
        Background(modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                text = "Jornada 1",
                color = Color.White,
                fontFamily = MontserratFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 26.sp
            )
            Text(
                text = "Tu porra para esta jornada",
                color = Color.White.copy(alpha = 0.9f),
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.CalendarToday,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.8f),
                    modifier = Modifier.padding(end = 6.dp)
                )
                Text(
                    text = "Se cierra el: Sáb 12 oct · 16:00",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Partido(
                        equipoLocal = "Atlético Madrid",
                        escudoLocal = R.drawable.escudo_atletico,
                        equipoVisitante = "Real Madrid",
                        escudoVisitante = R.drawable.escudo_madrid
                    )
                    Partido(
                        equipoLocal = "FC Barcelona",
                        escudoLocal = R.drawable.escudo_barcelona,
                        equipoVisitante = "Villarreal CF",
                        escudoVisitante = R.drawable.escudo_villarreal
                    )
                    Partido(
                        equipoLocal = "Sevilla FC",
                        escudoLocal = R.drawable.escudo_sevilla,
                        equipoVisitante = "Real Sociedad",
                        escudoVisitante = R.drawable.escudo_realsociedad
                    )
                    Partido(
                        equipoLocal = "Betis",
                        escudoLocal = R.drawable.escudo_betis,
                        equipoVisitante = "Valencia CF",
                        escudoVisitante = R.drawable.escudo_valencia
                    )
                    Partido(
                        equipoLocal = "Athletic Club",
                        escudoLocal = R.drawable.escudo_athletic,
                        equipoVisitante = "Celta de Vigo",
                        escudoVisitante = R.drawable.escudo_celta
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { /* Guardar pronósticos */ },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Text(
                            text = "Guardar pronósticos",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }
            }
        }
    }
}