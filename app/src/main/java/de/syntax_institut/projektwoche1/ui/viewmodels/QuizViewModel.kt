package de.syntax_institut.projektwoche1.ui.viewmodels


import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import de.syntax_institut.projektwoche1.data.DataSource
import de.syntax_institut.projektwoche1.data.GameRound
import de.syntax_institut.projektwoche1.data.Question


class QuizViewModel : ViewModel() {
    private val maxWinningLevel = 15
    var gameRound by mutableStateOf(
        GameRound(
            gameStarted = false,
            winningLevel = 0,
            joker1 = false,
            joker1view = false,
            joker2 = false,
            joker2view = false,
            joker3 = false,
            joker3view = false,
            isGameOver = false,
            gameTyp = ""
        )
    )
        private set
    var currentQuestion by mutableStateOf<Question?>(null)
        private set
    var selectedAnswerKey by mutableStateOf<String?>(null)
        private set
    var answerConfirmed by mutableStateOf(false)
    var isAnswerCorrect by mutableStateOf<Boolean?>(null)

    init {
        startGame()
    }

    private fun startGame() {
        gameRound = GameRound(
            gameStarted = true,
            winningLevel = 0,
            joker1 = false,
            joker1view = false,
            joker2 = false,
            joker2view = false,
            joker3 = false,
            joker3view = false,
            isGameOver = false,
            gameTyp = ""
        )
        loadQuestionForCurrentLevel()
    }

    fun loadQuestionForNextRound() {
        if (isAnswerCorrect == true) {
            val newWinningLevel = gameRound.winningLevel + 1
            gameRound = gameRound.copy(winningLevel = newWinningLevel)
            if (newWinningLevel >= maxWinningLevel) {
                gameRound = gameRound.copy(isGameOver = true)
                Log.d("QuizViewModel", "Spiel beendet (gewonnen) nach Feedback.")
            } else {
                loadQuestionForCurrentLevel()
                Log.d("QuizViewModel", "Nächste Frage geladen nach Feedback.")
            }
        } else {
            Log.d("QuizViewModel", "Spiel beendet (verloren) nach Feedback.")
        }
    }


    private fun loadQuestionForCurrentLevel() {
        val nextDifficulty = gameRound.winningLevel + 1

        if (gameRound.winningLevel >= maxWinningLevel) {
            gameRound = gameRound.copy(isGameOver = true)
            return
        }
        val questionsForNextDifficulty = DataSource.questionsList
            .filter { it.difficulty == nextDifficulty }

        if (questionsForNextDifficulty.isNotEmpty()) {
            val nextQuestion = questionsForNextDifficulty.random()
            currentQuestion = nextQuestion
            resetAnswerState()
        } else {
            gameRound = gameRound.copy(isGameOver = true)
        }
    }

    private fun resetAnswerState() {
        selectedAnswerKey = null
        answerConfirmed = false
        isAnswerCorrect = null
        Log.d("QuizViewModel", "Antwortzustand zurückgesetzt.")
    }

    fun selectAnswer(answerKey: String) {
        if (!answerConfirmed) {
            selectedAnswerKey = answerKey
            Log.d("QuizViewModel", "Antwort '$answerKey' ausgewählt.")
        }
    }

    fun confirmAnswer() {
        if (selectedAnswerKey != null && currentQuestion != null && !answerConfirmed) {
            answerConfirmed = true
            val correct = selectedAnswerKey == currentQuestion?.correctAnswer
            isAnswerCorrect = correct

            Log.d(
                "QuizViewModel",
                "Antwort bestätigt! isAnswerCorrect: $isAnswerCorrect, answerConfirmed: $answerConfirmed, selectedAnswer: $selectedAnswerKey, correct: ${currentQuestion?.correctAnswer}"
            )
            if (!correct) {
                gameRound = gameRound.copy(isGameOver = true)
            }

        }
    }


    fun useJoker1() { /* Implementierung hier */
    }

    fun useJoker2() { /* Implementierung hier */
    }

    fun useJoker3() { /* Implementierung hier */
    }

    fun resetGame() {
        gameRound = GameRound(
            gameStarted = false,
            winningLevel = 0,
            joker1 = false,
            joker1view = false,
            joker2 = false,
            joker2view = false,
            joker3 = false,
            joker3view = false,
            isGameOver = false,
            gameTyp = ""
        )
        startGame()
        Log.d("QuizViewModel", "Spiel zurückgesetzt.")
    }
}