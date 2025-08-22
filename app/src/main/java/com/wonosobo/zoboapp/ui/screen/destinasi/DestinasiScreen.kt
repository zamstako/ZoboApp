package com.wonosobo.zoboapp.ui.screen.destinasi

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wonosobo.zoboapp.data.repository.DestinationRepository
import com.wonosobo.zoboapp.ui.components.DestinationCard
import com.wonosobo.zoboapp.ui.screen.destinasi.components.FilterSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DestinasiScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
    onDestinationClick: (String) -> Unit = {}
) {
    // Get data from repository
    val recommendedDestinations = DestinationRepository.getRecommendedDestinations()
    val otherDestinations = DestinationRepository.getOtherDestinations()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Destinasi Wisata",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Color.Black,
                    navigationIconContentColor = Color.Black
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            // Filter Section
            item {
                FilterSection(
                    modifier = Modifier.padding(vertical = 8.dp),
                    onDistanceFilterClick = { /* Handle distance filter */ },
                    onPriceFilterClick = { /* Handle price filter */ },
                    onFilterClick = { /* Handle general filter */ }
                )
            }

            // Rekomendasi Section
            item {
                Text(
                    text = "Rekomendasi",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
                )
            }

            item {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(420.dp)
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(recommendedDestinations) { destination ->
                        DestinationCard(
                            destination = destination,
                            onClick = { dest ->
                                onDestinationClick(dest.id)
                            }
                        )
                    }
                }
            }

            // Lainnya Section
            item {
                Text(
                    text = "Lainnya",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
                )
            }

            item {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(840.dp) // Adjusted height for 8 items (4 rows)
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(otherDestinations) { destination ->
                        DestinationCard(
                            destination = destination,
                            onClick = { dest ->
                                onDestinationClick(dest.id)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun DestinasiScreenPreview() {
    DestinasiScreen(
        onBackClick = { /* Handle back click */ },
        onDestinationClick = { destinationId ->
            // Handle destination click
        }
    )
}