package de.syntax_institut.projektwoche1.ui.screens



import android.annotation.SuppressLint
import android.media.MediaPlayer
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import de.syntax_institut.projektwoche1.R
import de.syntax_institut.projektwoche1.ui.components.Background
import de.syntax_institut.projektwoche1.ui.theme.Projektwoche1Theme
import de.syntax_institut.projektwoche1.ui.theme.backgroundSplashColor
import kotlinx.coroutines.delay

@SuppressLint("RememberReturnType")
@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
) {
    val alpha = remember { Animatable(0f) }
    val context = LocalContext.current
    val mediaPlayer = remember {
        MediaPlayer.create(context, R.raw.to_cheer_sound)
    }


    LaunchedEffect(Unit) {
        mediaPlayer.start()
        delay(6000L)
        mediaPlayer.stop()
        mediaPlayer.release()

    }

    LaunchedEffect(Unit) {
        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 3000,
                delayMillis = 3000,
                easing = LinearEasing
            )
        )
    }

    Box(
        modifier.fillMaxSize(),
//            .background(backgroundSplashColor),
        contentAlignment = Alignment.Center,
        ) {
        Background()
        Image(
            painter = painterResource(id = R.drawable.logo_wwmfa),
            contentDescription = "Logo"
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SplashScreenPreview() {
    Projektwoche1Theme {
        SplashScreen()
    }
    }
