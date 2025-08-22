package com.wonosobo.zoboapp.ui.components.dialog

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.wonosobo.zoboapp.R
import com.wonosobo.zoboapp.data.model.CCTVLocation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CCTVBottomSheet(
    cctvLocation: CCTVLocation,
    otherLocations: List<CCTVLocation>,
    onDismiss: () -> Unit,
    onLocationClick: (CCTVLocation) -> Unit,
    modifier: Modifier = Modifier
) {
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
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 32.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(16.dp))

                // Header
                CCTVDialogHeader(
                    title = cctvLocation.name,
                    status = cctvLocation.status,
                    statusColor = Color(android.graphics.Color.parseColor(cctvLocation.statusColor)),
                    onBackClick = onDismiss
                )

                Spacer(modifier = Modifier.height(24.dp))
            }

            item {
                // Video Player Area
                CCTVVideoPlayer(
                    modifier = Modifier.padding(bottom = 24.dp)
                )
            }

            item {
                // Other Nearby Section
                Text(
                    text = "Terdekat Lainnya",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }

            items(otherLocations) { location ->
                CCTVLocationItem(
                    location = location,
                    onClick = { onLocationClick(location) },
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }
        }
    }
}

@Composable
private fun CCTVDialogHeader(
    title: String,
    status: String,
    statusColor: Color,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Back arrow
        IconButton(
            onClick = onBackClick,
            modifier = Modifier.size(24.dp)
        ) {
            Icon(
                Icons.Default.ArrowBack,
                contentDescription = "Back",
                tint = Color.Black
            )
        }

        // Title
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        // Status
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(
                        color = statusColor,
                        shape = CircleShape
                    )
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = status,
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
private fun CCTVVideoPlayer(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.Black)
    ) {
        // Video placeholder - simulating grayscale CCTV feed
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Gray.copy(alpha = 0.3f))
        ) {
            // Simulate street view with some basic shapes
            Image(
                painter = painterResource(id = R.drawable.ic_videocam), // Using existing icon as placeholder
                contentDescription = "CCTV Feed",
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Gray.copy(alpha = 0.7f)),
                contentScale = ContentScale.Crop,
                alpha = 0.3f
            )
        }

        // Video controls overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.3f))
        ) {
            // Play controls in center
            Row(
                modifier = Modifier.align(Alignment.Center),
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                VideoControlButton(Icons.Default.PlayArrow)
                VideoControlButton(Icons.Default.PlayArrow, isLarge = true)
                VideoControlButton(Icons.Default.PlayArrow)
            }

            // Progress bar at bottom
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                // Time indicators
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "00:15",
                        color = Color.White,
                        fontSize = 12.sp
                    )
                    Text(
                        text = "Live",
                        color = Color.Red,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Progress slider
                LinearProgressIndicator(
                    progress = 0.3f,
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.White,
                    trackColor = Color.White.copy(alpha = 0.3f)
                )
            }
        }

        // Fullscreen button
        IconButton(
            onClick = { /* Handle fullscreen */ },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp)
        ) {
            Icon(
                Icons.Default.Settings,
                contentDescription = "Fullscreen",
                tint = Color.White
            )
        }
    }
}

@Composable
private fun VideoControlButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isLarge: Boolean = false,
    modifier: Modifier = Modifier
) {
    val size = if (isLarge) 56.dp else 40.dp
    val iconSize = if (isLarge) 32.dp else 24.dp

    Box(
        modifier = modifier
            .size(size)
            .background(
                color = Color.White.copy(alpha = 0.2f),
                shape = CircleShape
            )
            .clickable { /* Handle video control */ },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(iconSize)
        )
    }
}

@Composable
private fun CCTVLocationItem(
    location: CCTVLocation,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Video preview thumbnail
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.Black),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.PlayArrow,
                contentDescription = "Play",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Location info
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = location.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }

        // Status
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .background(
                        color = Color(android.graphics.Color.parseColor(location.statusColor)),
                        shape = CircleShape
                    )
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = location.status,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}
