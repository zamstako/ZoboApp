package com.wonosobo.zoboapp

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mazzampr.githubcompose.ui.navigation.NavigationItem
import com.mazzampr.githubcompose.ui.navigation.Screen
import com.wonosobo.zoboapp.ui.screen.destinasi.DestinasiScreen
import com.wonosobo.zoboapp.ui.screen.detail.DetailScreen
import com.wonosobo.zoboapp.ui.screen.home.HomeScreen
import com.wonosobo.zoboapp.ui.screen.itinerari.ItinerariScreen
import com.wonosobo.zoboapp.ui.screen.peta.PetaScreen
import com.wonosobo.zoboapp.ui.screen.profile.ProfileScreen
import com.wonosobo.zoboapp.ui.theme.Primary
import com.wonosobo.zoboapp.ui.theme.SecondaryColor
import com.wonosobo.zoboapp.ui.theme.ZoboAppTheme
import com.wonosobo.zoboapp.data.repository.ItineraryRepository

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ZoboApp(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            BottomBar(navController)
        },
        modifier = modifier
    ) {innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToDestinasi = {
                        navController.navigate(Screen.ListDestinasi.route)
                    },
                    onDestinationClick = { destinationId ->
                        navController.navigate("detail/$destinationId")
                    }
                )
            }
            composable(Screen.Peta.route) {
                PetaScreen()
            }
            composable(Screen.Itinerari.route) {
                ItinerariScreen(
                    onNavigateToDestinasi = {
                        navController.navigate(Screen.ListDestinasi.route)
                    },
                    onAddToItinerary = { destinationId, date, time, vehicle ->
                        ItineraryRepository.addDestinationToItinerary(
                            destinationId = destinationId,
                            date = date,
                            time = time,
                            vehicle = vehicle
                        )
                    }
                )
            }
            composable(Screen.Profile.route) {
                ProfileScreen()
            }
            composable(Screen.ListDestinasi.route) {
                DestinasiScreen(
                    onBackClick = {
                        navController.navigateUp()
                    },
                    onDestinationClick = { destinationId ->
                        navController.navigate("detail/$destinationId")
                    }
                )
            }
            composable("detail/{destinationId}") { backStackEntry ->
                val destinationId = backStackEntry.arguments?.getString("destinationId") ?: ""
                DetailScreen(
                    destinationId = destinationId,
                    onBackClick = {
                        navController.navigateUp()
                    },
                    onDestinationClick = { relatedDestinationId ->
                        navController.navigate("detail/$relatedDestinationId")
                    },
                    onAddToItinerary = { destId, date, time, vehicle ->
                        ItineraryRepository.addDestinationToItinerary(
                            destinationId = destId,
                            date = date,
                            time = time,
                            vehicle = vehicle
                        )
                        // Navigate back to itinerary screen after adding
                        navController.navigate(Screen.Itinerari.route) {
                            popUpTo(Screen.Itinerari.route) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun BottomBar(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavigationBar(
        modifier = modifier,
        containerColor = Color.White,
        contentColor = Primary,
        tonalElevation = 20.dp
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        val navigationItems = listOf(
            NavigationItem(
                title = "Beranda",
                icon = R.drawable.ic_home,
                screen = Screen.Home
            ),
            NavigationItem(
                title = "Peta",
                icon = R.drawable.ic_maps,
                screen = Screen.Peta
            ),
            NavigationItem(
                title = "Itinerari",
                icon = R.drawable.ic_car,
                screen = Screen.Itinerari
            ),
            NavigationItem(
                title = "Saya",
                icon = R.drawable.ic_profile,
                screen = Screen.Profile
            ),
        )
        navigationItems.map { item ->
            NavigationBarItem(
                colors = NavigationBarItemColors(
                    selectedIconColor = Primary,
                    unselectedIconColor = SecondaryColor,
                    selectedTextColor = Primary,
                    unselectedTextColor = SecondaryColor,
                    selectedIndicatorColor = Color.Transparent,
                    disabledIconColor = Color.LightGray,
                    disabledTextColor = Color.LightGray
                ),
                icon = {
                    Icon(
                        painter = painterResource(id = item.icon),
                        contentDescription = item.title
                    )
                },
                label = { Text(item.title) },
                selected = currentRoute == item.screen.route,
                onClick = {
                    navController.navigate(item.screen.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        restoreState = true
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ZoboAppTheme {
        ZoboApp()
    }
}