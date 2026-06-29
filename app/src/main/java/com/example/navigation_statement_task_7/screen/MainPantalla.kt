package com.example.navigation_statement_task_7.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.multicompous.navigation.ventana2
import com.example.multicompous.navigation.ventana4
import com.example.navigation_statement_task_7.R

@Composable
fun MainPantalla(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        meterImagen(painterResource(id = R.drawable.anime))
        Text(
            text = stringResource(id = R.string.saludo),
            fontSize = 30.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            navController.navigate(ventana2)
        }) { Text(stringResource(id = R.string.registro)) }
        Spacer(modifier = Modifier.height(16.dp))
        ExitApp(navController)
    }
}

@Composable
fun meterImagen(foto: Painter) {
    Image(
        painter = foto,
        contentDescription = "Foto",
        modifier = Modifier
            .fillMaxWidth(),
        contentScale = ContentScale.FillWidth
    )
}

@Composable
fun ExitApp(navController: NavController) {
    Button(onClick = {
        navController.navigate(ventana4)
    }) { Text(stringResource(id = R.string.exit)) }
}
