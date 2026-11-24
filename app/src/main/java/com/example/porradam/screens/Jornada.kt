package com.example.porradam.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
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
import com.example.porradam.ui.theme.MintGreen
import com.example.porradam.ui.theme.MontserratFontFamily
import com.example.porradam.ui.theme.components.Partido

class JornadaViewModel : ViewModel() {
    val jornadas: List<JornadaPorra> = PorraDePrueba.jornadas

    var indiceJornada by mutableIntStateOf(0)
        private set

    // Mapa partidoId -> Pair(golesLocal, golesVisitante)
    val pronosticos = mutableStateMapOf<String, Pair<Int, Int>>()

    var guardado by mutableStateOf(false)
        private set

    val jornadaActual: JornadaPorra
        get() = jornadas[indiceJornada]

    fun seleccionarJornada(indice: Int) {
        indiceJornada = indice
        guardado = false
    }

    fun editarGoles(partidoId: String, local: Int, visitante: Int) {
        pronosticos[partidoId] = local to visitante
        guardado = false
    }

    fun borrarPronostico(partidoId: String) {
        pronosticos.remove(partidoId)
        guardado = false
    }

    fun borrarTodos() {
        jornadaActual.partidos.forEach { pronosticos.remove(it.id) }
        guardado = false
    }

    fun guardarPronosticos() {
        guardado = true
    }
}

@Composable
fun JornadaRuta(
    alias: String,
    modifier: Modifier = Modifier,
    vm: JornadaViewModel = viewModel()
) {
    Jornada(
        alias = alias,
        jornadas = vm.jornadas,
        indiceSeleccionado = vm.indiceJornada,
        jornada = vm.jornadaActual,
        pronosticos = vm.pronosticos,
        guardado = vm.guardado,
        onSeleccionarJornada = vm::seleccionarJornada,
        onEditarGoles = vm::editarGoles,
        onBorrarPartido = vm::borrarPronostico,
        onBorrarTodos = vm::borrarTodos,
        onGuardar = vm::guardarPronosticos,
        modifier = modifier
    )
}

@Composable
fun Jornada(
    alias: String,
    jornadas: List<JornadaPorra>,
    indiceSeleccionado: Int,
    jornada: JornadaPorra,
    pronosticos: Map<String, Pair<Int, Int>>,
    guardado: Boolean,
    onSeleccionarJornada: (Int) -> Unit,
    onEditarGoles: (String, Int, Int) -> Unit,
    onBorrarPartido: (String) -> Unit,
    onBorrarTodos: () -> Unit,
    onGuardar: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Column {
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

                Spacer(modifier = Modifier.height(10.dp))

                // Filtro por jornada usando FilterChip
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    jornadas.forEachIndexed { indice, j ->
                        FilterChip(
                            selected = indice == indiceSeleccionado,
                            onClick = { onSeleccionarJornada(indice) },
                            label = { Text(j.titulo) },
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

        items(jornada.partidos, key = { it.id }) { partido ->
            val marcador = pronosticos[partido.id] ?: (0 to 0)
            Partido(
                equipoLocal = partido.equipoLocal,
                escudoLocal = partido.escudoLocal,
                equipoVisitante = partido.equipoVisitante,
                escudoVisitante = partido.escudoVisitante,
                golesLocal = marcador.first,
                golesVisitante = marcador.second,
                onGolesLocalChange = { nuevoLocal ->
                    onEditarGoles(partido.id, nuevoLocal, marcador.second)
                },
                onGolesVisitanteChange = { nuevoVisitante ->
                    onEditarGoles(partido.id, marcador.first, nuevoVisitante)
                },
                onBorrarPronostico = { onBorrarPartido(partido.id) }
            )
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onBorrarTodos,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White.copy(alpha = 0.9f),
                        contentColor = Color(0xFFB91C1C)
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Text(
                        text = "Borrar todo",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }

                Button(
                    onClick = onGuardar,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (guardado) Color(0xFF10B981) else Color.Black
                    ),
                    modifier = Modifier
                        .weight(1.4f)
                        .height(48.dp)
                ) {
                    Text(
                        text = if (guardado) "Guardado ✓" else "Guardar pronósticos",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}