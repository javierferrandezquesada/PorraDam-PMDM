package com.example.porradam.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.porradam.data.JornadaPorra
import com.example.porradam.data.PorraDePrueba
import com.example.porradam.ui.theme.MontserratFontFamily

class ResultadosViewModel : ViewModel() {
    val jornadaActual: JornadaPorra = PorraDePrueba.jornadas.first()
    val totalPuntos: Int = jornadaActual.partidos.sumOf { it.puntos }
}

@Composable
fun ResultadosRuta(
    modifier: Modifier = Modifier,
    vm: ResultadosViewModel = viewModel()
) {
    Resultados(
        jornada = vm.jornadaActual,
        totalPuntos = vm.totalPuntos,
        modifier = modifier
    )
}

@Composable
fun Resultados(
    jornada: JornadaPorra,
    totalPuntos: Int,
    modifier: Modifier = Modifier
) {
    val verdeFondo = Color(0xFFD1FAE5)
    val verdeTexto = Color(0xFF047857)
    val rojoFondo = Color(0xFFFEE2E2)
    val rojoTexto = Color(0xFFB91C1C)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Resultados",
                    color = Color.White,
                    fontFamily = MontserratFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 26.sp
                )
                Text(
                    text = "Resultados oficiales y puntos obtenidos",
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 13.sp
                )
            }

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color.White.copy(alpha = 0.25f)
            ) {
                Text(
                    text = "${jornada.titulo} ▾",
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                jornada.partidos.forEachIndexed { indice, partido ->
                    val fondo = if (partido.puntos > 0) verdeFondo else rojoFondo
                    val colorTexto = if (partido.puntos > 0) verdeTexto else rojoTexto
                    val textoPts = if (partido.puntos > 0) "+${partido.puntos}" else "0"

                    FilaPartidoResultado(
                        equipoLocal = partido.equipoLocal,
                        escudoLocal = partido.escudoLocal,
                        golesLocal = "${partido.golesLocal ?: 0}",
                        equipoVisitante = partido.equipoVisitante,
                        escudoVisitante = partido.escudoVisitante,
                        golesVisitante = "${partido.golesVisitante ?: 0}",
                        miPronostico = partido.miPronostico,
                        textoPuntos = textoPts,
                        fondoPuntos = fondo,
                        colorTextoPuntos = colorTexto
                    )

                    if (indice < jornada.partidos.size - 1) {
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 10.dp),
                            color = Color(0xFFF1F5F9)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF8FAFC), shape = RoundedCornerShape(14.dp))
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "⭐", fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Total jornada",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color.Black
                        )
                    }
                    Text(
                        text = "+$totalPuntos pts",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF10B981)
                    )
                }
            }
        }
    }
}

@Composable
private fun FilaPartidoResultado(
    equipoLocal: String,
    escudoLocal: Int,
    golesLocal: String,
    equipoVisitante: String,
    escudoVisitante: Int,
    golesVisitante: String,
    miPronostico: String,
    textoPuntos: String,
    fondoPuntos: Color,
    colorTextoPuntos: Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = escudoLocal),
                    contentDescription = equipoLocal,
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = equipoLocal,
                    fontSize = 13.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = escudoVisitante),
                    contentDescription = equipoVisitante,
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = equipoVisitante,
                    fontSize = 13.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Tu porra: $miPronostico",
                fontSize = 11.sp,
                color = Color(0xFF94A3B8),
                modifier = Modifier.padding(start = 32.dp)
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = golesLocal,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black
                )
                Text(
                    text = golesVisitante,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Box(
                modifier = Modifier
                    .background(fondoPuntos, shape = RoundedCornerShape(10.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = textoPuntos,
                    color = colorTextoPuntos,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}