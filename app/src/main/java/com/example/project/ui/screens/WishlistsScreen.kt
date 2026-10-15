package com.example.project.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.example.project.ui.components.ListingCard
import com.example.project.ui.theme.AirbnbDarkText
import com.example.project.ui.theme.AirbnbGrayText
import com.example.project.ui.theme.AirbnbRed

@Composable
fun WishlistsScreen(
    listings: List<Listing>,
    wishlistIds: Set<String>,
    onWishlistToggle: (String) -> Unit,
    onListingClick: (Listing) -> Unit,
    onExploreClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val wishlistedListings = listings.filter { wishlistIds.contains(it.id) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(top = 16.dp)
    ) {
        // Title Header
        Text(
            text = "Wishlists",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = AirbnbDarkText,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)
        )

        if (wishlistedListings.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = null,
                    tint = Color.LightGray,
                    modifier = Modifier.size(64.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Your wishlist is empty",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = AirbnbDarkText
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "As you search, tap the heart icon on any listing to save your favorite stays here.",
                    fontSize = 14.sp,
                    color = AirbnbGrayText,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onExploreClick,
                    colors = ButtonDefaults.buttonColors(containerColor = AirbnbDarkText),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.height(48.dp)
                ) {
                    Text(
                        text = "Start exploring",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = Color.White
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        text = "${wishlistedListings.size} saved stay${if (wishlistedListings.size > 1) "s" else ""}",
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp,
                        color = AirbnbGrayText
                    )
                }

                items(wishlistedListings, key = { it.id }) { listing ->
                    ListingCard(
                        listing = listing,
                        isWishlisted = true,
                        onWishlistToggle = { onWishlistToggle(listing.id) },
                        onClick = { onListingClick(listing) }
                    )
                }
            }
        }
    }
}
