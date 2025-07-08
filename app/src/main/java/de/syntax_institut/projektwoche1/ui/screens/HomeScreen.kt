package de.syntax_institut.projektwoche1.ui.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.syntax_institut.projektwoche1.R
import de.syntax_institut.projektwoche1.ui.theme.Projektwoche1Theme
import de.syntax_institut.projektwoche1.ui.theme.titleStartColor


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

        Column(

            modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_wwmfa),
                contentDescription = "Logo", modifier
                    .padding(8.dp)
                    .size(100.dp)

            )

            Text(
                "Herzlich Willkommen! ",
                fontSize = 35.sp,
                fontWeight = FontWeight.SemiBold,
                color = titleStartColor,
                fontFamily = FontFamily.Cursive,
                textDecoration = TextDecoration.Underline

            )

        }


    }
}


@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    Projektwoche1Theme {
        HomeScreen()

    }
}