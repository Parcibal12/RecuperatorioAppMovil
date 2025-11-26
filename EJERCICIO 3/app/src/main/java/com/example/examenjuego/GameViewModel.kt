package com.example.examenjuego

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.random.Random

class GameViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GameUiState(targetNumber = generateTargetNumber()))
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    fun onEvent(event: GameEvent) {
        when (event) {
            is GameEvent.OnGuessChanged -> {
                if (event.value.all { it.isDigit() }) {
                    _uiState.update { it.copy(userGuess = event.value) }
                }
            }
            GameEvent.OnGuessSubmitted -> processGuess()
            GameEvent.OnRestartGame -> resetGame()
        }
    }

    private fun processGuess() {
        val currentState = _uiState.value
        val guess = currentState.userGuess.toIntOrNull() ?: return

        _uiState.update { state ->
            if (guess == state.targetNumber) {
                state.copy(
                    gameStatus = GameStatus.WON,
                    feedbackMessage = "Correcto. El número era ${state.targetNumber}"
                )
            } else {
                val newAttempts = state.attemptsLeft - 1
                if (newAttempts <= 0) {
                    state.copy(
                        gameStatus = GameStatus.LOST,
                        attemptsLeft = 0,
                        feedbackMessage = "Juego terminado. El número era ${state.targetNumber}"
                    )
                } else {
                    val hint = if (guess < state.targetNumber) "Es mayor" else "Es menor"
                    state.copy(
                        attemptsLeft = newAttempts,
                        feedbackMessage = "Incorrecto. $hint. Quedan $newAttempts intentos",
                        userGuess = ""
                    )
                }
            }
        }
    }

    private fun resetGame() {
        _uiState.value = GameUiState(targetNumber = generateTargetNumber())
    }

    private fun generateTargetNumber(): Int {
        return Random.nextInt(1, 21)
    }
}