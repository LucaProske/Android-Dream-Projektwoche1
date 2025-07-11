package de.syntax_institut.projektwoche1.ui.viewmodels

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.syntax_institut.projektwoche1.data.DataSource
import de.syntax_institut.projektwoche1.data.GameRound
import de.syntax_institut.projektwoche1.data.Level
import de.syntax_institut.projektwoche1.data.Question
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

class GameViewModel : ViewModel() {
    private val maxWinningLevel = 15
    val levels: List<Level> = DataSource.levels

    private val _gameRound = MutableLiveData<GameRound>(DataSource.game)
    val gameRound: LiveData<GameRound>
        get() = _gameRound

    var currentQuestion by mutableStateOf<Question?>(null)
        private set
    var selectedAnswerKey by mutableStateOf<String?>(null)
        private set
    var answerConfirmed by mutableStateOf(false)
        private set
    var isAnswerCorrect by mutableStateOf<Boolean?>(null)
        private set

    var showAudienceJokerDisplay by mutableStateOf(false)
        private set
    var showPhoneJokerDisplay by mutableStateOf(false)
        private set

    var showAnswerFeedback by mutableStateOf(false)
        private set

    var hiddenAnswerKeys by mutableStateOf<List<String>>(emptyList())

    fun startGame(gameTyp: String) {
        _gameRound.value = _gameRound.value?.copy(
            gameStarted = true,
            winningLevel = 1,
            isGameOver = false,
            joker1 = true, joker1view = false,
            joker2 = true, joker2view = false,
            joker3 = true, joker3view = false,
            gameTyp = gameTyp
        )
        loadQuestionForCurrentLevel()
        resetJokerDisplayStates()
        resetFiftyFiftyState()
    }

    fun resetGame() {
        _gameRound.value = DataSource.game.copy(winningLevel = 0)
        currentQuestion = null
        resetAnswerState()
        resetJokerDisplayStates()
        showAnswerFeedback = false
        resetFiftyFiftyState()
    }

    private fun loadQuestionForCurrentLevel() {
        _gameRound.value?.let { currentRound ->
            if (currentRound.isGameOver) {
                return
            }

            val targetDifficulty = currentRound.winningLevel

            if (targetDifficulty > maxWinningLevel) {
                _gameRound.value = currentRound.copy(isGameOver = true)
                return
            }

            val questionsForDifficulty: List<Question>
            if (currentRound.gameTyp == "android") {
                questionsForDifficulty = DataSource.questionsList
                    .filter { it.difficulty == targetDifficulty }
            } else {
                questionsForDifficulty = DataSource.questionsListIos
                    .filter { it.difficulty == targetDifficulty }
            }

            if (questionsForDifficulty.isNotEmpty()) {
                val nextQuestion = questionsForDifficulty.random(Random)
                currentQuestion = nextQuestion
                resetJokerDisplayStates()
                resetFiftyFiftyState()
            } else {
                _gameRound.value = currentRound.copy(isGameOver = true)
            }
        }
    }


    fun selectAnswer(answerKey: String) {
        if (!answerConfirmed) {
            selectedAnswerKey = answerKey
        }
    }

    fun confirmAnswer() {
        if (selectedAnswerKey != null && currentQuestion != null && !answerConfirmed) {
            answerConfirmed = true
            val correct = selectedAnswerKey == currentQuestion?.correctAnswer
            isAnswerCorrect = correct

            showAnswerFeedback = true

            viewModelScope.launch {
                delay(2000)
                showAnswerFeedback = false

                if (!correct) {
                    _gameRound.value = _gameRound.value?.copy(isGameOver = true)
                    resetAnswerState()
                    resetFiftyFiftyState()
                } else {
                    _gameRound.value?.let { currentRound ->
                        val newWinningLevel = currentRound.winningLevel + 1
                        _gameRound.value = currentRound.copy(winningLevel = newWinningLevel)

                        if (newWinningLevel > maxWinningLevel) {
                            _gameRound.value = currentRound.copy(isGameOver = true)
                            resetAnswerState()
                            resetFiftyFiftyState()
                        } else {
                            loadQuestionForCurrentLevel()
                        }
                    }
                }
            }
        }
    }

    fun resetAnswerStateForNextQuestion() {
        selectedAnswerKey = null
        answerConfirmed = false
        isAnswerCorrect = null
        resetFiftyFiftyState()
    }

    private fun resetAnswerState() {
        selectedAnswerKey = null
        answerConfirmed = false
        isAnswerCorrect = null
        resetFiftyFiftyState()
    }

    private fun resetJokerDisplayStates() {
        showAudienceJokerDisplay = false
        showPhoneJokerDisplay = false
    }

    private fun resetFiftyFiftyState() {
        hiddenAnswerKeys = emptyList()
    }

    fun useJoker1_5050() {
        _gameRound.value?.let { currentRound ->
            if (currentRound.joker1 && !currentRound.joker1view && currentQuestion != null) {
                _gameRound.value = currentRound.copy(joker1view = true, joker1 = false)

                val allAnswerKeys = listOf("answer1", "answer2", "answer3", "answer4")
                val correctAnswerKey = currentQuestion!!.correctAnswer

                val incorrectAnswerKeys = allAnswerKeys.filter { it != correctAnswerKey }

                val answerToHide = incorrectAnswerKeys.shuffled().take(2)
                hiddenAnswerKeys = answerToHide

                Log.d("GameViewModel", "Joker 50:50 verwendet.")
            }
        }
    }

    fun useJoker2_Audience() {
        _gameRound.value?.let { currentRound ->
            if (currentRound.joker2 && !currentRound.joker2view) {
                _gameRound.value = currentRound.copy(
                    joker2view = true,
                    joker2 = false
                ) // Joker als genutzt markieren
                showAudienceJokerDisplay = true // Anzeige aktivieren
                Log.d("GameViewModel", "Joker Publikum verwendet.")
            }
        }
    }

    fun useJoker3_Phone() {
        _gameRound.value?.let { currentRound ->
            if (currentRound.joker3 && !currentRound.joker3view) {
                _gameRound.value = currentRound.copy(
                    joker3view = true,
                    joker3 = false
                ) // Joker als genutzt markieren
                showPhoneJokerDisplay = true // Anzeige aktivieren
                Log.d("GameViewModel", "Joker Telefon verwendet.")
            }
        }
    }
}