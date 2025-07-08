package de.syntax_institut.projektwoche1.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.syntax_institut.projektwoche1.ui.theme.backgroundBlue

@Composable
fun TintedBackground(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundBlue)
    )
}

@Preview(showBackground = true)
@Composable
private fun TintedBackgroundPreview() {
    // Use Theme here
    TintedBackground()
}
