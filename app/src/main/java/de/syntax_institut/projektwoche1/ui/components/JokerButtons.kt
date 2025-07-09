package de.syntax_institut.projektwoche1.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.syntax_institut.projektwoche1.ui.theme.Projektwoche1Theme

@Composable
fun JokerButtons(
    joker5050Available: Boolean,
    jokerAudienceAvailable: Boolean,
    jokerPhoneAvailable: Boolean,
    onUseJoker: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(8.dp)) {
        Button(onClick = { onUseJoker("50:50") }, enabled = joker5050Available) {
            Text("50:50")
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { onUseJoker("Audience") }, enabled = jokerAudienceAvailable) {
            Text("Publikum")
        }
        Spacer(Modifier.height(8.dp))
        Button(onClick = { onUseJoker("Phone") }, enabled = jokerPhoneAvailable) {
            Text("Telefon")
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