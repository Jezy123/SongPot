package com.example.canciones.Pantallas.Componentes

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
fun BotonBar(testState: MutableState<Boolean>) {

    // Usamos BottomAppBar con la acción
    BottomAppBar(
        actions = {
            // Usamos un IconButton dentro del BottomAppBar
            IconButton(
                onClick = { /* Acción del botón */ },
                modifier = Modifier
                    .height(60.dp)
                    .fillMaxWidth() // Define la altura del IconButton
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally, // Centra horizontalmente
                    verticalArrangement = Arrangement.Center
                ) {
                    FilterChip(
                        selected = testState.value, // El estado del chip se controla aquí
                        onClick = { testState.value = !testState.value }, // Alterna la selección
                        label = { Text("Comprobar URL") }, // Texto dentro del chip
                        leadingIcon = {
                            // Icono a la izquierda del texto
                            Icon(
                                imageVector = Icons.Default.Home,
                                contentDescription = "Botón Home",
                                modifier = Modifier.size(34.dp) // Ajusta el tamaño del icono
                            )
                        },
                        modifier = Modifier
                            .padding(end = 58.dp, start = 58.dp) // Añade padding alrededor del chip
                            .fillMaxWidth(0.8f) // Ajusta el ancho del chip (80% del ancho disponible)
                            .align(Alignment.CenterHorizontally) // Asegura que el chip se centre
                    )
                }
            }
        }
    )
}
