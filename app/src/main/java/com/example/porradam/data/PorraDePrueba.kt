package com.example.porradam.data

import com.example.porradam.R

data class PartidoPorra(
    val id: String,
    val equipoLocal: String,
    val escudoLocal: Int,
    val equipoVisitante: String,
    val escudoVisitante: Int,
    val golesLocal: Int? = null,
    val golesVisitante: Int? = null,
    val miPronostico: String = "0 - 0",
    val puntos: Int = 0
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

    val jornadas: List<JornadaPorra> = listOf(
        JornadaPorra(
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
        ),
        JornadaPorra(
            numero = 2,
            titulo = "Jornada 2",
            fechaCierre = "Sáb 19 oct · 18:30",
            partidos = listOf(
                PartidoPorra("j2-p1", "Real Madrid", R.drawable.escudo_madrid, "FC Barcelona", R.drawable.escudo_barcelona, 1, 2, "1 - 2", 8),
                PartidoPorra("j2-p2", "Villarreal CF", R.drawable.escudo_villarreal, "Atlético Madrid", R.drawable.escudo_atletico, 1, 1, "0 - 1", 0),
                PartidoPorra("j2-p3", "Real Sociedad", R.drawable.escudo_realsociedad, "Athletic Club", R.drawable.escudo_athletic, 2, 0, "1 - 0", 4),
                PartidoPorra("j2-p4", "Valencia CF", R.drawable.escudo_valencia, "Sevilla FC", R.drawable.escudo_sevilla, 0, 0, "1 - 1", 4),
                PartidoPorra("j2-p5", "Celta de Vigo", R.drawable.escudo_celta, "Betis", R.drawable.escudo_betis, 1, 2, "0 - 2", 0)
            )
        ),
        JornadaPorra(
            numero = 3,
            titulo = "Jornada 3",
            fechaCierre = "Sáb 26 oct · 16:00",
            partidos = listOf(
                PartidoPorra("j3-p1", "FC Barcelona", R.drawable.escudo_barcelona, "Atlético Madrid", R.drawable.escudo_atletico),
                PartidoPorra("j3-p2", "Real Madrid", R.drawable.escudo_madrid, "Sevilla FC", R.drawable.escudo_sevilla),
                PartidoPorra("j3-p3", "Athletic Club", R.drawable.escudo_athletic, "Betis", R.drawable.escudo_betis),
                PartidoPorra("j3-p4", "Real Sociedad", R.drawable.escudo_realsociedad, "Valencia CF", R.drawable.escudo_valencia),
                PartidoPorra("j3-p5", "Villarreal CF", R.drawable.escudo_villarreal, "Celta de Vigo", R.drawable.escudo_celta)
            )
        )
    )

    val participantes: List<Participante> = listOf(
        Participante("LUCÍA R.", 45),
        Participante("PabloDev", 41),
        Participante("Nerea_K", 40),
        Participante("Hugo M.", 35),
        Participante("Aitana", 33),
        Participante("xavier.dev", 30),
        Participante("Iván G.", 27),
        Participante("Sara P.", 26),
        Participante("Dani_804", 19)
    )
}