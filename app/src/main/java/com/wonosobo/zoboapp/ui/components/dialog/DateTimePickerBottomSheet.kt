package com.wonosobo.zoboapp.ui.components.dialog

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wonosobo.zoboapp.data.model.CalendarDay
import com.wonosobo.zoboapp.data.repository.ItineraryRepository
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.TextStyle
import java.util.*

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateTimePickerBottomSheet(
    onDismiss: () -> Unit,
    onContinue: (LocalDate, LocalTime, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedDate by remember { mutableStateOf(LocalDate.of(2025, 6, 4)) }
    var selectedHour by remember { mutableIntStateOf(10) }
    var selectedMinute by remember { mutableIntStateOf(0) }
    var selectedVehicle by remember { mutableStateOf<String?>(null) }
    
    val isButtonEnabled = selectedVehicle != null

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        modifier = modifier,
        dragHandle = {
            // Custom drag handle
            Box(
                modifier = Modifier
                    .width(40.dp)
                    .height(4.dp)
                    .background(
                        color = Color.Gray,
                        shape = RoundedCornerShape(2.dp)
                    )
            )
        },
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 32.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            
            // Title
            Text(
                text = "Pilih Tanggal & Waktu",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Date Picker Section
            DatePickerSection(
                selectedDate = selectedDate,
                onDateSelected = { selectedDate = it }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Info text with red dot
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(Color.Red, CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Ada Iterari, pilihan tetap terbuka",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Time Picker Section
            TimePickerSection(
                selectedHour = selectedHour,
                selectedMinute = selectedMinute,
                onHourChanged = { selectedHour = it },
                onMinuteChanged = { selectedMinute = it }
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Accommodation Section
            AccommodationSection(
                selectedVehicle = selectedVehicle,
                onVehicleSelected = { selectedVehicle = it }
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Continue Button
            Button(
                onClick = {
                    if (selectedVehicle != null) {
                        val selectedTime = LocalTime.of(selectedHour, selectedMinute)
                        onContinue(selectedDate, selectedTime, selectedVehicle!!)
                    }
                },
                enabled = isButtonEnabled,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isButtonEnabled) Color(0xFF07B2C4) else Color.Gray,
                    disabledContainerColor = Color.Gray
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Lanjutkan",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
private fun DatePickerSection(
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Month and year with arrows
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { /* Previous month */ }) {
                    Icon(
                        Icons.Default.KeyboardArrowLeft,
                        contentDescription = "Previous month",
                        modifier = Modifier.size(24.dp)
                    )
                }
                
                Text(
                    text = "${selectedDate.month.getDisplayName(TextStyle.FULL, Locale("id", "ID"))} ${selectedDate.year}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
                
                IconButton(onClick = { /* Next month */ }) {
                    Icon(
                        Icons.Default.KeyboardArrowRight,
                        contentDescription = "Next month",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Days of week and dates
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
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

        // Red dot indicator for dates with itinerary or selected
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
private fun TimePickerSection(
    selectedHour: Int,
    selectedMinute: Int,
    onHourChanged: (Int) -> Unit,
    onMinuteChanged: (Int) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Hour picker
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            IconButton(
                onClick = {
                    val newHour = if (selectedHour < 23) selectedHour + 1 else 0
                    onHourChanged(newHour)
                }
            ) {
                Icon(
                    Icons.Default.KeyboardArrowUp,
                    contentDescription = "Increase hour",
                    modifier = Modifier.size(20.dp)
                )
            }

            Text(
                text = String.format("%02d", selectedHour),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            IconButton(
                onClick = {
                    val newHour = if (selectedHour > 0) selectedHour - 1 else 23
                    onHourChanged(newHour)
                }
            ) {
                Icon(
                    Icons.Default.KeyboardArrowDown,
                    contentDescription = "Decrease hour",
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        // Colon separator
        Text(
            text = ":",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.width(16.dp))

        // Minute picker
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            IconButton(
                onClick = {
                    val newMinute = if (selectedMinute < 59) selectedMinute + 1 else 0
                    onMinuteChanged(newMinute)
                }
            ) {
                Icon(
                    Icons.Default.KeyboardArrowUp,
                    contentDescription = "Increase minute",
                    modifier = Modifier.size(20.dp)
                )
            }

            Text(
                text = String.format("%02d", selectedMinute),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            IconButton(
                onClick = {
                    val newMinute = if (selectedMinute > 0) selectedMinute - 1 else 59
                    onMinuteChanged(newMinute)
                }
            ) {
                Icon(
                    Icons.Default.KeyboardArrowDown,
                    contentDescription = "Decrease minute",
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun AccommodationSection(
    selectedVehicle: String?,
    onVehicleSelected: (String) -> Unit
) {
    Column {
        Text(
            text = "Akomodasi",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Motor button
            VehicleButton(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Build,
                text = "Motor",
                isSelected = selectedVehicle == "Motor",
                onClick = { onVehicleSelected("Motor") }
            )

            // Mobil button
            VehicleButton(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Build,
                text = "Mobil",
                isSelected = selectedVehicle == "Mobil",
                onClick = { onVehicleSelected("Mobil") }
            )
        }
    }
}

@Composable
private fun VehicleButton(
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clickable { onClick() }
            .border(
                width = 1.dp,
                color = if (isSelected) Color(0xFF07B2C4) else Color.Gray,
                shape = RoundedCornerShape(12.dp)
            ),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFE3F2FD) else Color.White
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                icon,
                contentDescription = text,
                modifier = Modifier.size(32.dp),
                tint = Color(0xFF07B2C4)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = text,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
        }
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
