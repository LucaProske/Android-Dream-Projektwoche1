package de.syntax_institut.projektwoche1.ui.navigation

import de.syntax_institut.projektwoche1.R


enum class TabItem(
    val route: Any,
    val tabTitle: String,
    val iconResId: Int
    ) {
    HOME(
        HomeRoute,
        "Home",
        R.drawable.outline_home_24
        ),
    GAME(
        GameRoute,
        "Game",
        R.drawable.outline_quiz_24
    ),


}