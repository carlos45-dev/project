package com.example.project.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.model.Listing
import com.example.project.ui.components.AirbnbSearchBar
import com.example.project.ui.components.CategoryRow
import com.example.project.ui.components.ListingCard
import com.example.project.ui.theme.AlendoDarkText
import com.example.project.ui.theme.AlendoGrayText

@Composable
fun ExploreScreen(
    listings: List<Listing>,
    selectedCategoryId: String,
    searchQuery: String,
    wishlistIds: Set<String>,
    onCategorySelected: (String) -> Unit,
    onSearchBarClick: () -> Unit,
    onFilterClick: () -> Unit,
    onWishlistToggle: (String) -> Unit,
    onListingClick: (Listing) -> Unit,
    modifier: Modifier = Modifier,
) {
    val lilongweListings = listings.filter { it.district.equals("Lilongwe", ignoreCase = true) }
    val lakeListings = listings.filter { it.district.equals("Mangochi", ignoreCase = true) || it.district.equals("Nkhata Bay", ignoreCase = true) }
    val blantyreListings = listings.filter { it.district.equals("Blantyre", ignoreCase = true) || it.district.equals("Zomba", ignoreCase = true) }

    // Search or Filter override
    val searchFilteredListings = if (searchQuery.isNotBlank()) {
        listings.filter { listing ->
            listing.location.contains(searchQuery, ignoreCase = true) ||
                    listing.title.contains(searchQuery, ignoreCase = true) ||
                    listing.description.contains(searchQuery, ignoreCase = true)
        }
    } else null

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
    ) {
        // Top Search Bar
        AirbnbSearchBar(
            searchQuery = searchQuery,
            onSearchBarClick = onSearchBarClick,
            onFilterClick = onFilterClick
        )

        // Categories horizontal tab bar ("All", "District")
        CategoryRow(
            selectedCategoryId = selectedCategoryId,
            onCategorySelected = onCategorySelected
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (searchFilteredListings != null) {
            // Display search results feed
            if (searchFilteredListings.isEmpty()) {
                EmptyState()
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    item {
                        Text(
                            text = "${searchFilteredListings.size} stays found in Malawi",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = AlendoDarkText
                        )
                    }

                    items(searchFilteredListings, key = { it.id }) { listing ->
                        ListingCard(
                            listing = listing,
                            isWishlisted = wishlistIds.contains(listing.id),
                            onWishlistToggle = { onWishlistToggle(listing.id) },
                            onClick = { onListingClick(listing) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        } else {
            // Main Sectioned Malawi Explore Screen
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Section 1: Homes in Lilongwe
                item {
                    SectionHeader(
                        title = "Homes in Lilongwe",
                        subtitle = "Malawi's capital with broad avenues"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(lilongweListings, key = { it.id }) { listing ->
                            ListingCard(
                                listing = listing,
                                isWishlisted = wishlistIds.contains(listing.id),
                                onWishlistToggle = { onWishlistToggle(listing.id) },
                                onClick = { onListingClick(listing) },
                                modifier = Modifier.width(220.dp)
                            )
                        }
                    }
                }

                // Section 2: Lake Malawi Getaways
                item {
                    SectionHeader(
                        title = "Lake Malawi Stays",
                        subtitle = "Golden beaches & turquoise waters"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(lakeListings, key = { it.id }) { listing ->
                            ListingCard(
                                listing = listing,
                                isWishlisted = wishlistIds.contains(listing.id),
                                onWishlistToggle = { onWishlistToggle(listing.id) },
                                onClick = { onListingClick(listing) },
                                modifier = Modifier.width(220.dp)
                            )
                        }
                    }
                }

                // Section 3: Stay in Blantyre & Zomba
                item {
                    SectionHeader(
                        title = "Stay in Blantyre & Zomba",
                        subtitle = "Malawi's commercial hub and green hills"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(blantyreListings, key = { it.id }) { listing ->
                            ListingCard(
                                listing = listing,
                                isWishlisted = wishlistIds.contains(listing.id),
                                onWishlistToggle = { onWishlistToggle(listing.id) },
                                onClick = { onListingClick(listing) },
                                modifier = Modifier.width(220.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    subtitle: String,
    onArrowClick: () -> Unit = {},
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AlendoDarkText
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 13.sp,
                color = AlendoGrayText
            )
        }

        Box(
            modifier = Modifier
                .size(34.dp)
                .background(Color(0xFFF2F2F2), CircleShape)
                .clickable { onArrowClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "View More",
                tint = AlendoDarkText,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
fun EmptyState() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Info,
            contentDescription = null,
            tint = AlendoGrayText,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Text(
            text = "No stays found in Malawi",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = AlendoDarkText
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Try searching for a different destination like Lilongwe or Mangochi.",
            fontSize = 13.sp,
            color = AlendoGrayText
        )
    }
}
