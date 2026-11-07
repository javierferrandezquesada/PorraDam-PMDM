package com.example.porradam.screens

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
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.porradam.ui.theme.MontserratFontFamily
import com.example.porradam.ui.theme.components.Background

private data class FilaClasificacionData(
    val posicion: Int,
    val nombre: String,
    val inicial: String,
    val colorAvatar: Color,
    val puntos: Int,
    val esDestacado: Boolean = false,
    val esLider: Boolean = false
)

@Composable
fun Clasificacion(modifier: Modifier = Modifier) {
    // Datos estáticos exactos del diseño
    val listaParticipantes = listOf(
        FilaClasificacionData(1, "LUCÍA R.", "L", Color(0xFFE0E7FF), 45, esLider = true),
        FilaClasificacionData(2, "PabloDev", "P", Color(0xFFDBEAFE), 41),
        FilaClasificacionData(3, "Nerea_K", "N", Color(0xFFFEE2E2), 40),
        FilaClasificacionData(4, "Tú · mcoma", "T", Color(0xFFD1FAE5), 38, esDestacado = true),
        FilaClasificacionData(5, "Hugo M.", "H", Color(0xFFFEF3C7), 35),
        FilaClasificacionData(6, "Aitana", "A", Color(0xFFF3E8FF), 33),
        FilaClasificacionData(7, "xavier.dev", "X", Color(0xFFCFFAFE), 30),
        FilaClasificacionData(8, "Iván G.", "I", Color(0xFFDCFCE7), 27),
        FilaClasificacionData(9, "Sara P.", "S", Color(0xFFE0E7FF), 26),
        FilaClasificacionData(10, "Dani_804", "D", Color(0xFFFFEDD5), 19)
    )

    Box(modifier = modifier.fillMaxSize()) {
        Background(modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Cabecera: Título y filtro desplegable
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Clasificación",
                    color = Color.White,
                    fontFamily = MontserratFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 26.sp
                )

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color.White.copy(alpha = 0.25f)
                ) {
                    Text(
                        text = "General ▾",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tarjeta principal blanca
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    // Encabezados de la tabla
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "#",
                            fontSize = 12.sp,
                            color = Color(0xFF94A3B8),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.width(36.dp)
                        )
                        Text(
                            text = "Participante",
                            fontSize = 12.sp,
                            color = Color(0xFF94A3B8),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "Puntos",
                            fontSize = 12.sp,
                            color = Color(0xFF94A3B8),
                            fontWeight = FontWeight.Bold
                        )
                    }

                    HorizontalDivider(color = Color(0xFFF1F5F9))

                    Spacer(modifier = Modifier.height(6.dp))

                    // Filas estáticas de la tabla
                    listaParticipantes.forEach { participante ->
                        FilaParticipanteEstatica(participante)
                    }
                }
            }
        }
    }
}

@Composable
private fun FilaParticipanteEstatica(participante: FilaClasificacionData) {
    val fondoFila = if (participante.esDestacado) Color(0xFFDCFCE7) else Color.Transparent

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(fondoFila, shape = RoundedCornerShape(12.dp))
            .padding(vertical = 6.dp, horizontal = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Posición (#)
        Box(
            modifier = Modifier.width(36.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            when (participante.posicion) {
                1 -> InsigniaPosicion(numero = 1, fondo = Color(0xFFFEF3C7), textoColor = Color(0xFFD97706))
                2 -> InsigniaPosicion(numero = 2, fondo = Color(0xFFE2E8F0), textoColor = Color(0xFF475569))
                3 -> InsigniaPosicion(numero = 3, fondo = Color(0xFFFFEDD5), textoColor = Color(0xFFC2410C))
                else -> Text(
                    text = "${participante.posicion}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(start = 6.dp)
                )
            }
        }

        // Avatar + Nombre + Corona del líder
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(participante.colorAvatar, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = participante.inicial,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = participante.nombre,
                fontSize = 14.sp,
                fontWeight = if (participante.esDestacado) FontWeight.Bold else FontWeight.Medium,
                color = Color.Black
            )

            if (participante.esLider) {
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "👑", fontSize = 12.sp)
            }
        }

        // Puntos
        Text(
            text = "${participante.puntos}",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
    }
}

@Composable
private fun InsigniaPosicion(numero: Int, fondo: Color, textoColor: Color) {
    Box(
        modifier = Modifier
            .size(24.dp)
            .background(fondo, shape = CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "$numero",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = textoColor
        )
    }
}