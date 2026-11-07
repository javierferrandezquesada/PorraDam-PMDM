package com.example.porradam.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

enum class Pestanas(val titulo: String, val icono: ImageVector) {
    JORNADA("Jornada", Icons.Default.DateRange),
    RESULTADOS("Resultados", Icons.Default.CheckCircle),
    CLASIFICACION("Clasificación", Icons.Default.BarChart),
    PERFIL("Perfil", Icons.Default.Person)

}