package com.example.porradam.screens

import androidx.annotation.DrawableRes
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
import com.example.porradam.R
import com.example.porradam.ui.theme.MontserratFontFamily
import com.example.porradam.ui.theme.components.Background

// Estructura de datos sencilla para cada partido de la lista
data class DatosPartidoResultado(
    val equipoLocal: String,
    @DrawableRes val escudoLocal: Int,
    val golesLocal: Int,
    val equipoVisitante: String,
    @DrawableRes val escudoVisitante: Int,
    val golesVisitante: Int,
    val miPronostico: String,
    val puntosObtenidos: Int
)

@Composable
fun Resultados(modifier: Modifier = Modifier) {
    // Lista estática con los datos exactos del diseño
    val listaPartidos = listOf(
        DatosPartidoResultado("Atlético Madrid", R.drawable.escudo_atletico, 2, "Real Madrid", R.drawable.escudo_madrid, 1, "2 - 1", 8),
        DatosPartidoResultado("FC Barcelona", R.drawable.escudo_barcelona, 3, "Villarreal CF", R.drawable.escudo_villarreal, 0, "2 - 0", 4),
        DatosPartidoResultado("Sevilla FC", R.drawable.escudo_sevilla, 1, "Real Sociedad", R.drawable.escudo_realsociedad, 1, "1 - 0", 2),
        DatosPartidoResultado("Betis", R.drawable.escudo_betis, 2, "Valencia CF", R.drawable.escudo_valencia, 1, "1 - 1", 0),
        DatosPartidoResultado("Athletic Club", R.drawable.escudo_athletic, 1, "Celta de Vigo", R.drawable.escudo_celta, 0, "1 - 0", 8)
    )

    Box(modifier = modifier.fillMaxSize()) {
        Background(modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Título y selector de jornada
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
                        text = "Jornada 1 ▾",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tarjeta blanca con la lista de resultados
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    listaPartidos.forEachIndexed { indice, partido ->
                        FilaPartidoResultado(partido = partido)
                        if (indice < listaPartidos.size - 1) {
                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 10.dp),
                                color = Color(0xFFF1F5F9)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Fila inferior: Total acumulado de la jornada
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
                            text = "+22 pts",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color(0xFF10B981)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FilaPartidoResultado(partido: DatosPartidoResultado) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Nombres de equipos, escudos y pronóstico
        Column(modifier = Modifier.weight(1f)) {
            // Equipo Local
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = partido.escudoLocal),
                    contentDescription = partido.equipoLocal,
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = partido.equipoLocal,
                    fontSize = 13.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Equipo Visitante
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = partido.escudoVisitante),
                    contentDescription = partido.equipoVisitante,
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = partido.equipoVisitante,
                    fontSize = 13.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Tu porra: ${partido.miPronostico}",
                fontSize = 11.sp,
                color = Color(0xFF94A3B8),
                modifier = Modifier.padding(start = 32.dp)
            )
        }

        // Marcadores y recuadro de puntos
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "${partido.golesLocal}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black
                )
                Text(
                    text = "${partido.golesVisitante}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Estilos del recuadro de puntos (verde si suma puntos, rojo si es 0)
            val sumaPuntos = partido.puntosObtenidos > 0
            val fondoRecuadro = if (sumaPuntos) Color(0xFFD1FAE5) else Color(0xFFFEE2E2)
            val colorTexto = if (sumaPuntos) Color(0xFF047857) else Color(0xFFB91C1C)
            val textoPuntos = if (sumaPuntos) "+${partido.puntosObtenidos}" else "${partido.puntosObtenidos}"

            Box(
                modifier = Modifier
                    .background(fondoRecuadro, shape = RoundedCornerShape(10.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = textoPuntos,
                    color = colorTexto,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}