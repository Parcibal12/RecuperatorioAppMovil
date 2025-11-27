package com.example.ejercicio4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    GeneradorSerieScreen()
                }
            }
        }
    }
}

@Composable
fun GeneradorSerieScreen(viewModel: SerieViewModel = viewModel()) {
    val resultado by viewModel.serieResultado.collectAsState()
    val errorActual by viewModel.mensajeError.collectAsState()

    var textoEntrada by remember { mutableStateOf("") }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(errorActual) {
        errorActual?.let { mensaje ->
            snackbarHostState.showSnackbar(mensaje)
            viewModel.errorMostrado()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Generador de Serie Especial",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            OutlinedTextField(
                value = textoEntrada,
                onValueChange = { textoEntrada = it },
                label = { Text("Ingresa un número entero (n)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    viewModel.generarSerie(textoEntrada)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Generar Serie")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Resultado:",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (resultado.isEmpty()) "..." else resultado,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}