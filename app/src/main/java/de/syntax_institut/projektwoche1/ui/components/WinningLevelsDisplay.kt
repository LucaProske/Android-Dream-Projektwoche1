package de.syntax_institut.projektwoche1.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import de.syntax_institut.projektwoche1.data.GameRound
import de.syntax_institut.projektwoche1.data.Level
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.projektwoche1.data.DataSource

@Composable
fun WinningLevelsDisplay(
    gameRound: GameRound,
    levels: List<Level>,
    modifier: Modifier = Modifier
) {
    val orangeColor = Color(0xFFFFA500)
    val greenColor = Color(0xFF00FF00)
    val currentLevelSolidColor = Color(0xFFFFE959)
    val defaultLevelBackgroundColor = Color.Transparent
    val cardBackgroundColor = Color(0xFF000080).copy(alpha = 0.9f)
    val barHorizontalPadding = 5.dp
    val currentLevelCutCornerShape = CutCornerShape(
        topStart = 6.dp,
        bottomStart = 6.dp,
        topEnd = 6.dp,
        bottomEnd = 6.dp
    )

    Card(
        modifier = modifier
            .width(170.dp),
        colors = CardDefaults.cardColors(
            containerColor = cardBackgroundColor
        ),
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        border = BorderStroke(2.dp, orangeColor)
    ) {
        Column(
            modifier = Modifier
                .padding(vertical = 8.dp)
        ) {
            levels.forEach { level ->
                val isCurrentLevel = level.levelNumber == gameRound.winningLevel
                val isAchievedLevel =
                    gameRound.gameStarted && level.levelNumber < gameRound.winningLevel

                val textColor = when {
                    isAchievedLevel -> greenColor
                    else -> orangeColor
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(30.dp)
                        .padding(vertical = 2.dp)
                ) {
                    if (isCurrentLevel) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .fillMaxHeight()
                                .padding(horizontal = barHorizontalPadding)
                                .background(currentLevelSolidColor, shape = currentLevelCutCornerShape)
                                .clip(currentLevelCutCornerShape)
                        )
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight()
                            .padding(horizontal = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${level.levelNumber} ",
                            color = textColor,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(0.3f)
                        )
                        Text(
                            text = level.amount,
                            color = textColor,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(0.7f)
                        )
                    }
                }
            }
        }
    }
}


    @Preview(showBackground = true)
    @Composable
    fun PreviewWinningLevelsDisplay_Level5() {
        MaterialTheme {
            WinningLevelsDisplay(
                gameRound = DataSource.game.copy(winningLevel = 12, gameStarted = true),
                levels = DataSource.levels
            )
        }
    }