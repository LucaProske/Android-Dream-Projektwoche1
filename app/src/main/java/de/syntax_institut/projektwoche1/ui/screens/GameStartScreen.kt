package de.syntax_institut.projektwoche1.ui.screens

import AnswerAndQuestion
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import de.syntax_institut.projektwoche1.data.DataSource
import de.syntax_institut.projektwoche1.ui.components.AudienceJokerDisplay
import de.syntax_institut.projektwoche1.ui.components.Background
import de.syntax_institut.projektwoche1.ui.components.GameLoser
import de.syntax_institut.projektwoche1.ui.components.GameWinner
import de.syntax_institut.projektwoche1.ui.components.JokerButtons
import de.syntax_institut.projektwoche1.ui.components.PhoneJokerDisplay
import de.syntax_institut.projektwoche1.ui.components.WinningLevelsDisplay
import de.syntax_institut.projektwoche1.ui.viewmodels.GameViewModel

@Composable
fun GameStartScreen(
    modifier: Modifier = Modifier,
    gameViewModel: GameViewModel = viewModel(),
) {
    val gameRound = gameViewModel.gameRound.observeAsState(DataSource.game).value
    val levels = gameViewModel.levels
    val currentQuestion = gameViewModel.currentQuestion
    val selectedAnswerKey = gameViewModel.selectedAnswerKey
    val answerConfirmed = gameViewModel.answerConfirmed
    val isAnswerCorrect = gameViewModel.isAnswerCorrect
    val showAudienceJokerDisplay = gameViewModel.showAudienceJokerDisplay
    val showPhoneJokerDisplay = gameViewModel.showPhoneJokerDisplay
    val showAnswerFeedback = gameViewModel.showAnswerFeedback
    val hiddenAnswerKeys = gameViewModel.hiddenAnswerKeys

    Box(modifier = Modifier.fillMaxSize()) {
        Background()

        if (gameRound.isGameOver && gameRound.winningLevel < 15) {
            GameLoser()
        } else if (gameRound.isGameOver && gameRound.winningLevel >= 15) {
            GameWinner()

        } else if (!gameRound.gameStarted) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                WinningLevelsDisplay(
                    gameRound = gameRound,
                    levels = levels,
                    modifier = Modifier
                        .width(130.dp)
                        .padding(bottom = 32.dp)
                )
                Text(
                    text = "Bist Du bereit,\nMillionär zu werden?",
                 //   horizontalAlignment = Alignment.CenterHorizontally,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { gameViewModel.startGame("ios") },
                    modifier = Modifier.padding(bottom = 64.dp)
                ) {
                    Text("Spiel starten (IOS)")
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { gameViewModel.startGame("android") },
                    modifier = Modifier.padding(bottom = 64.dp)
                ) {
                    Text("Spiel starten (Android)")
                }
            }
        } else {
            //Spiel ist gestartet
            Column(modifier = Modifier.fillMaxSize()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(350.dp)
                    //.weight(0.46f)
                ) {
                    Column(
                        modifier = Modifier
                            .weight(0.65f)
                            .fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        JokerButtons(
                            joker5050Available = gameRound.joker1 && !gameRound.joker1view,
                            jokerAudienceAvailable = gameRound.joker2 && !gameRound.joker2view,
                            jokerPhoneAvailable = gameRound.joker3 && !gameRound.joker3view,
                            onUseJoker = { jokerType ->
                                when (jokerType) {
                                    "50:50" -> gameViewModel.useJoker1_5050()
                                    "Audience" -> gameViewModel.useJoker2_Audience()
                                    "Phone" -> gameViewModel.useJoker3_Phone()
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp, start = 8.dp, end = 8.dp)
                        )

                        Column(
                            modifier = Modifier
                                //.fillMaxWidth()
                                .width(310.dp)
                                .height(290.dp)
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Box(
                                modifier = Modifier
                                    // .fillMaxWidth()
                                    .width(300.dp)
                                    .height(125.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                if (showAudienceJokerDisplay) {
                                    if (currentQuestion != null) {
                                        AudienceJokerDisplay(
                                            modifier = Modifier.fillMaxSize(),
                                            question = currentQuestion
                                        )
                                    }
                                }
                            }

                            Box(
                                modifier = Modifier
                                    // .fillMaxWidth()
                                    .width(300.dp)
                                    .height(125.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                if (showPhoneJokerDisplay && currentQuestion != null) {
                                    PhoneJokerDisplay(
                                        modifier = Modifier.fillMaxSize(),
                                        phoneJokerHint = currentQuestion.phoneJokerHint
                                    )
                                }
                            }
                            Spacer(
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }


                    WinningLevelsDisplay(
                        gameRound = gameRound,
                        levels = levels,
                        modifier = Modifier
                            .width(130.dp)
                            .height(340.dp)
                            .fillMaxHeight()
                            .padding(end = 16.dp, top = 16.dp, bottom = 10.dp, start = 8.dp)
                    )
                }
              //  Spacer(modifier = Modifier.weight(0.5f))
                currentQuestion?.let {
                    AnswerAndQuestion(
                        currentQuestion = it,
                        selectedAnswerKey = selectedAnswerKey,
                        answerConfirmed = answerConfirmed,
                        isAnswerCorrect = isAnswerCorrect,
                        onSelectAnswer = { answerKey -> gameViewModel.selectAnswer(answerKey) },
                        hiddenAnswerKeys = hiddenAnswerKeys,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(350.dp),
                        //.weight(0.44f),
                        confirmButton = {}
                    )
                }
            }

            if (currentQuestion != null) {
                    Button(
                        onClick = { gameViewModel.confirmAnswer() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF28A745)),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                            .padding(horizontal = 16.dp)
                            .align(Alignment.BottomCenter),
                        enabled = selectedAnswerKey != null && !answerConfirmed
                    ) {
                        Text(
                            text = "Antwort überprüfen",
                            color = Color.White,
                            fontSize = 20.sp
                        )
                    }
                }

            }
            AnimatedVisibility(
                visible = showAnswerFeedback,
                enter = fadeIn(animationSpec = tween(500)) + scaleIn(animationSpec = tween(500)),
                exit = fadeOut(animationSpec = tween(500)) + scaleOut(animationSpec = tween(500)),
                modifier = Modifier.align(Alignment.Center)
            ) {
                val text = if (isAnswerCorrect == true) "RICHTIG!" else "FALSCH!"
                val color = if (isAnswerCorrect == true) Color.Green else Color.Red
                Text(
                    text = text,
                    fontSize = 60.sp,
                    fontWeight = FontWeight.Black,
                    color = color,
                    modifier = Modifier
                        .background(Color.Black.copy(alpha = 0.7f), RoundedCornerShape(16.dp))
                        .padding(horizontal = 32.dp, vertical = 16.dp)
                )
                DisposableEffect(Unit) {
                    onDispose {
                        if (isAnswerCorrect == true && !gameRound.isGameOver) {
                            gameViewModel.resetAnswerStateForNextQuestion()
                        }
                    }
                }
            }
        }
    }

    @Preview(showBackground = true)
    @Composable
    private fun GameStartScreenPreview() {
        MaterialTheme {
            GameStartScreen()
        }
    }
