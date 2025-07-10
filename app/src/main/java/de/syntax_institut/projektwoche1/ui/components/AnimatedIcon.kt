package de.syntax_institut.projektwoche1.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import de.syntax_institut.projektwoche1.R

@Composable
fun AnimatedIcon(
    @DrawableRes iconResId: Int,
    size: Dp,
    contentDescription: String? = null,
    padding: Dp = 0.dp,
    startColor: Color = Color.Green,
    endColor: Color = Color.Red,
    enableAnimation: Boolean = true,
    onClick: (() -> Unit)? = null
) {
    var isToggled by remember { mutableStateOf(false) }

    val rotationAngle by animateFloatAsState(
        targetValue = if (enableAnimation && isToggled) 360f else 0f,
        label = "rotation"
    )

    val backgroundColor by animateColorAsState(
        targetValue = if (enableAnimation && isToggled) endColor else startColor,
        label = "color"
    )
    Box(
        //   Image(
        //       painter = painterResource(id = iconResId),
        //       contentDescription = contentDescription,
        modifier = Modifier
            .padding(padding)
            .size(size)
            .clip(CircleShape)
            .background(backgroundColor)
            .graphicsLayer {
                rotationZ = rotationAngle
            }
            //           .background(backgroundColor, shape = CircleShape)
            .clickable {
                if (enableAnimation) {
                    isToggled = !isToggled
                }
                onClick?.invoke()
            },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = iconResId),
            contentDescription = contentDescription,
            modifier = Modifier.fillMaxSize(0.7f)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AnimatedIconPreview() {
    // Use Theme here
    AnimatedIcon(
        iconResId = R.drawable.outline_groups_2_24,
        size = 64.dp,
        contentDescription = "Gruppe",
        padding = 13.dp,
        startColor = Color.Green,
        endColor = Color.Red,
        enableAnimation = true,
        onClick = { println("Icon geklickt") }
    )
}

@Preview(showBackground = true)
@Composable
private fun AnimatedIconPreviewGallery() {
    Column(
        modifier = Modifier
 //           .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Größe: 64dp, mit Animation")
        AnimatedIcon(
            iconResId = R.drawable.outline_groups_2_24,
            size = 64.dp,
            contentDescription = "Gruppe",
            padding = 4.dp,
            startColor = Color.Green,
            endColor = Color.Red,
            enableAnimation = true
        )

        Text("Größe: 48dp, ohne Animation")
        AnimatedIcon(
            iconResId = R.drawable.outline_groups_2_24,
            size = 48.dp,
            contentDescription = "Gruppe",
            padding = 4.dp,
            startColor = Color.Gray,
            endColor = Color.Blue,
            enableAnimation = false
        )

        Text("Größe: 80dp, pink → violett")
        AnimatedIcon(
            iconResId = R.drawable.outline_groups_2_24,
            size = 80.dp,
            contentDescription = "Gruppe",
            padding = 8.dp,
            startColor = Color(0xFFFFC0CB), // Pink
            endColor = Color(0xFF8A2BE2),   // Violet
            enableAnimation = true
        )
    }
}