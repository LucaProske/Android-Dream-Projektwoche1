import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.projektwoche1.data.Question
import de.syntax_institut.projektwoche1.ui.theme.Projektwoche1Theme

@Composable
fun AnswerAndQuestion(
    currentQuestion: Question,
    selectedAnswerKey: String?,
    answerConfirmed: Boolean,
    isAnswerCorrect: Boolean?,
    onSelectAnswer: (String) -> Unit,
    hiddenAnswerKeys: List<String>,
    modifier: Modifier = Modifier,
    confirmButton: @Composable () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(40.dp)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = currentQuestion.questionText,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF003366), Color(0xFF001A33))
                    )
                )
                .padding(20.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth(),
                //.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.Top)
        ) {
            @Composable
            fun AnswerButton(
                answerKey: String,
                answerText: String,
                displayLetter: String,
                modifier: Modifier = Modifier
            ) {
                val isHidden = hiddenAnswerKeys.contains(answerKey)
                val buttonColor = when {
                    isHidden -> Color.Gray.copy(alpha = 0.5f)
                    answerConfirmed -> {
                        if (answerKey == currentQuestion.correctAnswer) {
                            Color.Green
                        } else if (answerKey == selectedAnswerKey && isAnswerCorrect == false) {
                            Color.Red
                        } else {
                            Color(0xFF007BFF)
                        }
                    }

                    answerKey == selectedAnswerKey -> Color(0xFFFFA500)
                    else -> Color(0xFF007BFF)
                }

                Log.d(
                    "AnswerButton",
                    "Button '$answerKey': answerConfirmed: $answerConfirmed, isAnswerCorrect: $isAnswerCorrect, selectedAnswerKey: $selectedAnswerKey, correct: ${currentQuestion.correctAnswer}"
                )
                Button(
                    onClick = { onSelectAnswer(answerKey) },
                    colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                    modifier = modifier
                        //.height(IntrinsicSize.Min)
                        .height(40.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    enabled = !answerConfirmed && !isHidden
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = displayLetter,
                            color = if (isHidden) Color.Black.copy(alpha = 0.7f) else Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(start = 8.dp)
                        )
                        Text(
                            text = answerText,
                            color = if (isHidden) Color.Black.copy(alpha = 0.7f) else Color.White,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .align(Alignment.Center)
                                .padding(horizontal = 24.dp)
                        )
                    }
                }
            }
            AnswerButton(
                answerKey = "answer1",
                answerText = currentQuestion.answer1,
                displayLetter = "A:",
                modifier = Modifier.fillMaxWidth()
            )
            AnswerButton(
                answerKey = "answer2",
                answerText = currentQuestion.answer2,
                displayLetter = "B:",
                modifier = Modifier.fillMaxWidth()
            )
            AnswerButton(
                answerKey = "answer3",
                answerText = currentQuestion.answer3,
                displayLetter = "C:",
                modifier = Modifier.fillMaxWidth()
            )
            AnswerButton(
                answerKey = "answer4",
                answerText = currentQuestion.answer4,
                displayLetter = "D:",
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AnswerAndQuestionPreview() {
    Projektwoche1Theme {
        val dummyQuestion = Question(
            id = 1,
            questionText = "Was ist die Hauptstadt von Frankreich?",
            answer1 = "Berlin",
            answer2 = "Paris ist eine sehr lange Antwort um zu testen ob es auch mit mehr Text funktioniert.",
            answer3 = "Rom",
            answer4 = "Madrid",
            correctAnswer = "answer2",
            difficulty = 1,
            phoneJokerHint = "Paris ist eine wunderschöne Stadt an der Seine"
        )
        val previewHiddenAnswerKeys = listOf("answer1", "answer3")
        AnswerAndQuestion(
            currentQuestion = dummyQuestion,
            selectedAnswerKey = "answer1",
            answerConfirmed = false,
            isAnswerCorrect = null,
            onSelectAnswer = {},
            hiddenAnswerKeys = previewHiddenAnswerKeys ,
            confirmButton = {
                Button(onClick = {}) {
                    Text("Antwort überprüfen")
                }
            }
        )
    }
}