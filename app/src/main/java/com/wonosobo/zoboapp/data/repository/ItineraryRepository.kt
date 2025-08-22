package com.wonosobo.zoboapp.data.repository

import android.os.Build
import androidx.annotation.RequiresApi
import com.wonosobo.zoboapp.data.model.*
import java.time.LocalDate
import java.time.LocalTime

object ItineraryRepository {
    @RequiresApi(Build.VERSION_CODES.O)
    private val _itineraries = mutableMapOf(
        LocalDate.of(2025, 6, 4) to DayItinerary(
            date = LocalDate.of(2025, 6, 4),
            items = listOf(
                ItineraryItem(
                    id = "1",
                    type = ItineraryItemType.DESTINATION,
                    time = LocalTime.of(10, 0),
                    destination = DestinationRepository.getDestinationById("1"),
                    duration = "2j 15m"
                ),
                ItineraryItem(
                    id = "2",
                    type = ItineraryItemType.TRAVEL,
                    time = LocalTime.of(12, 15),
                    duration = "45m",
                    title = "Perjalanan"
                ),
                ItineraryItem(
                    id = "3",
                    type = ItineraryItemType.DESTINATION,
                    time = LocalTime.of(13, 0),
                    destination = DestinationRepository.getDestinationById("5"),
                    duration = "1j 30m"
                )
            )
        )
    )

    fun getItineraryForDate(date: LocalDate): DayItinerary? {
        return _itineraries[date]
    }

    fun hasItineraryForDate(date: LocalDate): Boolean {
        return _itineraries.containsKey(date) && _itineraries[date]?.hasItems == true
    }

    fun getDatesWithItinerary(): List<LocalDate> {
        return _itineraries.keys.toList()
    }

    fun addDestinationToItinerary(
        destinationId: String,
        date: LocalDate,
        time: LocalTime,
        vehicle: String,
        duration: String = "2j 0m"
    ) {
        val destination = DestinationRepository.getDestinationById(destinationId)
        if (destination != null) {
            val existingItinerary = _itineraries[date]
            val newItem = ItineraryItem(
                id = generateItemId(),
                type = ItineraryItemType.DESTINATION,
                time = time,
                destination = destination,
                duration = duration
            )

            if (existingItinerary != null) {
                // Add to existing itinerary
                val updatedItems = existingItinerary.items.toMutableList()
                updatedItems.add(newItem)
                // Sort by time
                updatedItems.sortBy { it.time }

                _itineraries[date] = existingItinerary.copy(
                    items = updatedItems
                )
            } else {
                // Create new itinerary
                _itineraries[date] = DayItinerary(
                    date = date,
                    items = listOf(newItem)
                )
            }
        }
    }

    private fun generateItemId(): String {
        return "item_${System.currentTimeMillis()}"
    }
}
