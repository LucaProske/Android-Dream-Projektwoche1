package de.syntax_institut.projektwoche1.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.projektwoche1.R

@Composable
fun PhoneJokerDispla(modifier: Modifier = Modifier, phoneJokerHint: String) {
    Card(
        modifier = modifier
            .fillMaxWidth(),
//                  .padding(horizontal = 16.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF000080).copy(alpha = 0.6f)),
        border = BorderStroke(2.dp, Color(0xFFFFA500).copy(alpha = 0.4f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.outline_call_24),
                contentDescription = "Publikum",
                modifier = Modifier
                    .padding(8.dp)
                    .size(24.dp)
                    .align(Alignment.TopStart)
            )
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
//                Text(
//                    text = "Telefonjoker",
//                    color = Color.Black,
//                    fontSize = 12.sp,
//                    fontWeight = FontWeight.Bold
//                )
                Text(
                    text = phoneJokerHint,
                    color = Color(0xFFFFFFFF).copy(alpha = 0.8f),
                    fontSize = 10.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PhoneJokerDisplaPreview() {
    // Use Theme here
    PhoneJokerDispla(
        phoneJokerHint = "Experte sagt: 'Ich glaube, es ist Antwort B.'",
        modifier = Modifier
            .width(300.dp)
            .height(125.dp)
    )
}
