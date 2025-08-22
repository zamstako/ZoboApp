package com.wonosobo.zoboapp.ui.screen.peta

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.zIndex
import com.wonosobo.zoboapp.R
import com.wonosobo.zoboapp.data.model.CCTVData
import com.wonosobo.zoboapp.data.model.CCTVLocation
import com.wonosobo.zoboapp.ui.components.dialog.CCTVBottomSheet
import com.wonosobo.zoboapp.ui.theme.Primary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetaScreen(modifier: Modifier = Modifier) {
    var selectedCCTV by remember { mutableStateOf<CCTVLocation?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    val cctvLocations = CCTVData().locations

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Background Map Image
        Image(
            painter = painterResource(id = R.drawable.bg_maps),
            contentDescription = "Map background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Search Bar
        SearchBar(
            query = searchQuery,
            onQueryChange = { searchQuery = it },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp, start = 16.dp, end = 16.dp)
                .zIndex(2f)
        )

        // CCTV Location Icons
        cctvLocations.forEach { location ->
            CCTVLocationIcon(
                location = location,
                onClick = { selectedCCTV = it },
                modifier = Modifier
                    .offset(
                        x = (location.longitude * 300).dp,
                        y = (location.latitude * 500).dp
                    )
                    .zIndex(1f)
            )
        }

        // Map Controls
        MapControls(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .zIndex(2f)
        )
    }

    // CCTV Detail Dialog
    selectedCCTV?.let { cctv ->
        CCTVBottomSheet(
            cctvLocation = cctv,
            otherLocations = cctvLocations.filter { it.id != cctv.id },
            onDismiss = { selectedCCTV = null },
            onLocationClick = { selectedCCTV = it }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Search Bar
    TextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .border(
                width = 1.dp,
                color = Color.LightGray,
                shape = RoundedCornerShape(50.dp)
            )
            .clip(RoundedCornerShape(50.dp)),
        placeholder = {
            Text(
                text = "Cari...",
                color = Color.Gray,
                fontSize = 16.sp
            )
        },
        trailingIcon = {
            IconButton(
                onClick = { onQueryChange("") },
                modifier = Modifier
                    .background(Primary)
                    .fillMaxHeight()
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = Color.White,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }
        },
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            disabledContainerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            cursorColor = Primary,
        ),
        shape = RoundedCornerShape(50.dp),
        singleLine = true,
    )
}

@Composable
private fun CCTVLocationIcon(
    location: CCTVLocation,
    onClick: (CCTVLocation) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(40.dp)
            .clickable { onClick(location) },
        contentAlignment = Alignment.Center
    ) {
        // Red pin background
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(
                    color = Color.Red,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painterResource(id = R.drawable.ic_video),
                contentDescription = "CCTV Camera",
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }

        // Pin point at bottom
        Box(
            modifier = Modifier
                .size(8.dp)
                .background(
                    color = Color.Red,
                    shape = CircleShape
                )
                .offset(y = 16.dp)
        )
    }
}

@Composable
private fun MapControls(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // My Location Button
        MapControlButton(
            icon = Icons.Default.LocationOn,
            onClick = { /* Handle my location */ }
        )

        // Zoom In Button
        MapControlButton(
            icon = Icons.Default.Add,
            onClick = { /* Handle zoom in */ }
        )

        // Zoom Out Button
        MapControlButton(
            icon = Icons.Default.Clear,
            onClick = { /* Handle zoom out */ }
        )
    }
}

@Composable
private fun MapControlButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .background(
                color = Color.White.copy(alpha = 0.9f),
                shape = CircleShape
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = Color.Black,
            modifier = Modifier.size(24.dp)
        )
    }
}