package com.example.examenjuego

data class GameUiState(
    val targetNumber: Int,
    val attemptsLeft: Int = 5,
    val userGuess: String = "",
    val gameStatus: GameStatus = GameStatus.PLAYING,
    val feedbackMessage: String = "Adivina el número entre 1 y 20"
)

enum class GameStatus {
    PLAYING, WON, LOST
}

sealed class GameEvent {
    data class OnGuessChanged(val value: String) : GameEvent()
    object OnGuessSubmitted : GameEvent()
    object OnRestartGame : GameEvent()
}