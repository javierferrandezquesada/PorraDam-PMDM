package com.example.porradam.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.porradam.screens.ClasificacionRuta
import com.example.porradam.screens.JornadaRuta
import com.example.porradam.screens.Perfil
import com.example.porradam.screens.ResultadosRuta
import com.example.porradam.ui.theme.components.Background
import com.example.porradam.ui.theme.components.PorraNavigationBar
import com.example.porradam.ui.theme.components.PorraTopAppBar

@Composable
fun PantallaPrincipal(
    alias: String,
    grupo: String,
    pestana: Pestanas,
    onPestanaSelected: (Pestanas) -> Unit,
    onEditarAlias: (String) -> Unit,
    onGuardarPerfil: (alias: String, grupo: String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        Background(modifier = Modifier.fillMaxSize())

        Scaffold(
            containerColor = Color.Transparent,
            topBar = { PorraTopAppBar(puntos = 38) },
            bottomBar = {
                PorraNavigationBar(
                    pestanaActual = pestana,
                    onPestanaSelected = onPestanaSelected
                )
            }
        ) { innerPadding ->
            val m = Modifier.padding(innerPadding)
            when (pestana) {
                Pestanas.JORNADA -> JornadaRuta(alias = alias, modifier = m)
                Pestanas.RESULTADOS -> ResultadosRuta(modifier = m)
                Pestanas.CLASIFICACION -> ClasificacionRuta(alias = alias, onEditarAlias = onEditarAlias, modifier = m)
                Pestanas.PERFIL -> Perfil(alias = alias, grupo = grupo, onGuardar = onGuardarPerfil, modifier = m)
            }
        }
    }
}