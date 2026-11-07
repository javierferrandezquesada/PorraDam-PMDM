package com.example.porradam.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.porradam.screens.Clasificacion
import com.example.porradam.screens.Jornada
import com.example.porradam.screens.Resultados
import com.example.porradam.ui.theme.components.Background
import com.example.porradam.ui.theme.components.PorraNavigationBar
import com.example.porradam.ui.theme.components.PorraTopAppBar

@Composable
fun PantallaPrincipal(alias: String, modifier: Modifier = Modifier) {
    var pestana by rememberSaveable { mutableStateOf(Pestanas.JORNADA) }

    BackHandler(enabled = pestana != Pestanas.JORNADA) {
        pestana = Pestanas.JORNADA
    }

    Box(modifier = modifier.fillMaxSize()) {
        // Fondo de pantalla del estadio
        Background(modifier = Modifier.fillMaxSize())

        Scaffold(
            containerColor = Color.Transparent, // Permite ver el fondo detrás del Scaffold
            topBar = { PorraTopAppBar(puntos = 38) },
            bottomBar = {
                PorraNavigationBar(
                    pestanaActual = pestana,
                    onPestanaSelected = { pestana = it }
                )
            }
        ) { innerPadding ->
            val m = Modifier.padding(innerPadding)
            when (pestana) {
                Pestanas.JORNADA -> Jornada(m)
                Pestanas.RESULTADOS -> Resultados(m)
                Pestanas.CLASIFICACION -> Clasificacion(m)
            }
        }
    }
}