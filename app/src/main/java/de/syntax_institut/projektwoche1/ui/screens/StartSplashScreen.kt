package de.syntax_institut.projektwoche1.ui.screens


import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import de.syntax_institut.projektwoche1.ui.AppStart
import kotlinx.coroutines.delay

@Composable
fun StartSplashScreen(modifier: Modifier=Modifier) {
    var showSplash by remember { mutableStateOf(true) }


    if (showSplash) {
        SplashScreen()

        LaunchedEffect(Unit) {
            delay(3000)
            showSplash = false
        }
    } else {
       AppStart()
    }
}


@Preview(showBackground = true)
@Composable
private fun StartSplashScreenPreview() {
    // Use Theme here
    StartSplashScreen()
}