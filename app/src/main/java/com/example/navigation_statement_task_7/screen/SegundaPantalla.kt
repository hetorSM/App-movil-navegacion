package com.example.navigation_statement_task_7.screen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.multicompous.navigation.ventana3
import com.example.navigation_statement_task_7.R
import kotlinx.coroutines.launch

@Composable
fun SegundaPantalla(navController: NavController) {
    val localContext = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val listaOpciones = remember {
        localContext.resources.getStringArray(R.array.radio_options).toList()
    }

    val selecionCategoria = stringResource(id = R.string.selecionCat)
    val nombreTexto = stringResource(id = R.string.nomText)
    val correo = stringResource(id = R.string.email)

    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var opciones by remember { mutableStateOf<String?>(null) }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text(nombreTexto) },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = email,
                onValueChange = { email = it },
                label = { Text(correo) },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = selecionCategoria)
            Spacer(modifier = Modifier.height(8.dp))
            listaOpciones.forEach { option ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RadioButton(
                        selected = opciones == option,
                        onClick = { opciones = option }
                    )
                    Text(text = option, modifier = Modifier.padding(start = 8.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            SaveButton(
                nombre = nombre, email = email, opciones = opciones,
                navController = navController, snackbarHostState = snackbarHostState
            )
            ExitApp(navController)
        }
    }
}

@Composable
fun SaveButton(
    nombre: String,
    email: String,
    opciones: String?,
    navController: NavController,
    snackbarHostState: SnackbarHostState
) {
    val localContext = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val camposNulos = stringResource(id = R.string.camposVacios)
    val selecionOpciones = stringResource(id = R.string.selecionOp)
    Button(
        onClick = {
            if (nombre.isBlank() || email.isBlank()) {
                Toast.makeText(
                    localContext,
                    camposNulos,
                    Toast.LENGTH_SHORT
                ).show()
            } else if (opciones == null) {
                coroutineScope.launch {
                    snackbarHostState.showSnackbar(selecionOpciones)
                }
            } else {
                navController.navigate("$ventana3/$nombre/$email/${opciones!!}")
            }
        }
    ) {
        Text(stringResource(id = R.string.guardar))
    }
}
