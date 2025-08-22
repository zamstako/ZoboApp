package com.wonosobo.zoboapp.ui.screen.detail.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wonosobo.zoboapp.data.model.Destination
import com.wonosobo.zoboapp.ui.components.DestinationCard

@Composable
fun RecommendationsSection(
    relatedDestinations: List<Destination>,
    modifier: Modifier = Modifier,
    onDestinationClick: (Destination) -> Unit = {}
) {
    Column(
        modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = "Rekomendasi Lainnya",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxWidth()
                .height(420.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(relatedDestinations.take(3)) { destination ->
                DestinationCard(
                    destination = destination,
                    onClick = onDestinationClick
                )
            }
        }
    }
}
