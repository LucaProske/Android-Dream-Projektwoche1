package de.syntax_institut.projektwoche1.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.projektwoche1.R
import de.syntax_institut.projektwoche1.ui.components.Background
import de.syntax_institut.projektwoche1.ui.components.GameRules


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
) {


    Box(modifier = Modifier.fillMaxSize()) {
        Background()
        Column(
            modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,

            ) {
            Spacer(modifier.height(25.dp))
            Text(
                "Herzlich Willkommen!\n" +
                        "bei\n" +
                        "Wer wird Millionär\n" +
                        "für Arme",
                fontSize = 35.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                fontFamily = FontFamily.Cursive,
                textAlign = TextAlign.Center
  //              textDecoration = TextDecoration.Underline

            )
            Spacer(modifier.height(25.dp))
//            Image(
//                painter = painterResource(id = R.drawable.logo_wwmfa),
//                contentDescription = "Logo", modifier
//                    .padding(8.dp)
//                    .size(100.dp)
//
//            )
            GameRules(modifier)
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    HomeScreen()

}


