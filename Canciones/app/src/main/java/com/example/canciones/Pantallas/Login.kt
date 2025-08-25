package com.example.canciones.Pantallas

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import iniciarSesion
import kotlinx.coroutines.launch
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Login(navController: NavHostController) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var responseMessage by remember { mutableStateOf("") }
    val coroutineScope = rememberCoroutineScope()

    // Obtén el contexto actual
    val context = LocalContext.current

    // Fondo personalizado
    val backgroundColor = Color(0xFFF7F7F7)
    val primaryColor = Color(0xFF6200EE) // Color de botón

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título
        Text(
            text = "Iniciar Sesión",
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Campo de usuario
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            textStyle = TextStyle(
                color = Color.White, // Cambia aquí el color del texto
                fontSize = 16.sp // Puedes también cambiar el tamaño del texto si lo deseas
            ),
            label = { Text("Usuario") },
            leadingIcon = {
                Icon(imageVector = Icons.Default.Person, contentDescription = "Usuario")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedBorderColor = primaryColor,
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de contraseña
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            textStyle = TextStyle(
                color = Color.White, // Cambia aquí el color del texto
                fontSize = 16.sp // Puedes también cambiar el tamaño del texto si lo deseas
            ),
            label = { Text("Contraseña") },
            leadingIcon = {
                Icon(imageVector = Icons.Default.Lock, contentDescription = "Contraseña")
            },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedBorderColor = primaryColor,
                unfocusedBorderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botón de Iniciar Sesión
        Button(
            onClick = {
                coroutineScope.launch {
                    // Pasar el contexto a la función iniciarSesion
                    iniciarSesion(username, password, context, navController) { mensaje ->
                        responseMessage = mensaje
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),

            shape = MaterialTheme.shapes.medium
        ) {
            Text("Iniciar Sesión", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mensaje de respuesta (error, éxito, etc.)
        if (responseMessage.isNotEmpty()) {
            Text(text = responseMessage, color = Color.Red)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mensaje de respuesta (error, éxito, etc.)
        if (responseMessage.isNotEmpty()) {
            Text(text = responseMessage, color = Color.Red)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botón para ir a la pantalla de registro
        TextButton(
            onClick = {
                // Navegar a la pantalla de registro
                navController.navigate("Registro")
            }
        ) {
            Text(text = "¿No tienes una cuenta? Regístrate", color = primaryColor)
        }

    }
}

