package com.wonosobo.zoboapp.ui.screen.detail.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wonosobo.zoboapp.data.model.Destination
import com.wonosobo.zoboapp.data.model.Facility
import com.wonosobo.zoboapp.data.model.FacilityType
import com.wonosobo.zoboapp.ui.theme.Primary

@Composable
fun DestinationDescription(
    description: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = description,
        fontSize = 14.sp,
        color = Color.Gray,
        lineHeight = 20.sp,
        modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

@Composable
fun CategorySection(
    categories: List<String>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = "Kategori Wisata",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { category ->
                CategoryChip(
                    text = category,
                    icon = if (category == "Alam") Icons.Default.LocationOn else Icons.Default.Build
                )
            }
        }
    }
}

@Composable
private fun CategoryChip(
    text: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Primary.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = text,
                tint = Primary,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = text,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = Primary
            )
        }
    }
}

@Composable
fun InformationGrid(
    destination: Destination,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Left Column
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InfoItem(
                    icon = Icons.Default.Notifications,
                    title = "Jam Operasional",
                    content = destination.operatingHours
                )

                InfoItem(
                    icon = Icons.Default.Notifications,
                    title = "Harga Tiket",
                    content = destination.ticketPrice
                )

                FacilitiesSection(
                    title = "Fasilitas",
                    facilities = destination.facilities.take(4)
                )
            }

            // Right Column
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                InfoItem(
                    icon = Icons.Default.DateRange,
                    title = "Cuaca Saat ini",
                    content = "${destination.weather.temperature} ${destination.weather.condition}"
                )

                InfoItem(
                    icon = Icons.Default.Person,
                    title = "Waktu Disarankan",
                    content = destination.recommendedTime
                )

                FacilitiesSection(
                    title = "Fasilitas Lainnya",
                    facilities = destination.facilities.drop(4)
                )
            }
        }
    }
}

@Composable
private fun InfoItem(
    icon: ImageVector,
    title: String,
    content: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = Primary,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
        }

        Text(
            text = content,
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.padding(start = 28.dp, top = 4.dp)
        )
    }
}

@Composable
private fun FacilitiesSection(
    title: String,
    facilities: List<Facility>,
    modifier: Modifier = Modifier
) {
    if (facilities.isNotEmpty()) {
        Column(modifier = modifier) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            facilities.forEach { facility ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(vertical = 2.dp)
                ) {
                    Icon(
                        imageVector = getFacilityIcon(facility.iconType),
                        contentDescription = facility.name,
                        tint = Color.Gray,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = facility.name,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}

private fun getFacilityIcon(type: FacilityType): ImageVector {
    return when (type) {
        FacilityType.PARKING -> Icons.Default.Place
        FacilityType.MOSQUE -> Icons.Default.Place
        FacilityType.TOILET -> Icons.Default.Place
        FacilityType.CAMP -> Icons.Default.Place
        FacilityType.ACCOMMODATION -> Icons.Default.Place
        FacilityType.CAFE -> Icons.Default.Place
    }
}
