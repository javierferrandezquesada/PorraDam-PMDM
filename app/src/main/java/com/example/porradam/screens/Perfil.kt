package com.example.porradam.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.porradam.ui.theme.MintGreen
import com.example.porradam.ui.theme.MontserratFontFamily

@Composable
fun Perfil(
    alias: String,
    grupo: String,
    onGuardar: (alias: String, grupo: String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Copia editable de los datos. Se reinicia cuando cambian los datos guardados (las claves)
    var nombre by rememberSaveable(alias) { mutableStateOf(alias) }
    var codigoGrupo by rememberSaveable(grupo) { mutableStateOf(grupo) }

    val nombreValido = nombre.isNotBlank()
    val hayCambios = nombre.trim() != alias || codigoGrupo.trim() != grupo

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Perfil",
            color = Color.White,
            fontFamily = MontserratFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 26.sp
        )
        Text(
            text = "Edita tu alias y tu grupo de la porra",
            color = Color.White.copy(alpha = 0.9f),
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                // Cabecera con los datos guardados
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .background(MintGreen, shape = CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = alias.first().uppercase(),
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = MontserratFontFamily,
                            color = Color(0xFF047857)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = alias,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = MontserratFontFamily,
                        color = Color.Black
                    )
                    Text(
                        text = grupo.ifBlank { "Sin grupo" },
                        fontSize = 13.sp,
                        color = Color(0xFF64748B)
                    )
                }

                HorizontalDivider(
                    color = Color(0xFFE2E8F0),
                    modifier = Modifier.padding(vertical = 18.dp)
                )

                CampoPerfil(
                    etiqueta = "TU ALIAS",
                    valor = nombre,
                    onValorChange = { nombre = it },
                    placeholder = "Escribe tu nombre o alias",
                    icono = Icons.Default.Person,
                    mensajeError = if (nombreValido) null else "El alias no puede estar vacío"
                )

                Spacer(modifier = Modifier.height(14.dp))

                CampoPerfil(
                    etiqueta = "CÓDIGO DEL GRUPO",
                    valor = codigoGrupo,
                    onValorChange = { codigoGrupo = it },
                    placeholder = "p. ej. 1A - DAM - 2026",
                    icono = Icons.Default.Group
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = { onGuardar(nombre, codigoGrupo) },
                    enabled = nombreValido && hayCambios,
                    shape = RoundedCornerShape(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = if (hayCambios) "Guardar cambios" else "Datos guardados ✓",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

// Campo de texto con etiqueta; muestra un mensaje en rojo si mensajeError no es null
@Composable
private fun CampoPerfil(
    etiqueta: String,
    valor: String,
    onValorChange: (String) -> Unit,
    placeholder: String,
    icono: ImageVector,
    mensajeError: String? = null
) {
    Text(
        text = etiqueta,
        color = Color.Gray,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = MontserratFontFamily
    )
    Spacer(modifier = Modifier.height(6.dp))
    OutlinedTextField(
        value = valor,
        onValueChange = onValorChange,
        singleLine = true,
        isError = mensajeError != null,
        supportingText = mensajeError?.let { { Text(it) } },
        placeholder = { Text(placeholder, color = Color.Gray, fontSize = 13.sp) },
        leadingIcon = { Icon(imageVector = icono, contentDescription = null, tint = Color.Gray) },
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = Color(0xFFE0E0E0),
            focusedBorderColor = Color.Black
        ),
        modifier = Modifier.fillMaxWidth()
    )
}
