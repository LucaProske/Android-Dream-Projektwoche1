package de.syntax_institut.projektwoche1.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import de.syntax_institut.projektwoche1.R
import de.syntax_institut.projektwoche1.ui.theme.finishTitleColor
import de.syntax_institut.projektwoche1.ui.viewmodels.GameViewModel
import kotlinx.coroutines.delay

@Composable
fun GameLoser(
    modifier: Modifier = Modifier,
    gameViewModel: GameViewModel = viewModel(),
) {
    var rotation by remember { mutableFloatStateOf(0f) }


    LaunchedEffect(Unit) {
        while (true) {
            delay(16)
            rotation += 2f
        }
    }


    Box(
        modifier.fillMaxSize()
    ) {
        Background()


        Column(
            modifier = modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround

        ) {


            Text(
                text = "GAME OVER",
                fontSize = 40.sp,
                color = Color.Red,
                fontWeight = FontWeight.ExtraBold
            )


            Image(
                painter = painterResource(id = R.drawable.game_looser),
                contentDescription = "game winner", modifier
                    .fillMaxWidth()
                    .graphicsLayer {
                        rotationY = rotation
                    }
            )

            Text(
                text = "Gib nicht auf,\n versuchs nochmal!",
                fontSize = 25.sp,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            IconButton(
                onClick = { gameViewModel.resetGame() },

                modifier
                    .background(finishTitleColor, shape = RoundedCornerShape(360.dp))
                    .size(70.dp)
                    .border(
                        2.dp, Color.Black, RoundedCornerShape(360.dp),
                        )
            ) {
                Icon(
                    modifier = modifier.size(50.dp),
                    painter = painterResource(R.drawable.rotate),
                    contentDescription = "restart", tint = Color.Black,
                )
            }

        }
    }

}

@Preview(showBackground = true)
@Composable
private fun GameloserPreview() {
    // Use Theme here
    GameLoser()
}