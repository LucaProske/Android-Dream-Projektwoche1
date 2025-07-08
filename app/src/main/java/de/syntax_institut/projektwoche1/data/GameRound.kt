package de.syntax_institut.projektwoche1.data

data class GameRound(
    val gameStarted: Boolean,
    val winningLevel: Int,
    val joker1: Boolean,
    val joker2: Boolean,
    val joker3: Boolean,
    val isGameOver: Boolean
)