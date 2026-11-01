package com.example.project.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.project.model.Listing
import com.example.project.ui.theme.AlendoBlue
import com.example.project.ui.theme.AlendoBorderGray
import com.example.project.ui.theme.AlendoDarkText
import com.example.project.ui.theme.AlendoGrayText
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ListingDetailScreen(
    listing: Listing,
    isWishlisted: Boolean,
    isLoggedIn: Boolean = false,
    onWishlistToggle: () -> Unit,
    onBackClick: () -> Unit,
    onRequireLogin: () -> Unit = {},
    onReserveConfirmed: (Listing) -> Unit,
    onReportListing: (title: String, complaint: String) -> Unit = { _, _ -> },
) {
    var showReportDialog by remember { mutableStateOf(false) }
    var showConfirmationDialog by remember { mutableStateOf(false) }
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
                            .size(38.dp)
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
                            onClick = { },
                            modifier = Modifier
                                .size(38.dp)
                                .background(Color.White.copy(alpha = 0.9f), CircleShape)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Share",
                                tint = AlendoDarkText,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        IconButton(
                            onClick = onWishlistToggle,
                            modifier = Modifier
                                .size(38.dp)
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

            // Body Content
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = listing.title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = AlendoDarkText
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = AlendoDarkText,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = "${listing.rating} (${listing.reviewsCount} reviews)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = AlendoDarkText
                    )
                    Text(
                        text = " · ${listing.location}",
                        fontSize = 13.sp,
                        color = AlendoGrayText
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Color(0xFFF0F0F0))
                Spacer(modifier = Modifier.height(16.dp))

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
                        Text(
                            text = listing.hostName.take(1).uppercase(),
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = "Hosted by ${listing.hostName}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = AlendoDarkText
                        )
                        Text(
                            text = "${listing.maxGuests} guests · ${listing.bedrooms} bedrooms · ${listing.beds} beds · ${listing.baths} baths",
                            fontSize = 13.sp,
                            color = AlendoGrayText
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Color(0xFFF0F0F0))
                Spacer(modifier = Modifier.height(16.dp))

                // Description
                Text(
                    text = "About this space",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AlendoDarkText
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = listing.description,
                    fontSize = 14.sp,
                    color = AlendoDarkText,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Amenities
                Text(
                    text = "What this place offers",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AlendoDarkText
                )
                Spacer(modifier = Modifier.height(12.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listing.amenities.forEach { amenity ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color(0xFFF7F7F7),
                            border = BorderStroke(1.dp, AlendoBorderGray)
                        ) {
                            Text(
                                text = amenity,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = AlendoDarkText,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                HorizontalDivider(color = Color(0xFFF0F0F0))
                Spacer(modifier = Modifier.height(16.dp))

                // Safety / Report Link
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
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Report this listing or host to alendoHome Admin",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = AlendoGrayText
                    )
                }

                if (complaintSubmittedMessage != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = complaintSubmittedMessage!!,
                        color = AlendoBlue,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Bottom Sticky Reservation Bar
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            color = Color.White,
            shadowElevation = 8.dp,
            border = BorderStroke(1.dp, Color(0xFFF0F0F0))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = "MWK ${NumberFormat.getNumberInstance(Locale.US).format(listing.pricePerNight)}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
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
                        if (!isLoggedIn) {
                            onRequireLogin()
                        } else {
                            onReserveConfirmed(listing)
                            showConfirmationDialog = true
                        }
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

    // Reservation Confirmed Feedback Dialog
    if (showConfirmationDialog) {
        AlertDialog(
            onDismissRequest = { showConfirmationDialog = false },
            icon = {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .background(Color(0xFFE8F5E9), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Success",
                        tint = Color(0xFF2E7D32),
                        modifier = Modifier.size(32.dp)
                    )
                }
            },
            title = {
                Text(
                    text = "Reservation Confirmed!",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = AlendoDarkText
                )
            },
            text = {
                Column {
                    Text(
                        text = "Your booking for '${listing.title}' in ${listing.district} has been successfully sent to the host.",
                        fontSize = 14.sp,
                        color = AlendoDarkText,
                        lineHeight = 20.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Total Paid: MWK ${NumberFormat.getNumberInstance(Locale.US).format(listing.pricePerNight * 5)}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = AlendoBlue
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showConfirmationDialog = false
                        onBackClick() // Return back after booking!
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AlendoBlue),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Great, Thanks!", fontWeight = FontWeight.Bold, color = Color.White)
                }
            },
            containerColor = Color.White,
            shape = RoundedCornerShape(20.dp)
        )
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
                            complaintSubmittedMessage = "Thank you. Your complaint has been submitted to Admin."
                            showReportDialog = false
                            complaintReason = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = AlendoBlue),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Submit", fontWeight = FontWeight.Bold, color = Color.White)
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { showReportDialog = false },
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, AlendoBorderGray)
                ) {
                    Text("Cancel", color = AlendoDarkText)
                }
            },
            containerColor = Color.White,
            shape = RoundedCornerShape(20.dp)
        )
    }
}
