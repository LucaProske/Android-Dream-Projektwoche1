package de.syntax_institut.projektwoche1.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.syntax_institut.projektwoche1.R
import de.syntax_institut.projektwoche1.ui.components.NurFuerMich.TintedBackground
import de.syntax_institut.projektwoche1.ui.theme.backgroundBlue

@Composable
fun Background(
 ) {
    Box(
    modifier = Modifier.
    fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.backgroundfoto),
            contentDescription = "Hintergrundbild",
            modifier = Modifier.fillMaxSize().blur(13.dp).alpha(.8f),
            contentScale = ContentScale.Crop,
            colorFilter = ColorFilter.tint(backgroundBlue, BlendMode.Multiply)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun BackgroundPreview() {
    Background()
}
