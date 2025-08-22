package com.wonosobo.zoboapp.ui.screen.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wonosobo.zoboapp.data.repository.DestinationRepository
import com.wonosobo.zoboapp.ui.components.DestinationCard
import com.wonosobo.zoboapp.ui.components.dialog.DateTimePickerBottomSheet
import com.wonosobo.zoboapp.ui.screen.detail.components.*
import com.wonosobo.zoboapp.ui.theme.Primary
import java.time.LocalDate
import java.time.LocalTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    destinationId: String,
    onBackClick: () -> Unit,
    onDestinationClick: (String) -> Unit = {},
    onAddToItinerary: (String, LocalDate, LocalTime, String) -> Unit = { _, _, _, _ -> },
    modifier: Modifier = Modifier
) {
    var showDateTimeDialog by remember { mutableStateOf(false) }

    // Get destination from global repository
    val destination = DestinationRepository.getDestinationById(destinationId)

    if (destination == null) {
        // Error state
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            Text(
                text = "Destinasi tidak ditemukan",
                color = Color.Gray
            )
        }
        return
    }

    // Get related destinations from global repository
    val relatedDestinations = DestinationRepository.getRelatedDestinations(destination.relatedDestinations)

    Scaffold(
        topBar = {
            DetailTopBar(onBackClick = onBackClick)
        },
        bottomBar = {
            // Travel Plan Button
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(containerColor = Primary),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Button(
                    onClick = { showDateTimeDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Primary),
                    contentPadding = PaddingValues(vertical = 16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add to plan",
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Rencana Perjalanan",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            // Destination Header
            item {
                DestinationHeader(
                    destination = destination,
                    onFavoriteClick = { /* Handle favorite click */ }
                )
            }

            // Image Section with Status
            item {
                DestinationImageSection(
                    destination = destination,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            // Description
            item {
                DestinationDescription(
                    description = destination.description,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            // Category Section
            item {
                CategorySection(
                    categories = destination.categories,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            // Information Grid
            item {
                InformationGrid(
                    destination = destination,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            // Map Section
            item {
                MapSection(
                    modifier = Modifier.padding(vertical = 8.dp),
                    onOpenMapClick = { /* Handle open map click */ }
                )
            }

            // Reviews Section
            item {
                ReviewsSection(
                    destination = destination,
                    modifier = Modifier.padding(vertical = 8.dp),
                    onSeeAllClick = { /* Handle see all reviews */ },
                    onCreateReviewClick = { /* Handle create review */ }
                )
            }

            // Recommendations Section
            item {
                RecommendationsSection(
                    relatedDestinations = relatedDestinations,
                    modifier = Modifier.padding(vertical = 8.dp),
                    onDestinationClick = { dest ->
                        onDestinationClick(dest.id)
                    }
                )
            }
        }
    }

    // Date Time Picker Dialog
    if (showDateTimeDialog) {
        DateTimePickerBottomSheet(
            onDismiss = { showDateTimeDialog = false },
            onContinue = { date, time, vehicle ->
                onAddToItinerary(destinationId, date, time, vehicle)
                showDateTimeDialog = false
            }
        )
    }
}

@Preview
@Composable
private fun DetailScreenPreview() {
    Surface {
        DetailScreen(
            destinationId = "1",
            onBackClick = { /* Handle back click */ },
            onDestinationClick = { /* Handle destination click */ },
            modifier = Modifier.fillMaxSize()
        )
    }
}
