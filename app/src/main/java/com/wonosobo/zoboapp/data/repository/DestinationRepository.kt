package com.wonosobo.zoboapp.data.repository

import androidx.compose.ui.graphics.Color
import com.wonosobo.zoboapp.R
import com.wonosobo.zoboapp.data.model.*

object DestinationRepository {
    private val destinations = listOf(
        // Rekomendasi Section (Featured)
        Destination(
            id = "1",
            name = "Kahyangan Skyline",
            location = "Garung, Wonosobo",
            fullLocation = "Tlaga, Garung, Wonosobo",
            description = "Kahyangan Skyline adalah tempat yang cocok untuk menikmati keindahan alam dari ketinggian.",
            logoText = "KS",
            distance = "500 m",
            image = R.drawable.kahyangan,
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
        Destination(
            id = "2",
            name = "Kebun Teh Panama",
            location = "Garung, Wonosobo",
            fullLocation = "Panama, Garung, Wonosobo",
            description = "Kebun teh dengan pemandangan yang menakjubkan dan udara yang sejuk.",
            logoText = "TP",
            distance = "1 km",
            image = R.drawable.kebun_panama,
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
        Destination(
            id = "3",
            name = "Telaga Menjer",
            location = "Garung, Wonosobo",
            fullLocation = "Menjer, Garung, Wonosobo",
            image = R.drawable.telaga_menjer,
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
        Destination(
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
        ),

        // Lainnya Section (Others)
        Destination(
            id = "5",
            name = "Pintu Langit",
            location = "Garung, Wonosobo",
            fullLocation = "Garung, Wonosobo",
            description = "Spot wisata dengan pemandangan langit yang menakjubkan.",
            logoText = "PL",
            distance = "3 km",
            status = DestinationStatus(
                busyStatus = "Padat",
                distance = "3 km",
                busyColor = Color.Red,
                busyTextColor = Color.White // White text for busy status
            ),
            weather = WeatherInfo("21°C", "Cerah"),
            categories = listOf("Alam"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Toilet", FacilityType.TOILET)
            ),
            relatedDestinations = listOf("1", "2", "3")
        ),
        Destination(
            id = "6",
            name = "Mahoni Sky Batu Akik",
            location = "Garung, Wonosobo",
            fullLocation = "Garung, Wonosobo",
            description = "Tempat wisata dengan struktur unik dan pemandangan menawan.",
            logoText = "MS",
            distance = "5 km",
            status = DestinationStatus(
                busyStatus = "Padat",
                distance = "5 km",
                busyColor = Color.Red,
                busyTextColor = Color.White
            ),
            weather = WeatherInfo("20°C", "Cerah"),
            categories = listOf("Alam", "Buatan"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Toilet", FacilityType.TOILET),
                Facility("Kafe", FacilityType.CAFE)
            ),
            relatedDestinations = listOf("1", "2", "3")
        ),
        Destination(
            id = "7",
            name = "Telaga Pengilon",
            location = "Garung, Wonosobo",
            fullLocation = "Pengilon, Garung, Wonosobo",
            description = "Danau jernih yang merefleksikan langit seperti cermin alami.",
            logoText = "TP",
            distance = "4 km",
            status = DestinationStatus(distance = "4 km"),
            weather = WeatherInfo("19°C", "Sejuk"),
            categories = listOf("Alam"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Toilet", FacilityType.TOILET)
            ),
            relatedDestinations = listOf("1", "2", "3")
        ),
        Destination(
            id = "8",
            name = "Paralayang Bukit Kekeb",
            location = "Garung, Wonosobo",
            fullLocation = "Kekeb, Garung, Wonosobo",
            image = R.drawable.paralayang,
            description = "Tempat paralayang dengan pemandangan spektakuler dari atas bukit.",
            logoText = "PK",
            distance = "3 km",
            status = DestinationStatus(distance = "3 km"),
            weather = WeatherInfo("18°C", "Sejuk"),
            categories = listOf("Alam", "Buatan"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Toilet", FacilityType.TOILET),
                Facility("Kafe", FacilityType.CAFE)
            ),
            relatedDestinations = listOf("1", "2", "3")
        ),
        Destination(
            id = "9",
            name = "Bukit Sikunir",
            location = "Garung, Wonosobo",
            fullLocation = "Sikunir, Garung, Wonosobo",
            description = "Bukit dengan pemandangan sunrise terbaik di Wonosobo.",
            logoText = "BS",
            distance = "6 km",
            status = DestinationStatus(distance = "6 km"),
            weather = WeatherInfo("17°C", "Sejuk"),
            categories = listOf("Alam"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Toilet", FacilityType.TOILET),
                Facility("Camp", FacilityType.CAMP)
            ),
            relatedDestinations = listOf("1", "2", "3")
        ),
        Destination(
            id = "10",
            name = "Gunung Prau",
            location = "Garung, Wonosobo",
            fullLocation = "Prau, Garung, Wonosobo",
            description = "Gunung dengan jalur pendakian yang menantang dan pemandangan yang menakjubkan.",
            logoText = "GP",
            distance = "6 km",
            status = DestinationStatus(distance = "6 km"),
            weather = WeatherInfo("16°C", "Sejuk"),
            categories = listOf("Alam"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Toilet", FacilityType.TOILET),
                Facility("Camp", FacilityType.CAMP)
            ),
            relatedDestinations = listOf("1", "2", "3")
        ),
        Destination(
            id = "11",
            name = "Gunung Sindoro",
            location = "Garung, Wonosobo",
            fullLocation = "Sindoro, Garung, Wonosobo",
            description = "Gunung berapi yang masih aktif dengan pemandangan awan yang spektakuler.",
            logoText = "GS",
            distance = "10 km",
            status = DestinationStatus(distance = "10 km"),
            weather = WeatherInfo("15°C", "Dingin"),
            categories = listOf("Alam"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Toilet", FacilityType.TOILET),
                Facility("Camp", FacilityType.CAMP)
            ),
            relatedDestinations = listOf("1", "2", "3")
        ),
        Destination(
            id = "12",
            name = "Waduk Wadaslintang",
            location = "Garung, Wonosobo",
            fullLocation = "Wadaslintang, Garung, Wonosobo",
            description = "Waduk dengan pemandangan danau yang luas dan aktivitas air yang menarik.",
            logoText = "WW",
            distance = "12 km",
            status = DestinationStatus(distance = "12 km"),
            weather = WeatherInfo("22°C", "Cerah"),
            categories = listOf("Alam"),
            facilities = listOf(
                Facility("Parkir", FacilityType.PARKING),
                Facility("Toilet", FacilityType.TOILET),
                Facility("Kafe", FacilityType.CAFE)
            ),
            relatedDestinations = listOf("1", "2", "3")
        )
    )

    // Get all destinations
    fun getAllDestinations(): List<Destination> = destinations

    // Get destination by ID
    fun getDestinationById(id: String): Destination? {
        return destinations.find { it.id == id }
    }

    // Get featured destinations (for home page - first 4)
    fun getFeaturedDestinations(): List<Destination> {
        return destinations.take(4)
    }

    // Get recommended destinations (first 4)
    fun getRecommendedDestinations(): List<Destination> {
        return destinations.take(4)
    }

    // Get other destinations (remaining destinations)
    fun getOtherDestinations(): List<Destination> {
        return destinations.drop(4)
    }

    // Get related destinations by IDs
    fun getRelatedDestinations(ids: List<String>): List<Destination> {
        return destinations.filter { it.id in ids }
    }

    // Search destinations by name or location
    fun searchDestinations(query: String): List<Destination> {
        return destinations.filter {
            it.name.contains(query, ignoreCase = true) ||
            it.location.contains(query, ignoreCase = true)
        }
    }

    // Get destinations by category
    fun getDestinationsByCategory(category: String): List<Destination> {
        return destinations.filter { it.categories.contains(category) }
    }
}
