//package de.syntax_institut.projektwoche1.ui.screens
//
//import AnswerAndQuestion
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.material3.Button
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.sp
//import androidx.lifecycle.viewmodel.compose.viewModel
//import de.syntax_institut.projektwoche1.ui.theme.Projektwoche1Theme
//import de.syntax_institut.projektwoche1.ui.viewmodels.QuizViewModel
//import kotlinx.coroutines.delay
//
//@Composable
//fun QuizScreen(
//    modifier: Modifier = Modifier,
//    quizViewModel: QuizViewModel = viewModel(),
//    onGameOver: (Int) -> Unit = {}
//) {
//    val currentQuestion = quizViewModel.currentQuestion
//    val selectedAnswerKey = quizViewModel.selectedAnswerKey
//    val answerConfirmed = quizViewModel.answerConfirmed
//    val isAnswerCorrect = quizViewModel.isAnswerCorrect
//    val gameRound = quizViewModel.gameRound
//
//    LaunchedEffect(answerConfirmed, gameRound.isGameOver) {
//        if (answerConfirmed) {
//            delay(1500)
//            if (gameRound.isGameOver) {
//                onGameOver(gameRound.winningLevel)
//            } else {
//
//                quizViewModel.loadQuestionForNextRound()
//            }
//        }
//    }
//    if (currentQuestion == null) {
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .background(Color.Black),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
//        )
//        {
//            Text(
//                text = "Lade Frage...",
//                color = Color.White,
//                fontSize = 24.sp
//            )
//            Button(onClick = { quizViewModel.resetGame() }) { Text("Neues Spiel starten") }
//        }
//    } else {
//        AnswerAndQuestion(
//            currentQuestion = currentQuestion,
//            selectedAnswerKey = selectedAnswerKey,
//            answerConfirmed = answerConfirmed,
//            isAnswerCorrect = isAnswerCorrect,
//            onSelectAnswer = { key -> quizViewModel.selectAnswer(key) },
//            onConfirmAnswer = { quizViewModel.confirmAnswer() },
//            modifier = modifier.fillMaxSize()
//        )
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//private fun QuizScreenPreview() {
//    Projektwoche1Theme {
//        QuizScreen()
//    }
//}
