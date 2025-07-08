import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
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
    onSelectAnswer: (String) -> Unit, // Callback für Antwortauswahl
    onConfirmAnswer: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        Text(
            text = currentQuestion.questionText,
            color = Color.White,
            fontSize = 22.sp,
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
                .padding(bottom = 28.dp)
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            @Composable
            fun AnswerButton(answerKey: String, answerText: String) {
                val buttonColor = when {
                    answerConfirmed -> {
                        if (answerKey == currentQuestion.correctAnswer) {
                            Color.Green
                        } else if (answerKey == selectedAnswerKey && isAnswerCorrect == false) {
                            Color.Red
                        } else {
                            Color(0xFF007BFF)
                        }
                    }

                    answerKey == selectedAnswerKey -> Color(0xFF0056B3)
                    else -> Color(0xFF007BFF)
                }

                Log.d(
                    "AnswerButton",
                    "Button '$answerKey': answerConfirmed: $answerConfirmed, isAnswerCorrect: $isAnswerCorrect, selectedAnswerKey: $selectedAnswerKey, correct: ${currentQuestion.correctAnswer}"
                )
                Button(
                    onClick = { onSelectAnswer(answerKey) },
                    colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                        .height(IntrinsicSize.Min),
                    enabled = !answerConfirmed
                ) {
                    Text(
                        text = answerText,
                        color = Color.White,
                        fontSize = 18.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AnswerButton("answer1", "A: ${currentQuestion.answer1}")
                AnswerButton("answer2", "B: ${currentQuestion.answer2}")
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AnswerButton("answer3", "C: ${currentQuestion.answer3}")
                AnswerButton("answer4", "D: ${currentQuestion.answer4}")
            }
        }

        Button(
            onClick = onConfirmAnswer,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF28A745)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            enabled = selectedAnswerKey != null && !answerConfirmed
        ) {
            Text(text = "Antwort bestätigen", color = Color.White, fontSize = 20.sp)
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
            answer2 = "Paris",
            answer3 = "Rom",
            answer4 = "Madrid",
            correctAnswer = "answer2",
            difficulty = 1,
            phoneJokerHint = "Paris ist eine wunderschöne Stadt an der Seine"
        )
        AnswerAndQuestion(
            currentQuestion = dummyQuestion,
            selectedAnswerKey = "answer1",
            answerConfirmed = false,
            isAnswerCorrect = null,
            onSelectAnswer = {},
            onConfirmAnswer = {}
        )
    }
}