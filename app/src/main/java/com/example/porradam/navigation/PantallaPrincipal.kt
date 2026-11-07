package com.example.porradam.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.porradam.screens.Clasificacion
import com.example.porradam.screens.Jornada
import com.example.porradam.screens.Resultados

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal(alias: String, modifier: Modifier = Modifier){
    var pestana by rememberSaveable { mutableStateOf(Pestanas.JORNADA) }

    BackHandler(enabled = pestana != Pestanas.JORNADA){
        pestana = Pestanas.JORNADA
    }

    Scaffold(
        modifier = modifier,
        topBar = { TopAppBar(title = {Text(pestana.titulo) }) },
        bottomBar = {
            NavigationBar {
                Pestanas.entries.forEach { p ->
                    NavigationBarItem(
                        selected = pestana == p,
                        onClick = { pestana = p },
                        icon = { Icon(p.icono, contentDescription = null)},
                        label = { Text(p.titulo)}
                    )
                }
            }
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