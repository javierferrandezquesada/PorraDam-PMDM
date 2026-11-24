package com.example.porradam.ui.theme.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.porradam.ui.theme.MontserratFontFamily

@Composable
fun Partido(
    modifier: Modifier = Modifier,
    equipoLocal: String,
    @DrawableRes escudoLocal: Int? = null,
    equipoVisitante: String,
    @DrawableRes escudoVisitante: Int? = null,
    golesLocal: Int = 0,
    golesVisitante: Int = 0,
    onGolesLocalChange: (Int) -> Unit = {},
    onGolesVisitanteChange: (Int) -> Unit = {},
    onBorrarPronostico: (() -> Unit)? = null
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = Color.White,
        shadowElevation = 3.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
            // Fila Equipo Local
            FilaEquipo(
                nombreEquipo = equipoLocal,
                escudoRecurso = escudoLocal,
                goles = golesLocal,
                alIncrementar = { onGolesLocalChange(golesLocal + 1) },
                alDecrementar = { if (golesLocal > 0) onGolesLocalChange(golesLocal - 1) }
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Fila Equipo Visitante
            FilaEquipo(
                nombreEquipo = equipoVisitante,
                escudoRecurso = escudoVisitante,
                goles = golesVisitante,
                alIncrementar = { onGolesVisitanteChange(golesVisitante + 1) },
                alDecrementar = { if (golesVisitante > 0) onGolesVisitanteChange(golesVisitante - 1) }
            )

            if (onBorrarPronostico != null && (golesLocal > 0 || golesVisitante > 0)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBorrarPronostico,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.DeleteOutline,
                            contentDescription = "Borrar pronóstico",
                            tint = Color(0xFFB91C1C),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FilaEquipo(
    nombreEquipo: String,
    @DrawableRes escudoRecurso: Int?,
    goles: Int,
    alIncrementar: () -> Unit,
    alDecrementar: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            if (escudoRecurso != null) {
                Image(
                    painter = painterResource(id = escudoRecurso),
                    contentDescription = nombreEquipo,
                    modifier = Modifier.size(28.dp)
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .background(Color(0xFFE2E8F0), shape = RoundedCornerShape(6.dp))
                )
            }

            Text(
                text = nombreEquipo,
                color = Color.Black,
                fontFamily = MontserratFontFamily,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 10.dp)
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                modifier = Modifier
                    .width(60.dp)
                    .height(38.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Text(
                        text = "$goles",
                        color = Color.Black,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = null,
                        tint = Color(0xFF475569),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(6.dp))

            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Surface(
                    onClick = alIncrementar,
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFFF8FAFC),
                    border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                    modifier = Modifier.size(26.dp, 17.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowUp,
                            contentDescription = "Incrementar",
                            tint = Color(0xFF334155),
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }

                Surface(
                    onClick = alDecrementar,
                    shape = RoundedCornerShape(6.dp),
                    color = Color(0xFFF8FAFC),
                    border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
                    modifier = Modifier.size(26.dp, 17.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = "Decrementar",
                            tint = Color(0xFF334155),
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }
        }
    }
}