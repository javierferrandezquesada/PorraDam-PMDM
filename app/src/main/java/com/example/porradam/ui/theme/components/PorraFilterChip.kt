package com.example.porradam.ui.theme.components

import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.porradam.ui.theme.MintGreen

// Chip de filtro con los colores de la app; se usa en Jornada, Resultados y Clasificación.
@Composable
fun PorraFilterChip(
    texto: String,
    seleccionado: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = seleccionado,
        onClick = onClick,
        label = { Text(texto) },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MintGreen,
            selectedLabelColor = Color.Black,
            containerColor = Color.White.copy(alpha = 0.2f),
            labelColor = Color.White
        )
    )
}
