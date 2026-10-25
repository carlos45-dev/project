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
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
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
import com.example.project.ui.screens.HostListingsScreen
import com.example.project.ui.screens.HostReservationsScreen
import com.example.project.ui.screens.ListYourSpaceScreen
import com.example.project.ui.screens.ListingDetailScreen
import com.example.project.ui.screens.ProfileScreen
import com.example.project.ui.screens.SignInSignUpScreen
import com.example.project.ui.screens.WishlistsScreen
import com.example.project.ui.theme.AlendoGrayText
import com.example.project.ui.theme.AlendoBlue
import com.example.project.ui.theme.ProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectTheme {
                AlendoHomeApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlendoHomeApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var wishlistIds by remember { mutableStateOf(setOf("1", "2", "3", "5")) }
    var selectedCategoryId by remember { mutableStateOf("1") }
    var searchQuery by remember { mutableStateOf("") }
    var isFilterSheetOpen by remember { mutableStateOf(false) }
    var selectedListingDetail by remember { mutableStateOf<Listing?>(null) }
    var isAuthScreenOpen by remember { mutableStateOf(false) }
    var isListYourSpaceOpen by remember { mutableStateOf(false) }

    // Listings feed state (allows users to list their space live)
    var listingsFeed by remember { mutableStateOf(AirbnbSampleData.sampleListings) }

    // Authentication & Role state (starts fresh logged out)
    var isLoggedIn by remember { mutableStateOf(false) }
    var userName by remember { mutableStateOf("") }
    var userEmail by remember { mutableStateOf("") }
    var userRole by remember { mutableStateOf("Guest") }

    var tripsList by remember { mutableStateOf(AirbnbSampleData.sampleTrips) }

    val filterSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    // Handle back button safely in Compose Previews and at runtime
    val backDispatcherOwner = LocalOnBackPressedDispatcherOwner.current
    if (backDispatcherOwner != null) {
        BackHandler(enabled = selectedListingDetail != null || isAuthScreenOpen || isListYourSpaceOpen) {
            if (isAuthScreenOpen) {
                isAuthScreenOpen = false
            } else if (isListYourSpaceOpen) {
                isListYourSpaceOpen = false
            } else {
                selectedListingDetail = null
            }
        }
    }

    if (isAuthScreenOpen) {
        SignInSignUpScreen(
            onDismiss = { isAuthScreenOpen = false },
            onSuccessfulAuth = { name, email, role ->
                userName = name
                userEmail = email
                userRole = role
                isLoggedIn = true
                isAuthScreenOpen = false
                selectedTab = 2 // Redirect to Profile page after login
            }
        )
    } else if (isListYourSpaceOpen) {
        ListYourSpaceScreen(
            onBackClick = { isListYourSpaceOpen = false },
            onListingSubmitted = { newListing ->
                listingsFeed = listOf(newListing) + listingsFeed
                isListYourSpaceOpen = false
                selectedTab = 1 // Navigate to Listings tab for hosts
            }
        )
    } else if (selectedListingDetail != null) {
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
                        val isHost = isLoggedIn && userRole.equals("Host", ignoreCase = true)
                        val navItems = if (isHost) {
                            listOf(
                                Triple("Reservations", Icons.Outlined.DateRange to Icons.Default.DateRange, 0),
                                Triple("Listings", Icons.Outlined.Home to Icons.Default.Home, 1),
                                Triple("Profile", Icons.Outlined.Person to Icons.Default.Person, 2)
                            )
                        } else {
                            listOf(
                                Triple("Explore", Icons.Outlined.Search to Icons.Default.Search, 0),
                                Triple("Wishlists", Icons.Outlined.FavoriteBorder to Icons.Default.Favorite, 1),
                                Triple("Profile", Icons.Outlined.Person to Icons.Default.Person, 2)
                            )
                        }

                        navItems.forEach { (label, iconPair, index) ->
                            val isSelected = selectedTab == index
                            val (unselectedIcon, selectedIcon) = iconPair
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = {
                                    if (index == 2 && !isLoggedIn) {
                                        isAuthScreenOpen = true
                                    } else {
                                        selectedTab = index
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (isSelected) selectedIcon else unselectedIcon,
                                        contentDescription = label,
                                        tint = if (isSelected) AlendoBlue else AlendoGrayText,
                                        modifier = Modifier.size(24.dp)
                                    )
                                },
                                label = {
                                    Text(
                                        text = label,
                                        fontSize = 11.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) AlendoBlue else AlendoGrayText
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
            val isHost = isLoggedIn && userRole.equals("Host", ignoreCase = true)

            when {
                isHost && selectedTab == 0 -> HostReservationsScreen(
                    reservations = tripsList,
                    modifier = screenModifier
                )

                isHost && selectedTab == 1 -> HostListingsScreen(
                    listings = listingsFeed,
                    onAddListingClick = { isListYourSpaceOpen = true },
                    onListingClick = { listing -> selectedListingDetail = listing },
                    onWishlistToggle = {},
                    modifier = screenModifier
                )

                selectedTab == 0 -> ExploreScreen(
                    listings = listingsFeed,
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

                selectedTab == 1 -> WishlistsScreen(
                    listings = listingsFeed,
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

                else -> ProfileScreen(
                    isLoggedIn = isLoggedIn,
                    userName = userName,
                    userEmail = userEmail,
                    userRole = userRole,
                    onLoginClick = { isAuthScreenOpen = true },
                    onLogoutClick = {
                        isLoggedIn = false
                        userRole = "Guest"
                        selectedTab = 0
                    },
                    onBecomeHostClick = { isAuthScreenOpen = true },
                    onListYourSpaceClick = { isListYourSpaceOpen = true },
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
fun AlendoHomeAppPreview() {
    ProjectTheme {
        AlendoHomeApp()
    }
}
