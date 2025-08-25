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
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import kotlinx.coroutines.launch
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import registro

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Register(navController: NavController) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var responseMessage by remember { mutableStateOf("") }
    val coroutineScope = rememberCoroutineScope()

    // Obtén el contexto actual
    val context = LocalContext.current
    val backgroundColor = Color(0xFFF7F7F7)
    val primaryColor = Color(0xFF6200EE)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título
        Text(
            text = "Crear Cuenta",
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Campo de nombre de usuario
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
            visualTransformation = PasswordVisualTransformation(),
            leadingIcon = {
                Icon(imageVector = Icons.Default.Lock, contentDescription = "Contraseña")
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

        // Campo de confirmación de contraseña
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            textStyle = TextStyle(
                color = Color.White, // Cambia aquí el color del texto
                fontSize = 16.sp // Puedes también cambiar el tamaño del texto si lo deseas
            ),
            label = { Text("Confirmar Contraseña") },
            visualTransformation = PasswordVisualTransformation(),
            leadingIcon = {
                Icon(imageVector = Icons.Default.Lock, contentDescription = "Confirmar Contraseña")
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedBorderColor = primaryColor,
                unfocusedBorderColor = Color.Gray
            )


        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botón de Registrar
        Button(
            onClick = {
                coroutineScope.launch {
                    // Validar que las contraseñas coinciden
                    if (password == confirmPassword) {
                        // Llama la función para registrar al usuario (deberías definir esta función)
                        registro(username, password, context, navController) { mensaje ->
                            responseMessage = mensaje
                        }
                    } else {
                        responseMessage = "Las contraseñas no coinciden."
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Registrar", color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mensaje de respuesta (error, éxito, etc.)
        if (responseMessage.isNotEmpty()) {
            Text(text = responseMessage, color = Color.Red)
        }
    }
}
