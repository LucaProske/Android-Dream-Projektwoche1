package de.syntax_institut.projektwoche1.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import de.syntax_institut.projektwoche1.ui.components.GameLoser
import de.syntax_institut.projektwoche1.ui.components.GameWinner

@Composable
fun FinishedQuizScreen(
    modifier: Modifier = Modifier
) {
    var isWinner by remember { mutableStateOf(true) }


    if (isWinner) {
        GameWinner()


    } else {
        GameLoser()

    }


}

@Preview(showBackground = true)
@Composable
private fun FinishedQuizScreenPreview() {
    // Use Theme here
    FinishedQuizScreen()
}
