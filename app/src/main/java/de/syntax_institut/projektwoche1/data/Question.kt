package de.syntax_institut.projektwoche1.data

data class Question(
    val id: Int,
    val difficulty: Int,
    val questionText: String,
    val answer1: String,
    val answer2: String,
    val answer3: String,
    val answer4: String,
    val correctAnswer: String,
    val phoneJokerHint: String
)
