package com.example.porradam.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.porradam.data.leerParticipantes
import com.example.porradam.ui.theme.MintGreen
import com.example.porradam.ui.theme.MontserratFontFamily

enum class FiltroClasificacion(val etiqueta: String) {
    TODOS("Todos"),
    TOP3("Top 3")
}

class ClasificacionViewModel : ViewModel() {
    val participantes = mutableStateListOf<Participante>()
    private var cargado = false

    var busqueda by mutableStateOf("")
        private set

    var filtro by mutableStateOf(FiltroClasificacion.TODOS)
        private set

    var aliasEditado by mutableStateOf<String?>(null)
        private set

    fun cargar(lista: List<Participante>) {
        if (cargado) return
        participantes.addAll(lista)
        cargado = true
    }

    fun cambiarBusqueda(texto: String) {
        busqueda = texto
    }

    fun cambiarFiltro(nuevo: FiltroClasificacion) {
        filtro = nuevo
    }

    fun editarAlias(nuevoAlias: String) {
        if (nuevoAlias.isNotBlank()) {
            aliasEditado = nuevoAlias.trim()
        }
    }

    fun borrar(participante: Participante) {
        participantes.remove(participante)
    }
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
        alias = vm.aliasEditado ?: alias,
        busqueda = vm.busqueda,
        filtro = vm.filtro,
        onBusquedaChange = vm::cambiarBusqueda,
        onFiltroChange = vm::cambiarFiltro,
        onEditarAlias = vm::editarAlias,
        onBorrar = vm::borrar,
        modifier = modifier
    )
}

@Composable
fun Clasificacion(
    participantes: List<Participante>,
    alias: String,
    busqueda: String,
    filtro: FiltroClasificacion,
    onBusquedaChange: (String) -> Unit,
    onFiltroChange: (FiltroClasificacion) -> Unit,
    onEditarAlias: (String) -> Unit,
    onBorrar: (Participante) -> Unit,
    modifier: Modifier = Modifier
) {
    var mostrarDialogoEditar by remember { mutableStateOf(false) }
    var textoNuevoAlias by remember(alias) { mutableStateOf(alias) }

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

    val usuarioActual = Participante("Tú · $alias", 38)
    val ordenada = (participantes + usuarioActual).sortedByDescending { it.puntos }

    val filtrada = ordenada.filterIndexed { indice, p ->
        val cumpleTop = filtro == FiltroClasificacion.TODOS || indice < 3
        val cumpleTexto = busqueda.isBlank() || p.nombre.contains(busqueda, ignoreCase = true)
        cumpleTop && cumpleTexto
    }

    if (mostrarDialogoEditar) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoEditar = false },
            title = { Text("Editar tu alias") },
            text = {
                OutlinedTextField(
                    value = textoNuevoAlias,
                    onValueChange = { textoNuevoAlias = it },
                    singleLine = true,
                    label = { Text("Nuevo alias") }
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onEditarAlias(textoNuevoAlias)
                        mostrarDialogoEditar = false
                    }
                ) {
                    Text("Guardar")
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoEditar = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Column {
                Text(
                    text = "Clasificación",
                    color = Color.White,
                    fontFamily = MontserratFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 26.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = busqueda,
                    onValueChange = onBusquedaChange,
                    singleLine = true,
                    placeholder = { Text("Buscar participante...", fontSize = 13.sp) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        if (busqueda.isNotEmpty()) {
                            IconButton(onClick = { onBusquedaChange("") }) {
                                Icon(Icons.Default.Close, contentDescription = "Limpiar búsqueda")
                            }
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = MintGreen,
                        unfocusedBorderColor = Color.Transparent
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FiltroClasificacion.entries.forEach { f ->
                        FilterChip(
                            selected = filtro == f,
                            onClick = { onFiltroChange(f) },
                            label = { Text(f.etiqueta) },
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

        items(filtrada, key = { it.nombre }) { participante ->
            val posicionReal = ordenada.indexOf(participante) + 1
            val esDestacado = participante.nombre.startsWith("Tú ·")
            val inicial = if (esDestacado) {
                alias.firstOrNull()?.uppercase() ?: "T"
            } else {
                participante.nombre.firstOrNull()?.uppercase() ?: "?"
            }
            val colorAvatar = if (esDestacado) {
                Color(0xFFD1FAE5)
            } else {
                coloresAvatar[(posicionReal - 1) % coloresAvatar.size]
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = if (esDestacado) Color(0xFFDCFCE7) else Color.White,
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                FilaParticipante(
                    posicion = posicionReal,
                    nombre = participante.nombre,
                    inicial = inicial,
                    colorAvatar = colorAvatar,
                    puntos = participante.puntos,
                    esDestacado = esDestacado,
                    esLider = posicionReal == 1,
                    onEditar = if (esDestacado) {
                        { mostrarDialogoEditar = true }
                    } else null,
                    onBorrar = if (!esDestacado) {
                        { onBorrar(participante) }
                    } else null
                )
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
    esLider: Boolean,
    onEditar: (() -> Unit)? = null,
    onBorrar: (() -> Unit)? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.width(34.dp),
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
            text = "$puntos pts",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        if (onEditar != null) {
            IconButton(onClick = onEditar, modifier = Modifier.size(32.dp)) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Editar alias",
                    tint = Color(0xFF047857),
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        if (onBorrar != null) {
            IconButton(onClick = onBorrar, modifier = Modifier.size(32.dp)) {
                Icon(
                    imageVector = Icons.Default.DeleteOutline,
                    contentDescription = "Borrar participante",
                    tint = Color(0xFF94A3B8),
                    modifier = Modifier.size(18.dp)
                )
            }
        }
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