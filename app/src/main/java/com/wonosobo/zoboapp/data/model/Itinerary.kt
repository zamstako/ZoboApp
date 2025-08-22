package com.wonosobo.zoboapp.data.model

import java.time.LocalDate
import java.time.LocalTime

data class ItineraryItem(
    val id: String,
    val type: ItineraryItemType,
    val time: LocalTime,
    val destination: Destination? = null,
    val duration: String,
    val title: String = "",
    val description: String = ""
)

enum class ItineraryItemType {
    DESTINATION, TRAVEL
}

data class DayItinerary(
    val date: LocalDate,
    val items: List<ItineraryItem>,
    val hasItems: Boolean = items.isNotEmpty()
)

data class CalendarDay(
    val date: LocalDate,
    val dayOfWeek: String,
    val dayOfMonth: Int,
    val isSelected: Boolean = false,
    val hasItinerary: Boolean = false
)
