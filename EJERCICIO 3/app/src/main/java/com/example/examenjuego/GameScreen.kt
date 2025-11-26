package com.example.examenjuego

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun GameScreen(viewModel: GameViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Adivina el número",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        StatusCard(message = state.feedbackMessage, status = state.gameStatus)

        Spacer(modifier = Modifier.height(24.dp))

        if (state.gameStatus == GameStatus.PLAYING) {
            GameControls(
                userGuess = state.userGuess,
                onGuessChanged = { viewModel.onEvent(GameEvent.OnGuessChanged(it)) },
                onSubmit = { viewModel.onEvent(GameEvent.OnGuessSubmitted) }
            )
        } else {
            Button(
                onClick = { viewModel.onEvent(GameEvent.OnRestartGame) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Reiniciar el juego")
            }
        }
    }
}

@Composable
fun StatusCard(message: String, status: GameStatus) {
    val containerColor = when (status) {
        GameStatus.WON -> Color.Green.copy(alpha = 0.1f)
        GameStatus.LOST -> Color.Red.copy(alpha = 0.1f)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Text(
            text = message,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
fun GameControls(
    userGuess: String,
    onGuessChanged: (String) -> Unit,
    onSubmit: () -> Unit
) {
    Column {
        OutlinedTextField(
            value = userGuess,
            onValueChange = onGuessChanged,
            label = { Text("Ingrese un número (1-20)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onSubmit,
            modifier = Modifier.fillMaxWidth(),
            enabled = userGuess.isNotEmpty()
        ) {
            Text("Verificar")
        }
    }
}