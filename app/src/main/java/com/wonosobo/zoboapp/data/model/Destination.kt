package com.wonosobo.zoboapp.data.model

import androidx.compose.ui.graphics.Color

data class Destination(
    val id: String,
    val name: String,
    val location: String,
    val fullLocation: String,
    val description: String,
    val logoText: String,
    val image: Int? = null,
    val status: DestinationStatus,
    val operatingHours: String = "Setiap hari, 07.00 - 17.00",
    val ticketPrice: String = "Rp. 15.000",
    val distance: String,
    val weather: WeatherInfo,
    val recommendedTime: String = "Fleksibel",
    val categories: List<String> = listOf("Alam"),
    val facilities: List<Facility>,
    val rating: Float = 4.5f,
    val reviewCount: Int = 80,
    val reviews: List<Review> = emptyList(),
    val relatedDestinations: List<String> = emptyList()
)

data class DestinationStatus(
    val busyStatus: String = "Senggang",
    val openStatus: String = "Buka",
    val distance: String = "500 m",
    val busyColor: Color = Color(0xFFE4FFE7),
    val busyTextColor: Color = Color(0xFF4CAF50),
    val openColor: Color = Color(0xFF07B2C4)
)

data class WeatherInfo(
    val temperature: String = "22°C",
    val condition: String = "Cerah"
)

data class Facility(
    val name: String,
    val iconType: FacilityType
)

enum class FacilityType {
    PARKING, MOSQUE, TOILET, CAMP, ACCOMMODATION, CAFE
}

data class Review(
    val id: String,
    val userName: String,
    val rating: Float,
    val date: String,
    val title: String,
    val content: String,
    val images: List<String> = emptyList(),
    val replyCount: Int = 0,
    val likeCount: Int = 0
)
