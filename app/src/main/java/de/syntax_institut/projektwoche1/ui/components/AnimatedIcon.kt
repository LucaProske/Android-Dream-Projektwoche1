package de.syntax_institut.projektwoche1.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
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

    Image(
        painter = painterResource(id = iconResId),
        contentDescription = contentDescription,
        modifier = Modifier
            .padding(padding)
            .size(size)
            .graphicsLayer {
                rotationZ = rotationAngle
            }
            .background(backgroundColor, shape = CircleShape)
            .clickable {
                if (enableAnimation) {
                    isToggled = !isToggled
                }
                onClick?.invoke()
            }
    )
}

@Preview(showBackground = true)
@Composable
private fun AnimatedIconPreview() {
    // Use Theme here
    AnimatedIcon(
        iconResId = R.drawable.outline_groups_2_24,
        size = 48.dp,
        contentDescription = "Gruppe",
        padding = 13.dp,
        startColor = Color.Green,
        endColor = Color.Red,
        enableAnimation = true,
        onClick = { println("Icon geklickt") }
    )
}
