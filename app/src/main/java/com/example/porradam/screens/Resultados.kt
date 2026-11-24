package com.example.porradam.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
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
import com.example.porradam.data.PartidoPorra
import com.example.porradam.data.PorraDePrueba
import com.example.porradam.ui.theme.MintGreen
import com.example.porradam.ui.theme.MontserratFontFamily

enum class FiltroResultado(val etiqueta: String) {
    TODOS("Todos"),
    ACERTADOS("Acertados"),
    FALLADOS("Fallados")
}

class ResultadosViewModel : ViewModel() {
    private val jornadas: List<JornadaPorra> = PorraDePrueba.jornadas

    var indiceJornada by mutableIntStateOf(0)
        private set

    var filtroActual by mutableStateOf(FiltroResultado.TODOS)
        private set

    val jornadaActual: JornadaPorra
        get() = jornadas[indiceJornada]

    val partidosFiltrados: List<PartidoPorra>
        get() = when (filtroActual) {
            FiltroResultado.TODOS -> jornadaActual.partidos
            FiltroResultado.ACERTADOS -> jornadaActual.partidos.filter { it.puntos > 0 }
            FiltroResultado.FALLADOS -> jornadaActual.partidos.filter { it.golesLocal != null && it.puntos == 0 }
        }

    val totalPuntos: Int
        get() = jornadaActual.partidos.sumOf { it.puntos }

    fun cambiarJornada() {
        indiceJornada = (indiceJornada + 1) % jornadas.size
    }

    fun cambiarFiltro(nuevo: FiltroResultado) {
        filtroActual = nuevo
    }
}

@Composable
fun ResultadosRuta(
    modifier: Modifier = Modifier,
    vm: ResultadosViewModel = viewModel()
) {
    Resultados(
        jornada = vm.jornadaActual,
        partidos = vm.partidosFiltrados,
        filtroActual = vm.filtroActual,
        totalPuntos = vm.totalPuntos,
        onCambiarJornada = vm::cambiarJornada,
        onCambiarFiltro = vm::cambiarFiltro,
        modifier = modifier
    )
}

@Composable
fun Resultados(
    jornada: JornadaPorra,
    partidos: List<PartidoPorra>,
    filtroActual: FiltroResultado,
    totalPuntos: Int,
    onCambiarJornada: () -> Unit,
    onCambiarFiltro: (FiltroResultado) -> Unit,
    modifier: Modifier = Modifier
) {
    val verdeFondo = Color(0xFFD1FAE5)
    val verdeTexto = Color(0xFF047857)
    val rojoFondo = Color(0xFFFEE2E2)
    val rojoTexto = Color(0xFFB91C1C)
    val grisFondo = Color(0xFFF1F5F9)
    val grisTexto = Color(0xFF64748B)

    val hayJugados = jornada.partidos.any { it.golesLocal != null }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Column {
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
                        color = Color.White.copy(alpha = 0.25f),
                        modifier = Modifier.clickable { onCambiarJornada() }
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

                Spacer(modifier = Modifier.height(10.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FiltroResultado.entries.forEach { filtro ->
                        FilterChip(
                            selected = filtroActual == filtro,
                            onClick = { onCambiarFiltro(filtro) },
                            label = { Text(filtro.etiqueta) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MintGreen,
                                selectedLabelColor = Color.Black,
                                containerColor = Color.White.copy(alpha = 0.2f),
                                labelColor = Color.White
                            )
                        )
                    }
                }
            }
        }

        items(partidos, key = { it.id }) { partido ->
            val jugado = partido.golesLocal != null && partido.golesVisitante != null
            val fondo = when {
                !jugado -> grisFondo
                partido.puntos > 0 -> verdeFondo
                else -> rojoFondo
            }
            val colorTexto = when {
                !jugado -> grisTexto
                partido.puntos > 0 -> verdeTexto
                else -> rojoTexto
            }
            val textoPts = when {
                !jugado -> "-"
                partido.puntos > 0 -> "+${partido.puntos}"
                else -> "0"
            }

            Surface(
                shape = RoundedCornerShape(18.dp),
                color = Color.White,
                shadowElevation = 3.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(modifier = Modifier.padding(14.dp)) {
                    FilaPartidoResultado(
                        equipoLocal = partido.equipoLocal,
                        escudoLocal = partido.escudoLocal,
                        golesLocal = partido.golesLocal?.toString() ?: "-",
                        equipoVisitante = partido.equipoVisitante,
                        escudoVisitante = partido.escudoVisitante,
                        golesVisitante = partido.golesVisitante?.toString() ?: "-",
                        miPronostico = partido.miPronostico,
                        textoPuntos = textoPts,
                        fondoPuntos = fondo,
                        colorTextoPuntos = colorTexto
                    )
                }
            }
        }

        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                shadowElevation = 3.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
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
                        text = if (hayJugados) "+$totalPuntos pts" else "Pendiente",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = if (hayJugados) Color(0xFF10B981) else grisTexto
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