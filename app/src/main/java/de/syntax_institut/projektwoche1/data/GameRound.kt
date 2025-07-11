package de.syntax_institut.projektwoche1.data

data class GameRound(
    val gameStarted: Boolean,
    val winningLevel: Int,
    val joker1: Boolean,
    val joker1view: Boolean,
    val joker2: Boolean,
    val joker2view: Boolean,
    val joker3: Boolean,
    val joker3view: Boolean,
    val isGameOver: Boolean,
    val gameTyp: String
)