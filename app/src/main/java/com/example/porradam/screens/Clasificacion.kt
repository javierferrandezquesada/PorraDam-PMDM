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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.porradam.data.Participante
import com.example.porradam.data.PorraDePrueba
import com.example.porradam.data.leerParticipantes
import com.example.porradam.ui.theme.MontserratFontFamily

class ClasificacionViewModel : ViewModel() {
    val participantes = mutableStateListOf<Participante>()
    private var cargado = false

    fun cargar(lista: List<Participante>) {
        if (cargado) return
        participantes.addAll(lista)
        cargado = true
    }

    /* Si quisieras cargar los participantes desde el object en vez del JSON:
    init {
        participantes.addAll(PorraDePrueba.participantes)
    }
    */
}

@Composable
fun ClasificacionRuta(
    alias: String,
    modifier: Modifier = Modifier,
    vm: ClasificacionViewModel = viewModel()
) {
    val contexto = LocalContext.current
    LaunchedEffect(Unit) {
        vm.cargar(leerParticipantes(contexto))
    }

    Clasificacion(
        participantes = vm.participantes,
        alias = alias,
        modifier = modifier
    )
}

@Composable
fun Clasificacion(
    participantes: List<Participante>,
    alias: String,
    modifier: Modifier = Modifier
) {
    val coloresAvatar = listOf(
        Color(0xFFE0E7FF),
        Color(0xFFDBEAFE),
        Color(0xFFFEE2E2),
        Color(0xFFFEF3C7),
        Color(0xFFF3E8FF),
        Color(0xFFCFFAFE),
        Color(0xFFDCFCE7),
        Color(0xFFFFEDD5)
    )

    val listaCompleta = (participantes + Participante("Tú · $alias", 38))
        .sortedByDescending { it.puntos }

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

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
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

                listaCompleta.forEachIndexed { indice, participante ->
                    val esDestacado = participante.nombre.startsWith("Tú ·")
                    val inicial = if (esDestacado) {
                        alias.firstOrNull()?.uppercase() ?: "T"
                    } else {
                        participante.nombre.firstOrNull()?.uppercase() ?: "?"
                    }
                    val colorAvatar = if (esDestacado) {
                        Color(0xFFD1FAE5)
                    } else {
                        coloresAvatar[indice % coloresAvatar.size]
                    }

                    FilaParticipante(
                        posicion = indice + 1,
                        nombre = participante.nombre,
                        inicial = inicial,
                        colorAvatar = colorAvatar,
                        puntos = participante.puntos,
                        esDestacado = esDestacado,
                        esLider = indice == 0
                    )
                }
            }
        }
    }
}

@Composable
private fun FilaParticipante(
    posicion: Int,
    nombre: String,
    inicial: String,
    colorAvatar: Color,
    puntos: Int,
    esDestacado: Boolean,
    esLider: Boolean
) {
    val fondoFila = if (esDestacado) Color(0xFFDCFCE7) else Color.Transparent

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(fondoFila, shape = RoundedCornerShape(12.dp))
            .padding(vertical = 6.dp, horizontal = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.width(36.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            when (posicion) {
                1 -> InsigniaPosicion(numero = 1, fondo = Color(0xFFFEF3C7), textoColor = Color(0xFFD97706))
                2 -> InsigniaPosicion(numero = 2, fondo = Color(0xFFE2E8F0), textoColor = Color(0xFF475569))
                3 -> InsigniaPosicion(numero = 3, fondo = Color(0xFFFFEDD5), textoColor = Color(0xFFC2410C))
                else -> Text(
                    text = "$posicion",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(start = 6.dp)
                )
            }
        }

        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(colorAvatar, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = inicial,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E293B)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = nombre,
                fontSize = 14.sp,
                fontWeight = if (esDestacado) FontWeight.Bold else FontWeight.Medium,
                color = Color.Black
            )

            if (esLider) {
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = "👑", fontSize = 12.sp)
            }
        }

        Text(
            text = "$puntos",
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