package com.example.porradam.data

import com.example.porradam.R

data class PartidoPorra(
    val id: String,
    val equipoLocal: String,
    val escudoLocal: Int,
    val equipoVisitante: String,
    val escudoVisitante: Int,
    val golesLocal: Int,
    val golesVisitante: Int,
    val miPronostico: String,
    val puntos: Int
)

data class JornadaPorra(
    val numero: Int,
    val titulo: String,
    val fechaCierre: String,
    val partidos: List<PartidoPorra>
)

data class Participante(
    val nombre: String,
    val puntos: Int
)

object PorraDePrueba {

    val jornada = JornadaPorra(
        numero = 1,
        titulo = "Jornada 1",
        fechaCierre = "Sáb 12 oct · 16:00",
        partidos = listOf(
            PartidoPorra("j1-p1", "Atlético Madrid", R.drawable.escudo_atletico, "Real Madrid", R.drawable.escudo_madrid, 2, 1, "2 - 1", 8),
            PartidoPorra("j1-p2", "FC Barcelona", R.drawable.escudo_barcelona, "Villarreal CF", R.drawable.escudo_villarreal, 3, 0, "2 - 0", 4),
            PartidoPorra("j1-p3", "Sevilla FC", R.drawable.escudo_sevilla, "Real Sociedad", R.drawable.escudo_realsociedad, 1, 1, "1 - 0", 2),
            PartidoPorra("j1-p4", "Betis", R.drawable.escudo_betis, "Valencia CF", R.drawable.escudo_valencia, 2, 1, "1 - 1", 0),
            PartidoPorra("j1-p5", "Athletic Club", R.drawable.escudo_athletic, "Celta de Vigo", R.drawable.escudo_celta, 1, 0, "1 - 0", 8)
        )
    )
}
