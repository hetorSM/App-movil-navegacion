package com.example.navigation_statement_task_7.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.multicompous.navigation.ventana1
import com.example.navigation_statement_task_7.R

@Composable
fun ExitPantalla(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            stringResource(id = R.string.finalMsg),
            Modifier.padding(5.dp)
        )
        meterImagen(painterResource(id = R.drawable.saitama_vs_bobobo))
        Text(
            text = stringResource(id = R.string.mesageFinal),
            fontSize = 30.sp,
            textAlign = TextAlign.Center, modifier = Modifier
                .padding(20.dp)
        )
        Button(onClick = {
            navController.navigate(ventana1)
        }) {
            Text(stringResource(id = R.string.irRegistro))
        }
    }
}
