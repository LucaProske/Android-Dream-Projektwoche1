package de.syntax_institut.projektwoche1.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.projektwoche1.R
import de.syntax_institut.projektwoche1.data.Question
import de.syntax_institut.projektwoche1.ui.utilities.AudienceVotesGenerator

@Composable
fun AudienceJokerDisplay(
    question: Question,
    modifier: Modifier = Modifier
) {
    val answers = listOf(
        question.answer1,
        question.answer2,
        question.answer3,
        question.answer4
    )

    val answerKeyToIndex = mapOf(
        "answer1" to 0,
        "answer2" to 1,
        "answer3" to 2,
        "answer4" to 3
    )

    val correctIndex = answerKeyToIndex[question.correctAnswer] ?: 0

//    val correctIndex = when (question.correctAnswer) {
//        "answer1" -> 0
//        "answer2" -> 1
//        "answer3" -> 2
//        "answer4" -> 3
//        else -> 0
//    }

    val audienceVotes = remember { AudienceVotesGenerator(correctIndex) }

    val barColors = listOf(Color.Blue, Color.Green, Color.Cyan, Color.Magenta)
    val labels = listOf("A", "B", "C", "D")

    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color(0xFF000080).copy(alpha = 0.6f)),
        border = BorderStroke(2.dp, Color(0xFFFFA500).copy(alpha = 0.4f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.outline_groups_2_24),
                contentDescription = "Publikum",
                modifier = Modifier
                    .padding(8.dp)
                    .size(24.dp)
                    .align(Alignment.TopStart)
            )

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 40.dp, end = 16.dp, bottom = 16.dp, top = 8.dp),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                audienceVotes.forEachIndexed { index, percent ->
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .height((percent * 1.0).dp)
                                .width(20.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(barColors[index])
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = labels[index],
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AudienceJokerDisplayPreview() {
    val question = Question(
        id = 1,
        difficulty = 1,
        questionText = "Welches Schlüsselwort deklariert eine unveränderliche Variable?",
        answer1 = "var",
        answer2 = "val",
        answer3 = "const",
        answer4 = "let",
        correctAnswer = "answer2",
        phoneJokerHint = "Denke an 'value' oder 'final'."
    )

    AudienceJokerDisplay(
        question = question,
        modifier = Modifier
            .width(300.dp)
            .height(125.dp)
    )
}