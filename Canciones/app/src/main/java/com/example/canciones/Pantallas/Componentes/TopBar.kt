package com.example.canciones.Pantallas.Componentes

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AccountBox
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(title: String, onMenuClick: () -> Unit) {
    val fill = remember { mutableStateOf(false) }
    val expanded2 = remember { mutableStateOf(false) }

    TopAppBar(
        title = {
            // El título se centra en el espacio disponible
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = title,
                    fontSize = 30.sp,
                    textAlign = TextAlign.Center // Asegura que el texto esté centrado
                )
            }
        },
        modifier = Modifier
            .fillMaxWidth() // Hace que la TopAppBar ocupe todo el ancho
            .padding(0.dp), // Se aplica padding (en este caso es cero)

        navigationIcon = {
            Row(modifier = Modifier.width(90.dp)) {
                IconButton(onClick = onMenuClick) {
                    Icon(
                        imageVector = Icons.Default.Menu, // Ícono del menú a la izquierda
                        contentDescription = "Menu Left"
                    )
                }
            }
        },

        actions = {
            Row(
                modifier = Modifier.width(90.dp),
                horizontalArrangement = Arrangement.End
            ) {

                IconButton(
                    onClick = { expanded2.value = !expanded2.value },
                    modifier = Modifier.width(30.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "More options"
                    )
                }
                DropdownMenu(
                    expanded = expanded2.value,
                    onDismissRequest = { expanded2.value = false }
                ) {
                    // First section
                    DropdownMenuItem(
                        text = { Text("Type") },
                        leadingIcon = {
                            Icon(
                                Icons.Outlined.AccountBox,
                                contentDescription = null
                            )
                        },
                        onClick = { /* Do something... */ }
                    )
                    DropdownMenuItem(
                        text = { Text("Share") },
                        leadingIcon = { Icon(Icons.Outlined.Share, contentDescription = null) },
                        onClick = { /* Do something... */ }
                    )

                }
            }

        },
        colors = TopAppBarDefaults.topAppBarColors(
            // containerColor = //azulverde20 // Cambia el color de fondo aquí
        )
    )
}
