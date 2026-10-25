package com.example.project.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.model.Listing
import com.example.project.ui.theme.AlendoDarkText
import com.example.project.ui.theme.AlendoGrayText
import com.example.project.ui.theme.AlendoBlue
import com.example.project.ui.theme.AlendoBorderGray
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ListingDetailScreen(
    listing: Listing,
    isWishlisted: Boolean,
    onWishlistToggle: () -> Unit,
    onBackClick: () -> Unit,
    onReserveConfirmed: (Listing) -> Unit,
    onReportListing: (title: String, complaint: String) -> Unit = { _, _ -> },
) {
    var showReportDialog by remember { mutableStateOf(false) }
    var complaintReason by remember { mutableStateOf("") }
    var complaintSubmittedMessage by remember { mutableStateOf<String?>(null) }

    Box(modifier = Modifier.fillMaxSize().background(Color.White)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Hero Image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.2f)
            ) {
                AsyncImage(
                    model = listing.imageUriString ?: listing.imageRes,
                    contentDescription = listing.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Top Overlay Action Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(top = 16.dp, start = 12.dp, end = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color.White.copy(alpha = 0.9f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = AlendoDarkText
                        )
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        IconButton(
                            onClick = onWishlistToggle,
                            modifier = Modifier
                                .size(36.dp)
                                .background(Color.White.copy(alpha = 0.9f), CircleShape)
                        ) {
                            Icon(
                                imageVector = if (isWishlisted) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Wishlist",
                                tint = if (isWishlisted) AlendoBlue else AlendoDarkText,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            Column(modifier = Modifier.padding(20.dp)) {
                // Title and Location Header
                Text(
                    text = listing.title,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = AlendoDarkText
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "${listing.maxGuests} guests · ${listing.bedrooms} bedrooms · ${listing.beds} beds · ${listing.baths} baths",
                    fontSize = 14.sp,
                    color = AlendoGrayText
                )

                Spacer(modifier = Modifier.height(20.dp))
                HorizontalDivider(color = Color(0xFFEBEBEB))
                Spacer(modifier = Modifier.height(20.dp))

                // Host Info Row
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(AlendoBlue, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column {
                        Text(
                            text = "Hosted by ${listing.hostName}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = AlendoDarkText
                        )
                        Text(
                            text = "Superhost · ${listing.hostRating} ★ Rating",
                            fontSize = 13.sp,
                            color = AlendoGrayText
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
                HorizontalDivider(color = Color(0xFFEBEBEB))
                Spacer(modifier = Modifier.height(20.dp))

                // Key Highlights
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = null,
                            tint = AlendoDarkText,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(
                                text = "Entire home",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = AlendoDarkText
                            )
                            Text(
                                text = "You'll have the house to yourself.",
                                fontSize = 13.sp,
                                color = AlendoGrayText
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = AlendoDarkText,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(
                                text = "Self check-in",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = AlendoDarkText
                            )
                            Text(
                                text = "Check yourself in with the keypad.",
                                fontSize = 13.sp,
                                color = AlendoGrayText
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = AlendoDarkText,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(
                                text = "Great location",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = AlendoDarkText
                            )
                            Text(
                                text = "95% of recent guests gave the location a 5-star rating.",
                                fontSize = 13.sp,
                                color = AlendoGrayText
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
                HorizontalDivider(color = Color(0xFFEBEBEB))
                Spacer(modifier = Modifier.height(20.dp))

                // About this space
                Text(
                    text = "About this space",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = AlendoDarkText
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = listing.description,
                    fontSize = 14.sp,
                    color = AlendoDarkText,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(20.dp))
                HorizontalDivider(color = Color(0xFFEBEBEB))
                Spacer(modifier = Modifier.height(20.dp))

                // Amenities
                Text(
                    text = "What this place offers",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = AlendoDarkText
                )
                Spacer(modifier = Modifier.height(12.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listing.amenities.forEach { amenity ->
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color(0xFFF7F7F7),
                            border = BorderStroke(1.dp, Color(0xFFEEEEEE))
                        ) {
                            Text(
                                text = amenity,
                                fontSize = 13.sp,
                                color = AlendoDarkText,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                HorizontalDivider(color = Color(0xFFEBEBEB))
                Spacer(modifier = Modifier.height(16.dp))

                // Report / Submit Complaint Section
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showReportDialog = true }
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Report",
                        tint = AlendoGrayText,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Report this listing or submit a complaint",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = AlendoDarkText
                    )
                }

                if (complaintSubmittedMessage != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = complaintSubmittedMessage!!,
                        fontSize = 13.sp,
                        color = AlendoBlue,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        // Fixed Bottom Reservation Bar
        val formattedPrice = NumberFormat.getNumberInstance(Locale.US).format(listing.pricePerNight)

        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .border(1.dp, Color(0xFFEBEBEB)),
            color = Color.White,
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "MWK $formattedPrice",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 18.sp,
                            color = AlendoDarkText
                        )
                        Text(
                            text = " / night",
                            fontSize = 14.sp,
                            color = AlendoDarkText
                        )
                    }
                    Text(
                        text = listing.dates,
                        fontSize = 12.sp,
                        color = AlendoGrayText,
                        fontWeight = FontWeight.Medium
                    )
                }

                Button(
                    onClick = {
                        onReserveConfirmed(listing)
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AlendoBlue),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Text(
                        text = "Reserve",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }

    // Submit Complaint Dialog
    if (showReportDialog) {
        AlertDialog(
            onDismissRequest = { showReportDialog = false },
            title = {
                Text(
                    text = "Submit Complaint / Report",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = AlendoDarkText
                )
            },
            text = {
                Column {
                    Text(
                        text = "Please describe any issue or complaint regarding '${listing.title}' or host ${listing.hostName}:",
                        fontSize = 13.sp,
                        color = AlendoGrayText
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = complaintReason,
                        onValueChange = { complaintReason = it },
                        placeholder = { Text("Details of your complaint...", fontSize = 13.sp) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AlendoBlue,
                            unfocusedBorderColor = AlendoBorderGray
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (complaintReason.isNotBlank()) {
                            onReportListing(listing.title, complaintReason)
                            complaintSubmittedMessage = "Complaint submitted for review."
                            complaintReason = ""
                            showReportDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AlendoBlue)
                ) {
                    Text("Submit Complaint", color = Color.White, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showReportDialog = false }) {
                    Text("Cancel", color = AlendoGrayText)
                }
            }
        )
    }
}
