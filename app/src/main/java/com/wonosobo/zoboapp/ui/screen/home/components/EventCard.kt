package com.wonosobo.zoboapp.ui.screen.home.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wonosobo.zoboapp.R

data class EventItem(
    val id: Int,
    val dayDate: String,
    val title: String,
    val location: String,
    val imageRes: Int? = null
)

@Composable
fun EventCard(
    event: EventItem,
    modifier: Modifier = Modifier,
    onClick: (EventItem) -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick(event) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Date Section
        Column(
            modifier = Modifier.width(60.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = event.dayDate.take(3), // e.g., "Sab"
                fontSize = 16.sp,
                color = Color.Gray
            )
            Text(
                text = event.dayDate.drop(4), // e.g., "14"
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Event Details Card
        Card(
            modifier = Modifier
                .weight(1f)
                .height(100.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                // Background Image
                event.imageRes?.let {
                    Image(
                        painter = painterResource(id = it),
                        contentDescription = event.title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } ?: Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.DarkGray) // Placeholder for no image
                )

                // Gradient Overlay for text readability
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f)),
                                startY = 100f
                            )
                        )
                )

                // Content Section
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.Bottom
                ) {
                    Text(
                        text = event.title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        maxLines = 2
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Location",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = event.location,
                            fontSize = 14.sp,
                            color = Color.White,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

// Sample Events Data
object EventData {
    val events = listOf(
        EventItem(
            id = 1,
            dayDate = "Sab 14",
            title = "Wonosobo Night Fashion Carnival",
            imageRes = R.drawable.event_1,
            location = "Alun-Alun kota Wonosobo"
        ),
        EventItem(
            id = 2,
            imageRes = R.drawable.event_2,
            dayDate = "Min 15",
            title = "Sari Setyo Budoyo",
            location = "Mudal, Mojotengah"
        ),
        EventItem(
            id = 3,
            imageRes = R.drawable.event_3,
            dayDate = "Min 22",
            title = "Wahyu Rukun Budoyo",
            location = "Wonosari, Kalikajar"
        )
    )
}
