package com.example.navigation_statement_task_7.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.multicompous.navigation.ventana2
import com.example.navigation_statement_task_7.R

@Composable
fun SummaryPantalla(navController: NavController, name: String, email: String, category: String) {
    val nombre = stringResource(id = R.string.nomText2)
    val correo = stringResource(id = R.string.correo)
    val categria = stringResource(id = R.string.categoria)
    val imagenResId =  obtenerImagenPorCategoria(categoriaEscogida(category))
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(fontSize = 30.sp, text = stringResource(id = R.string.resumenReg))
        meterImagen(painterResource(id = imagenResId))
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "$nombre $name")
        Text(text = "$correo $email")
        Text(text = "$categria $category")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate(ventana2) }) {
            Text(stringResource(id = R.string.newReg))
        }
        Spacer(modifier = Modifier.height(8.dp))
        ExitApp(navController)
    }
}

@Composable
fun categoriaEscogida(category: String): Int {
    val localContext = LocalContext.current
    val listaOpciones = remember {
        localContext.resources.getStringArray(R.array.radio_options).toList()
    }
    return listaOpciones.indexOfFirst { it == category }.takeIf { it != -1 } ?: 0
}

@Composable
fun obtenerImagenPorCategoria(numero: Int): Int {
    return when (numero) {
        0 -> R.drawable.shonen
        1 -> R.drawable.seinen
        2 -> R.drawable.josei
        3 -> R.drawable.kodomo
        4 -> R.drawable.romance
        5 -> R.drawable.comedia
        6 -> R.drawable.accion
        7 -> R.drawable.fantasia
        else -> R.drawable.anime
    }
}
