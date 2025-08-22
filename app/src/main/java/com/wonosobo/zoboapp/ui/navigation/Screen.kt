package com.mazzampr.githubcompose.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Peta : Screen("peta")
    object Itinerari : Screen("itinerari")
    object Profile : Screen("profile")
    object ListDestinasi : Screen("list_destinasi")
    object Detail : Screen("detail/{id}") {
        fun createRoute(id: String) = "detail/$id"
    }
}
