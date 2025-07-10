package de.syntax_institut.projektwoche1.ui.components


import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.projektwoche1.R
import de.syntax_institut.projektwoche1.ui.theme.Projektwoche1Theme
import de.syntax_institut.projektwoche1.ui.theme.backgroundSplashColor
import de.syntax_institut.projektwoche1.ui.theme.titleStartColor


@Composable
fun GameRules(
    modifier: Modifier = Modifier,
) {

    val scrollState = rememberScrollState()
    Column(
        modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier.height(5.dp))

        Row {
//            Image(
//                painter = painterResource(id = R.drawable.eurocoin),
//                contentDescription = "Logo", modifier
//                    .size(50.dp)
//            )
            Text(
                "Spielregeln",
                fontSize = 30.sp,
                fontWeight = FontWeight.SemiBold,
//                color = Color.Blue,
//                fontFamily = FontFamily.Cursive,
            )
//            Image(
//                painter = painterResource(id = R.drawable.eurocoin),
//                contentDescription = "Logo", modifier
//                    .size(35.dp)
//            )
        }
        Spacer(modifier.height(10.dp))
//        Text(
//            "\uD83D\uDCDC",
//            fontSize = 50.sp,
//            fontWeight = FontWeight.SemiBold,
//            color = backgroundSplashColor,
//            fontFamily = FontFamily.Serif,
//        )
//        Spacer(modifier.height(50.dp))
        Card(
            modifier
                .height(480.dp)
                .fillMaxWidth()
                .padding(8.dp)
                .border(2.dp, titleStartColor, RoundedCornerShape(20.dp))
                .clip(RoundedCornerShape(20.dp))
                .background
                    (Color.LightGray)

        )


        {
            Column(
                modifier
                    .padding(8.dp)
                    .verticalScroll(state = scrollState)
            ) {

                Row(
                    modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Ziel des Spiels",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = backgroundSplashColor,
                        fontFamily = FontFamily.Serif,
                        textAlign = TextAlign.Center
                    )
                }


                Text(
                    "Um den Millionengewinn abzusahnen, musst Du alle 15 Fragen richtig beantworten! Bei jeder richtigen Antwort verdoppelt sich der mögliche Gewinn.\n",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    fontFamily = FontFamily.Serif,

                    )

                Row(
                    modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Fragen und Antworten",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = backgroundSplashColor,
                        fontFamily = FontFamily.Serif,
                        textAlign = TextAlign.Center
                    )
                }
                Text(
                    "Jede Frage hat vier mögliche Antworten. Wähle davon die Antwort, die du für richtig hältst. Mit dem Absenden Deiner Antwort legst Du Dich fest.\n",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    fontFamily = FontFamily.Serif,
                )
                Row(
                    modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Joker als Hilfe",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = backgroundSplashColor,
                        fontFamily = FontFamily.Serif,
                        textAlign = TextAlign.Center
                    )
                }
                Text(
                    "Du hast verschiedene Joker, die Du bei schweren Fragen einsetzen kannst:\n",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    fontFamily = FontFamily.Serif,
                )
                Text(
                    "\uD83C\uDFAD   50:50-Joker - Zwei Antworten bleiben übrig.\n" +
                            "\uD83D\uDC65   Publikums-Joker - Das Publikum stimmt ab.\n" +
                            "\uD83D\uDCDE   Telefon-Joker - Dir wird ein Tipp gegeben!\n",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    fontFamily = FontFamily.Serif,
                )

                Row(
                    modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Spielende",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = backgroundSplashColor,
                        fontFamily = FontFamily.Serif,
                        textAlign = TextAlign.Center
                    )
                }


                Text(
                    "Du hast das Spiel gewonnen, wenn du alle Fragen richtig beantwortet hast. Es endet vorzeitig, sobald du eine Frage falsch beantwortest.\n",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    fontFamily = FontFamily.Serif,

                    )

                Row(
                    modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        "Gewinn:",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = backgroundSplashColor,
                        fontFamily = FontFamily.Serif,
                        textAlign = TextAlign.Justify
                    )
                }


                Text(
                    "Der Hauptpreis beträgt 1.000.000 ฿! Im Gewinnfall wird Dir der Betrag für 5 Jahre in Melania Coin angelegt.\n",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    fontFamily = FontFamily.Serif,

                    )


            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun GameRulesPreview() {
    Projektwoche1Theme {
        GameRules()
    }
}
