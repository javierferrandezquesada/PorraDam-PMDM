package com.example.porradam.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.porradam.screens.PantallaBienvenida

class SesionViewModel : ViewModel() {
    var alias by mutableStateOf<String?>(null)
        private set

    var grupo by mutableStateOf("")
        private set

    var pestanaActual by mutableStateOf(Pestanas.JORNADA)
        private set

    fun entrar(nombre: String, codigoGrupo: String) {
        alias = nombre.ifBlank { "Sin Usuario" }
        grupo = codigoGrupo.trim()
    }

    // Se usa desde Clasificación (diálogo) y desde Perfil: un único alias para toda la app
    fun editarAlias(nuevoAlias: String) {
        if (nuevoAlias.isNotBlank()) {
            alias = nuevoAlias.trim()
        }
    }

    fun actualizarPerfil(nuevoAlias: String, nuevoGrupo: String) {
        editarAlias(nuevoAlias)
        grupo = nuevoGrupo.trim()
    }

    fun cambiarPestana(nueva: Pestanas) {
        pestanaActual = nueva
    }
}

@Composable
fun PorraApp(
    modifier: Modifier = Modifier,
    vm: SesionViewModel = viewModel()
) {
    val actual = vm.alias
    if (actual == null) {
        PantallaBienvenida(
            onEntrar = vm::entrar,
            modifier = modifier
        )
    } else {
        PantallaPrincipal(
            alias = actual,
            grupo = vm.grupo,
            pestana = vm.pestanaActual,
            onPestanaSelected = vm::cambiarPestana,
            onEditarAlias = vm::editarAlias,
            onGuardarPerfil = vm::actualizarPerfil,
            modifier = modifier
        )
    }
}