package com.example.porradam.data

import android.content.Context
import org.json.JSONArray

fun leerParticipantes(contexto: Context): List<Participante> {
    val texto = contexto.assets.open("participantes.json")
        .bufferedReader()
        .use { it.readText() }
    val array = JSONArray(texto)

    return List(array.length()) { i ->
        val objeto = array.getJSONObject(i)
        Participante(
            nombre = objeto.getString("nombre"),
            puntos = objeto.getInt("puntos")
        )
    }
}