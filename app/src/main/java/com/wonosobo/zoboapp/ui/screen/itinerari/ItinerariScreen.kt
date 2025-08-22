package com.wonosobo.zoboapp.ui.screen.itinerari

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wonosobo.zoboapp.data.model.CalendarDay
import com.wonosobo.zoboapp.data.model.DayItinerary
import com.wonosobo.zoboapp.data.model.ItineraryItem
import com.wonosobo.zoboapp.data.model.ItineraryItemType
import com.wonosobo.zoboapp.data.repository.ItineraryRepository
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItinerariScreen(
    onNavigateToDestinasi: () -> Unit = {},
    onAddToItinerary: (String, LocalDate, LocalTime, String) -> Unit = { _, _, _, _ -> },
    modifier: Modifier = Modifier
) {
    var selectedDate by remember { mutableStateOf(LocalDate.of(2025, 6, 4)) }
    val currentMonth = selectedDate.month
    val currentYear = selectedDate.year

    val itinerary = ItineraryRepository.getItineraryForDate(selectedDate)
    val hasItinerary = itinerary?.hasItems == true

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Header
        HeaderSection(onTambahClick = onNavigateToDestinasi)

        // Main Content
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            // Title
            Text(
                text = "Rencana Perjalanan",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Calendar Section
            CalendarSection(
                selectedDate = selectedDate,
                onDateSelected = { selectedDate = it }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Content based on itinerary state
            if (hasItinerary) {
                ItineraryContent(itinerary = itinerary!!)
            } else {
                EmptyItineraryContent()
            }
        }

    }
}

@Composable
private fun HeaderSection(onTambahClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Logo and text
        Column {
            Text(
                text = "zobo",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF07B2C4)
            )
            Text(
                text = "Zona Wisata Wonosobo",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }

        // Add button
        Button(
            onClick = onTambahClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF07B2C4)
            ),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.height(40.dp)
        ) {
            Icon(
                Icons.Default.Add,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "Tambah",
                color = Color.White,
                fontSize = 14.sp
            )
        }

        // Profile image
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.Gray)
        ) {
            Icon(
                Icons.Default.Person,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
            )
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun CalendarSection(
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit
) {
    Column {
        // Month and year with arrows
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.KeyboardArrowLeft,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "${selectedDate.month.getDisplayName(TextStyle.FULL, Locale("id", "ID"))} ${selectedDate.year}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Icon(
                Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Days of week and dates
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(generateCalendarDays(selectedDate)) { calendarDay ->
                CalendarDayItem(
                    calendarDay = calendarDay,
                    isSelected = calendarDay.date == selectedDate,
                    onClick = { onDateSelected(calendarDay.date) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Down arrow
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = Color.Gray
            )
        }
    }
}

@Composable
private fun CalendarDayItem(
    calendarDay: CalendarDay,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable { onClick() }
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = calendarDay.dayOfWeek,
            fontSize = 12.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(32.dp)
                .background(
                    color = if (isSelected) Color(0xFF07B2C4) else Color.Transparent,
                    shape = CircleShape
                )
        ) {
            Text(
                text = calendarDay.dayOfMonth.toString(),
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) Color.White else Color.Black
            )
        }

        // Red dot indicator for dates with itinerary
        if (calendarDay.hasItinerary) {
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .size(4.dp)
                    .background(
                        color = Color.Red,
                        shape = CircleShape
                    )
            )
        }
    }
}

@Composable
private fun EmptyItineraryContent() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 40.dp)
    ) {
        // Map illustration
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(
                    color = Color(0xFFF5F5F5),
                    shape = RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.LocationOn,
                contentDescription = null,
                modifier = Modifier.size(60.dp),
                tint = Color(0xFF07B2C4)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Warning message
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFF9C4)
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Warning,
                    contentDescription = null,
                    tint = Color(0xFFF57C00),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Rencana perjalananmu masih kosong",
                    fontSize = 14.sp,
                    color = Color(0xFF8B4513)
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun ItineraryContent(itinerary: DayItinerary) {
    Column {
        itinerary.items.forEachIndexed { index, item ->
            ItineraryItemCard(
                item = item,
                isLast = index == itinerary.items.lastIndex
            )
            if (index < itinerary.items.lastIndex) {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun ItineraryItemCard(
    item: ItineraryItem,
    isLast: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Time and timeline
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(60.dp)
        ) {
            Text(
                text = item.time.format(DateTimeFormatter.ofPattern("HH:mm")),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )

            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(40.dp)
                        .background(Color(0xFFE0E0E0))
                )
            }

            Text(
                text = item.duration,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Content
        when (item.type) {
            ItineraryItemType.DESTINATION -> {
                DestinationItemContent(item)
            }
            ItineraryItemType.TRAVEL -> {
                TravelItemContent(item)
            }
        }
    }
}

@Composable
private fun DestinationItemContent(item: ItineraryItem) {
    val destination = item.destination
    if (destination != null) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // User icon
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = Color(0xFF07B2C4)
                )

                Spacer(modifier = Modifier.width(12.dp))

                // Destination image
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFF5F5F5))
                ) {
                    if (destination.image != null) {
                        Image(
                            painter = painterResource(id = destination.image),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = destination.logoText,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF07B2C4)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Destination info
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = destination.name,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.LocationOn,
                            contentDescription = null,
                            modifier = Modifier.size(12.dp),
                            tint = Color.Gray
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = destination.fullLocation,
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    // Status chip
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = destination.status.busyColor
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.wrapContentWidth()
                    ) {
                        Text(
                            text = destination.status.busyStatus,
                            fontSize = 10.sp,
                            color = destination.status.busyTextColor,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }

                // Action icons
                Row {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = Color.Gray
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        Icons.Default.KeyboardArrowRight,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = Color.Gray
                    )
                }
            }
        }
    }
}

@Composable
private fun TravelItemContent(item: ItineraryItem) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(top = 24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Default.Build,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = Color.Gray
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = item.title,
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.weight(1f)
        )

        Icon(
            Icons.Default.KeyboardArrowRight,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = Color.Gray
        )
    }
}


@RequiresApi(Build.VERSION_CODES.O)
private fun generateCalendarDays(selectedDate: LocalDate): List<CalendarDay> {
    val startDate = selectedDate.withDayOfMonth(1)
    val endDate = selectedDate.withDayOfMonth(selectedDate.lengthOfMonth())
    val days = mutableListOf<CalendarDay>()

    var currentDate = startDate
    while (!currentDate.isAfter(endDate)) {
        val dayOfWeek = when (currentDate.dayOfWeek.value) {
            1 -> "SEN"
            2 -> "SEL"
            3 -> "RAB"
            4 -> "KAM"
            5 -> "JUM"
            6 -> "SAB"
            7 -> "MIN"
            else -> ""
        }

        days.add(
            CalendarDay(
                date = currentDate,
                dayOfWeek = dayOfWeek,
                dayOfMonth = currentDate.dayOfMonth,
                isSelected = currentDate == selectedDate,
                hasItinerary = ItineraryRepository.hasItineraryForDate(currentDate)
            )
        )
        currentDate = currentDate.plusDays(1)
    }

    return days
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
private fun ItinerariScreenPreview() {
    Scaffold {
        ItinerariScreen(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        )
    }
}
