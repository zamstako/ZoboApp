package com.wonosobo.zoboapp.data.model

data class CCTVLocation(
    val id: String,
    val name: String,
    val status: String,
    val statusColor: String,
    val videoUrl: String? = null,
    val latitude: Float,
    val longitude: Float
)

data class CCTVData(
    val locations: List<CCTVLocation> = listOf(
        CCTVLocation(
            id = "1",
            name = "Jl. Kyai Muntang",
            status = "Senggang",
            statusColor = "#4CAF50",
            latitude = 0.3f,
            longitude = 0.4f
        ),
        CCTVLocation(
            id = "2",
            name = "Jl. Soekarno Hatta (SAMSAT)",
            status = "Senggang",
            statusColor = "#4CAF50",
            latitude = 0.6f,
            longitude = 0.7f
        )
    )
)
