package de.syntax_institut.projektwoche1.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.projektwoche1.R
import de.syntax_institut.projektwoche1.ui.theme.Projektwoche1Theme

@Composable
fun JokerButtons(
    joker5050Available: Boolean,
    jokerAudienceAvailable: Boolean,
    jokerPhoneAvailable: Boolean,
    onUseJoker: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val jokerButtonWidth = 80.dp
    val jokerButtonHeight = 46.dp
    val jokerCornerRadius = 23.dp
    val jokerIconSize = 30.dp

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        JokerButton(
            text = "50:50",
            contentDescription = "50:50 Joker",
            isAvailable = joker5050Available,
            onClick = { onUseJoker("50:50") },
            buttonWidth = jokerButtonWidth,
            buttonHeight = jokerButtonHeight,
            cornerRadius = jokerCornerRadius,
            iconSize = jokerIconSize
        )

        JokerButton(
            imageRes = R.drawable.outline_groups_2_24,
            contentDescription = "Publikum Joker",
            isAvailable = jokerAudienceAvailable,
            onClick = { onUseJoker("Audience") },
            buttonWidth = jokerButtonWidth,
            buttonHeight = jokerButtonHeight,
            cornerRadius = jokerCornerRadius,
            iconSize = jokerIconSize
        )

        JokerButton(
            imageRes = R.drawable.outline_call_24,
            contentDescription = "Telefon Joker",
            isAvailable = jokerPhoneAvailable,
            onClick = { onUseJoker("Phone") },
            buttonWidth = jokerButtonWidth,
            buttonHeight = jokerButtonHeight,
            cornerRadius = jokerCornerRadius,
            iconSize = jokerIconSize
        )
    }
}

@Composable
private fun JokerButton(
    imageRes: Int? = null,
    text: String? = null,
    contentDescription: String,
    isAvailable: Boolean,
    onClick: () -> Unit,
    buttonWidth: Dp,
    buttonHeight: Dp,
    cornerRadius: Dp,
    iconSize: Dp
) {
    val buttonShape = RoundedCornerShape(cornerRadius)
    Box(
        modifier = Modifier
            .width(buttonWidth)
            .height(buttonHeight)
            .clip(buttonShape)
            .background(
                if (isAvailable) Color(0xFF000080).copy(alpha = 0.7f) else Color.Gray.copy(
                    alpha = 0.6f
                )
            )
            .border(
                2.dp,
                if (isAvailable) Color(0xFFFFA500) else Color(0xFFFFA500).copy(alpha = 0.7f),
                buttonShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = onClick,
            enabled = isAvailable,
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                if (imageRes != null) {
                    Image(
                        painter = painterResource(id = imageRes),
                        contentDescription = contentDescription,
                        contentScale = ContentScale.Fit,
                        colorFilter = ColorFilter.tint(Color.White),
                        modifier = Modifier.size(iconSize)
                    )
                } else if (text != null) {
                    Text(
                        text = text,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }

        if (!isAvailable) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF000080).copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "X",
                    fontSize = 45.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.Red.copy(alpha = 0.7f)
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun JokerButtonPreview() {
    Projektwoche1Theme {
        JokerButtons(
            joker5050Available = true,
            jokerAudienceAvailable = true,
            jokerPhoneAvailable = true,
            onUseJoker = { jokerType -> println("$jokerType Joker geklickt (Preview)") }
        )

    }
}
