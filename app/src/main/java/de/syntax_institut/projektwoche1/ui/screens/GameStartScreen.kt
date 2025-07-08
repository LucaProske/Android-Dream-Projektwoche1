package de.syntax_institut.projektwoche1.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import de.syntax_institut.projektwoche1.data.DataSource
import de.syntax_institut.projektwoche1.ui.components.BackgroundForAll
import de.syntax_institut.projektwoche1.ui.components.Background
import de.syntax_institut.projektwoche1.ui.components.NurFuerMich.TintedBackground
import de.syntax_institut.projektwoche1.ui.components.WinningLevelsDisplay
import de.syntax_institut.projektwoche1.ui.viewmodels.GameViewModel

@Composable
fun GameStartScreen(
    modifier: Modifier = Modifier,
    gameViewModel: GameViewModel = viewModel()
) {
    val gameRound = gameViewModel.gameRound.observeAsState(DataSource.game).value
    val levels = gameViewModel.levels

    Box(modifier = Modifier.fillMaxSize()) {
        Background()

        WinningLevelsDisplay(
            gameRound = DataSource.game.copy(winningLevel = 12, gameStarted = true),
            levels = DataSource.levels
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun GameStartScreenPreview() {
    // Use Theme here
    GameStartScreen()
}
