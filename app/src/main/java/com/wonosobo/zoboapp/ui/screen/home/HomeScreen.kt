package com.wonosobo.zoboapp.ui.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.wonosobo.zoboapp.R
import com.wonosobo.zoboapp.data.repository.DestinationRepository
import com.wonosobo.zoboapp.ui.components.DestinationCard
import com.wonosobo.zoboapp.ui.screen.home.components.*

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onDestinationClick: (String) -> Unit = {},
    onNavigateToDestinasi: () -> Unit = {}
) {
    // Get featured destinations from global repository
    val featuredDestinations = DestinationRepository.getFeaturedDestinations()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 80.dp)
    ) {
        // Combined Header and Greeting Section with Background
        item {
            HomeHeaderSection(// Using existing drawable
                backgroundImageRes = R.drawable.bg_header,
                userAvatarRes = R.drawable.ic_avatar,
                onNotificationClick = { /* Handle notification click */ },
                onSearchClick = { /* Handle search click */ }
            )
        }

        // Travel Plan Section
        item {
            TravelPlanSection(
                modifier = Modifier.padding(vertical = 16.dp),
                onCreatePlanClick = { /* Handle create plan click */ }
            )
        }

        // Tourist Recommendations Section
        item {
            SectionHeaderWithIcon(
                title = "Rekomendasi Wisata",
                modifier = Modifier.padding(top = 24.dp, bottom = 12.dp),
                onSeeAllClick = {
                    onNavigateToDestinasi()
                }
            )
        }

        item {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(520.dp)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(featuredDestinations) { destination ->
                    DestinationCard(
                        destination = destination,
                        onClick = { dest ->
                            onDestinationClick(dest.id)
                        }
                    )
                }
            }
        }

        // Events This Month Section
        item {
            SectionHeaderWithIcon(
                title = "Event Bulan Ini",
                modifier = Modifier.padding(top = 32.dp, bottom = 16.dp),
                onSeeAllClick = { /* Handle see all events */ }
            )
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                EventData.events.forEach { event ->
                    EventCard(
                        event = event,
                        onClick = { /* Handle event click */ }
                    )
                }
            }
        }

        // Traffic Monitor Section
        item {
            SectionHeaderWithIcon(
                title = "Pantau Kondisi Lalu Lintas",
                modifier = Modifier.padding(top = 32.dp, bottom = 16.dp),
                icon = Icons.Default.Warning,
                showArrow = false
            )
        }

        item {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp)
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(TrafficData.locations) { location ->
                    TrafficMonitorCard(
                        location = location,
                        onViewCCTVClick = { /* Handle CCTV view click */ }
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    Surface {
        HomeScreen(
            onDestinationClick = { /* Handle destination click */ },
            onNavigateToDestinasi = { /* Handle navigate to destinasi */ }
        )
    }
}
