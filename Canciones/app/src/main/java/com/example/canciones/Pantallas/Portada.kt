package com.example.canciones.Pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.canciones.Pantallas.Componentes.AppDrawer
import com.example.canciones.Pantallas.Componentes.TopBar
import com.example.canciones.R
import getUsername
import kotlinx.coroutines.launch

@Composable
fun Portada(navController: NavController) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var username = getUsername(context)

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = { AppDrawer(navController) })
    {

        Scaffold(
            topBar = {
                if (username != null) {
                    TopBar(
                        title = username,
                        onMenuClick = {
                            scope.launch { drawerState.open() }
                        }

                    )
                }
            }
        ) { paddingValues ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues), // Ajuste de padding
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo), // Reemplaza con tu recurso de imagen
                    contentDescription = "Logo de la app",
                    modifier = Modifier
                        .size(150.dp) // Ajusta el tamaño según lo necesites
                )
                Spacer(modifier = Modifier.size(20.dp)) // Espacio entre image

                Text(
                    text = "Song Pot",
                    fontSize = 40.sp,
                    // fontFamily = FontTittle
                )
                Spacer(modifier = Modifier.size(50.dp))

                Button(
                    onClick = { navController.navigate("Descubrir") },
                    modifier = Modifier.width(200.dp)
                ) {
                    Text(text = "Descubrir Canciones")
                }

                Button(
                    onClick = { navController.navigate("MisCanciones") },
                    modifier = Modifier.width(200.dp)
                ) {
                    Text(text = "Mis Canciones")
                }

                Button(
                    onClick = { navController.navigate("AñadirCancion") },
                    modifier = Modifier.width(200.dp)
                ) {
                    Text(text = "Añadir Cancion")
                }

                Button(
                    onClick = { navController.navigate("Valorar") },
                    modifier = Modifier.width(200.dp)
                ) {
                    Text(text = "Valorar")
                }

            }
        }
    }
}
