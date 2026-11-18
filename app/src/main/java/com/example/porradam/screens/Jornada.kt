package com.example.porradam.screens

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
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.porradam.data.JornadaPorra
import com.example.porradam.data.PorraDePrueba
import com.example.porradam.ui.theme.MontserratFontFamily
import com.example.porradam.ui.theme.components.Partido

class JornadaViewModel : ViewModel() {
    val jornadaActual: JornadaPorra = PorraDePrueba.jornadas.first()
}

@Composable
fun JornadaRuta(
    alias: String,
    modifier: Modifier = Modifier,
    vm: JornadaViewModel = viewModel()
) {
    Jornada(
        alias = alias,
        jornada = vm.jornadaActual,
        modifier = modifier
    )
}

@Composable
fun Jornada(
    alias: String,
    jornada: JornadaPorra,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = jornada.titulo,
            color = Color.White,
            fontFamily = MontserratFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp
        )
        Text(
            text = "¡Hola, $alias! Tu porra para esta jornada",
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
                text = "Se cierra el: ${jornada.fechaCierre}",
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
                jornada.partidos.forEach { partido ->
                    Partido(
                        equipoLocal = partido.equipoLocal,
                        escudoLocal = partido.escudoLocal,
                        equipoVisitante = partido.equipoVisitante,
                        escudoVisitante = partido.escudoVisitante
                    )
                }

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