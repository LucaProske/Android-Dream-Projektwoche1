package de.syntax_institut.projektwoche1.ui.components.NurFuerMich

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.syntax_institut.projektwoche1.R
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

// Alternative 1

// modifier: Modifier = Modifier) {
//    Box(
//        modifier = modifier
//            .fillMaxSize()
//            .background(Color(0xFF0085C3))
//    )
//}

// Alternative 2
//fun BackgroundBlue(
// ) {
//    Box(
//    modifier = Modifier.
//    fillMaxSize()
//    ) {
//        Image(
//            painter = painterResource(id = R.drawable.backgroundfoto),
//            contentDescription = "Hintergrundbild",
//            modifier = Modifier.fillMaxSize().blur(13.dp).alpha(.8f),
//            contentScale = ContentScale.Crop,
//            colorFilter = ColorFilter.tint(backgroundBlue, BlendMode.Multiply)
//        )
//    }
//}

@Preview(showBackground = true)
@Composable
private fun TintedBackgroundPreview() {
    // Use Theme here
    TintedBackground()
}
