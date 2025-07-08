package de.syntax_institut.projektwoche1.ui.screens

import de.syntax_institut.projektwoche1.R
import de.syntax_institut.projektwoche1.ui.theme.Projektwoche1Theme
import de.syntax_institut.projektwoche1.ui.theme.backgroundSplashColor
import android.annotation.SuppressLint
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview



@SuppressLint("RememberReturnType")
@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
) {
    val alpha = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 10000,
                delayMillis = 5000,
                easing = LinearEasing
            )
        )
    }
    Box(
        modifier.fillMaxSize()
            .background(backgroundSplashColor),
        contentAlignment = Alignment.Center,

        ) {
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