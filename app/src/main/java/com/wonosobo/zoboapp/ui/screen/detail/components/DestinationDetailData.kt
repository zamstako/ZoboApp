package com.wonosobo.zoboapp.ui.screen.detail.components

import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*

data class DestinationDetail(
    val id: String,
    val name: String,
    val location: String,
    val fullLocation: String,
    val description: String,
    val logoText: String,
    val imageUrls: List<String> = emptyList(), // For image carousel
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
    val relatedDestinations: List<String> = emptyList() // IDs of related destinations
)

data class DestinationStatus(
    val busyStatus: String = "Senggang",
    val openStatus: String = "Buka",
    val distance: String = "500 m",
    val busyColor: Color = Color(0xFF4CAF50),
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

// Enhanced data with detail information
object EnhancedDestinationData {
    val destinations = listOf(
        DestinationDetail(
            id = "1",
            name = "Kahyangan Skyline",
            location = "Garung, Wonosobo",
            fullLocation = "Tlaga, Garung, Wonosobo",
            description = "Kahyangan Skyline adalah tempat yang cocok untuk menikmati keindahan alam dari ketinggian.",
            logoText = "KS",
            distance = "500 m",
            status = DestinationStatus(
                busyStatus = "Senggang",
                openStatus = "Buka",
                distance = "500 m"
            ),
            weather = WeatherInfo("22°C", "Cerah"),
            categories = listOf("Alam", "Buatan"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Mushola", FacilityType.MOSQUE),
                Facility("Toilet", FacilityType.TOILET),
                Facility("Camp", FacilityType.CAMP),
                Facility("Penginapan", FacilityType.ACCOMMODATION),
                Facility("Kafe", FacilityType.CAFE)
            ),
            rating = 4.5f,
            reviewCount = 80,
            reviews = listOf(
                Review(
                    id = "1",
                    userName = "Ciara",
                    rating = 4.0f,
                    date = "11 Jun 2025",
                    title = "Pemandangan telaga menjer dari Skyline emang bagus banget",
                    content = "Bisa keliatak sunrise yang cantik juga dari sini. Dengan latar belakang bukit yang menghijau, pejalan dan pengunjung dapat tetap betah berlama-lama selengkapnya",
                    replyCount = 1,
                    likeCount = 2
                )
            ),
            relatedDestinations = listOf("2", "3", "4")
        ),
        DestinationDetail(
            id = "2",
            name = "Kebun Teh Panama",
            location = "Garung, Wonosobo",
            fullLocation = "Panama, Garung, Wonosobo",
            description = "Kebun teh dengan pemandangan yang menakjubkan dan udara yang sejuk.",
            logoText = "TP",
            distance = "1 km",
            status = DestinationStatus(distance = "1 km"),
            weather = WeatherInfo("20°C", "Sejuk"),
            categories = listOf("Alam"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Toilet", FacilityType.TOILET),
                Facility("Kafe", FacilityType.CAFE)
            ),
            relatedDestinations = listOf("1", "3", "4")
        ),
        DestinationDetail(
            id = "3",
            name = "Telaga Menjer",
            location = "Garung, Wonosobo",
            fullLocation = "Menjer, Garung, Wonosobo",
            description = "Danau alami yang dikelilingi perbukitan hijau dengan pemandangan yang memukau.",
            logoText = "TM",
            distance = "1 km",
            status = DestinationStatus(distance = "1 km"),
            weather = WeatherInfo("21°C", "Cerah"),
            categories = listOf("Alam"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Toilet", FacilityType.TOILET),
                Facility("Camp", FacilityType.CAMP)
            ),
            relatedDestinations = listOf("1", "2", "4")
        ),
        DestinationDetail(
            id = "4",
            name = "Curug Sikarim",
            location = "Garung, Wonosobo",
            fullLocation = "Sikarim, Garung, Wonosobo",
            description = "Air terjun yang eksotis dengan aliran air yang jernih dan suasana yang tenang.",
            logoText = "CS",
            distance = "3 km",
            status = DestinationStatus(distance = "3 km"),
            weather = WeatherInfo("19°C", "Sejuk"),
            categories = listOf("Alam"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Toilet", FacilityType.TOILET)
            ),
            relatedDestinations = listOf("1", "2", "3")
        )
    )

    fun getDestinationById(id: String): DestinationDetail? {
        return destinations.find { it.id == id }
    }
}
