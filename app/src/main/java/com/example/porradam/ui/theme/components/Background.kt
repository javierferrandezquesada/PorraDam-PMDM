package com.example.porradam.ui.theme.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.porradam.R

@Composable
fun Background(modifier: Modifier = Modifier) {
    val scrim = Brush.verticalGradient(
        listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f))
    )

    Box(modifier = modifier) {
        Image(
            painter = painterResource(R.drawable.fondo_pantalla_hd),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(scrim)
        )
    }
}