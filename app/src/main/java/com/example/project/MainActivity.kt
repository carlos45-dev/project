package com.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.model.AirbnbSampleData
import com.example.project.model.Listing
import com.example.project.model.TripReservation
import com.example.project.ui.components.SearchFilterSheet
import com.example.project.ui.screens.ExploreScreen
import com.example.project.ui.screens.ListingDetailScreen
import com.example.project.ui.screens.ProfileScreen
import com.example.project.ui.screens.WishlistsScreen
import com.example.project.ui.theme.AirbnbGrayText
import com.example.project.ui.theme.AirbnbRed
import com.example.project.ui.theme.ProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectTheme {
                AirbnbApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AirbnbApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var wishlistIds by remember { mutableStateOf(setOf("1", "2", "3", "5")) }
    var selectedCategoryId by remember { mutableStateOf("1") }
    var searchQuery by remember { mutableStateOf("") }
    var isFilterSheetOpen by remember { mutableStateOf(false) }
    var selectedListingDetail by remember { mutableStateOf<Listing?>(null) }

    var tripsList by remember { mutableStateOf(AirbnbSampleData.sampleTrips) }

    val filterSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    // Handle back button safely in Compose Previews and at runtime
    val backDispatcherOwner = LocalOnBackPressedDispatcherOwner.current
    if (backDispatcherOwner != null) {
        BackHandler(enabled = selectedListingDetail != null) {
            selectedListingDetail = null
        }
    }

    if (selectedListingDetail != null) {
        val currentListing = selectedListingDetail!!
        ListingDetailScreen(
            listing = currentListing,
            isWishlisted = wishlistIds.contains(currentListing.id),
            onWishlistToggle = {
                wishlistIds = if (wishlistIds.contains(currentListing.id)) {
                    wishlistIds - currentListing.id
                } else {
                    wishlistIds + currentListing.id
                }
            },
            onBackClick = { selectedListingDetail = null },
            onReserveConfirmed = { listing ->
                val newReservation = TripReservation(
                    id = "t_${System.currentTimeMillis()}",
                    listingTitle = listing.title,
                    location = listing.location,
                    dates = listing.dates,
                    pricePaid = listing.pricePerNight * 5,
                    imageRes = listing.imageRes,
                    status = "Confirmed"
                )
                tripsList = listOf(newReservation) + tripsList
            }
        )
    } else {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                Surface(
                    color = Color.White,
                    border = BorderStroke(1.dp, Color(0xFFF0F0F0))
                ) {
                    NavigationBar(
                        containerColor = Color.White,
                        tonalElevation = 0.dp
                    ) {
                        val navItems = listOf(
                            Triple("Explore", Icons.Outlined.Search to Icons.Default.Search, 0),
                            Triple("Wishlists", Icons.Outlined.FavoriteBorder to Icons.Default.Favorite, 1),
                            Triple("Profile", Icons.Outlined.Person to Icons.Default.Person, 2)
                        )

                        navItems.forEach { (label, iconPair, index) ->
                            val isSelected = selectedTab == index
                            val (unselectedIcon, selectedIcon) = iconPair
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = { selectedTab = index },
                                icon = {
                                    Icon(
                                        imageVector = if (isSelected) selectedIcon else unselectedIcon,
                                        contentDescription = label,
                                        tint = if (isSelected) AirbnbRed else AirbnbGrayText,
                                        modifier = Modifier.size(24.dp)
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        fontSize = 11.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) AirbnbRed else AirbnbGrayText
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    indicatorColor = Color.Transparent
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            val screenModifier = Modifier.padding(innerPadding)

            when (selectedTab) {
                0 -> ExploreScreen(
                    listings = AirbnbSampleData.sampleListings,
                    selectedCategoryId = selectedCategoryId,
                    searchQuery = searchQuery,
                    wishlistIds = wishlistIds,
                    onCategorySelected = { selectedCategoryId = it },
                    onSearchBarClick = { isFilterSheetOpen = true },
                    onFilterClick = { isFilterSheetOpen = true },
                    onWishlistToggle = { id ->
                        wishlistIds = if (wishlistIds.contains(id)) {
                            wishlistIds - id
                        } else {
                            wishlistIds + id
                        }
                    },
                    onListingClick = { listing ->
                        selectedListingDetail = listing
                    },
                    modifier = screenModifier
                )

                1 -> WishlistsScreen(
                    listings = AirbnbSampleData.sampleListings,
                    wishlistIds = wishlistIds,
                    onWishlistToggle = { id ->
                        wishlistIds = if (wishlistIds.contains(id)) {
                            wishlistIds - id
                        } else {
                            wishlistIds + id
                        }
                    },
                    onListingClick = { listing ->
                        selectedListingDetail = listing
                    },
                    onExploreClick = { selectedTab = 0 },
                    modifier = screenModifier
                )

                2 -> ProfileScreen(
                    modifier = screenModifier
                )
            }
        }
    }

    // Interactive Search & Filter Sheet
    if (isFilterSheetOpen) {
        SearchFilterSheet(
            sheetState = filterSheetState,
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it },
            onDismiss = { isFilterSheetOpen = false },
            onApply = { isFilterSheetOpen = false }
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AirbnbAppPreview() {
    ProjectTheme {
        AirbnbApp()
    }
}
