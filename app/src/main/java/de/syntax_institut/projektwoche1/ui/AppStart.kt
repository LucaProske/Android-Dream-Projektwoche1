package de.syntax_institut.projektwoche1.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.material3.NavigationBarItem
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import de.syntax_institut.projektwoche1.ui.navigation.GameRoute
import de.syntax_institut.projektwoche1.ui.navigation.HomeRoute
import de.syntax_institut.projektwoche1.ui.navigation.TabItem
import de.syntax_institut.projektwoche1.ui.screens.GameStartScreen
import de.syntax_institut.projektwoche1.ui.screens.HomeScreen
import de.syntax_institut.projektwoche1.ui.theme.Projektwoche1Theme


@SuppressLint("RestrictedApi")
@Composable
        /**
         * @param
         */
fun AppStart() {
    val navController = rememberNavController()
    var selectedTab by rememberSaveable { mutableStateOf(TabItem.HOME) }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar(modifier = Modifier.height(100.dp)) {
                TabItem.entries.forEach { tabItem ->
                    NavigationBarItem(
                        selected = selectedTab == tabItem,
                        { selectedTab = tabItem },
                        icon = {
                            Icon(
                                painter = painterResource(tabItem.iconResId),
                                null,
                            )
                        },
                        label = {
                            Text(tabItem.tabTitle)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = selectedTab.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<HomeRoute> {
                HomeScreen()
            }
            composable<GameRoute> {
                GameStartScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppStartPreview() {
    Projektwoche1Theme {
        AppStart()
    }
}
