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
import androidx.compose.runtime.LaunchedEffect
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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot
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

    // Pure Firestore listings & reservations feed state
    var listingsFeed by remember { mutableStateOf<List<Listing>>(emptyList()) }
    var isLoadingListings by remember { mutableStateOf(true) }
    var reservationsFeed by remember { mutableStateOf<List<TripReservation>>(AirbnbSampleData.sampleTrips) }

    // Fetch live listings from Firestore in real-time with auto-seeding
    LaunchedEffect(Unit) {
        try {
            val db = FirebaseFirestore.getInstance()
            db.collection("listings")
                .addSnapshotListener { snapshot: QuerySnapshot?, error ->
                    isLoadingListings = false
                    if (error == null && snapshot != null) {
                        if (snapshot.isEmpty) {
                            val initialListings = listOf(
                                hashMapOf(
                                    "id" to "1",
                                    "title" to "Area 10 Luxury Villa",
                                    "location" to "Area 10, Lilongwe",
                                    "pricePerNight" to 85000L,
                                    "district" to "Lilongwe",
                                    "description" to "Stunning modern villa in diplomatic area with solar backup, secure parking, and high-speed Wi-Fi.",
                                    "imageUriString" to "",
                                    "imageRes" to R.drawable.bedroom,
                                    "hostName" to "Carlos Muleke",
                                    "hostUserId" to "system_seed_1"
                                ),
                                hashMapOf(
                                    "id" to "2",
                                    "title" to "Cape Maclear Lakeview Beach Chalet",
                                    "location" to "Cape Maclear, Mangochi",
                                    "pricePerNight" to 120000L,
                                    "district" to "Mangochi",
                                    "description" to "Direct beach access on Lake Malawi with crystal clear waters, boat excursions, and fresh fish dining.",
                                    "imageUriString" to "",
                                    "imageRes" to R.drawable.mansion,
                                    "hostName" to "Chikondi Banda",
                                    "hostUserId" to "system_seed_2"
                                ),
                                hashMapOf(
                                    "id" to "3",
                                    "title" to "Soche Mountain View Retreat",
                                    "location" to "Soche, Blantyre",
                                    "pricePerNight" to 65000L,
                                    "district" to "Blantyre",
                                    "description" to "Cozy hilltop escape overlooking the commercial capital with lush gardens and cool breeze.",
                                    "imageUriString" to "",
                                    "imageRes" to R.drawable.backyard,
                                    "hostName" to "Tiyamike Phiri",
                                    "hostUserId" to "system_seed_3"
                                )
                            )
                            for (item in initialListings) {
                                db.collection("listings").document(item["id"] as String).set(item)
                            }
                        } else {
                            val fetchedListings = snapshot.documents.mapNotNull { doc ->
                                val id = doc.getString("id") ?: doc.id
                                val title = doc.getString("title") ?: "Listing"
                                val location = doc.getString("location") ?: "Malawi"
                                val price = doc.getLong("pricePerNight")?.toInt() ?: 50000
                                val district = doc.getString("district") ?: "Lilongwe"
                                val description = doc.getString("description") ?: ""
                                val imageUri = doc.getString("imageUriString")
                                val hostName = doc.getString("hostName") ?: "Host"
                                val hostUserId = doc.getString("hostUserId") ?: ""
                                val imgRes = doc.getLong("imageRes")?.toInt() ?: R.drawable.bedroom

                                Listing(
                                    id = id,
                                    title = title,
                                    location = location,
                                    distance = "Verified Host Listing",
                                    dates = "Available Now",
                                    pricePerNight = price,
                                    rating = 5.0,
                                    reviewsCount = 1,
                                    isGuestFavorite = true,
                                    category = "Trending",
                                    description = description,
                                    hostName = hostName,
                                    hostRating = 5.0,
                                    bedrooms = 1,
                                    beds = 1,
                                    baths = 1,
                                    maxGuests = 2,
                                    amenities = listOf("Wifi", "Solar Power", "Secure Parking"),
                                    imageRes = imgRes,
                                    imageUriString = imageUri.takeIf { !it.isNullOrBlank() },
                                    imageSubtitle = "Host Verified Property",
                                    district = district,
                                    hostUserId = hostUserId
                                )
                            }
                            listingsFeed = fetchedListings
                        }
                    }
                }
        } catch (_: Exception) {
            isLoadingListings = false
            listingsFeed = AirbnbSampleData.sampleListings
        }
    }

    // Fetch live reservations from Firestore in real-time
    LaunchedEffect(Unit) {
        try {
            val db = FirebaseFirestore.getInstance()
            db.collection("reservations")
                .addSnapshotListener { snapshot: QuerySnapshot?, error ->
                    if (error == null && snapshot != null && !snapshot.isEmpty) {
                        val fetchedRes = snapshot.documents.mapNotNull { doc ->
                            val id = doc.getString("id") ?: doc.id
                            val listingId = doc.getString("listingId") ?: ""
                            val title = doc.getString("listingTitle") ?: "Booking"
                            val location = doc.getString("location") ?: "Malawi"
                            val dates = doc.getString("dates") ?: "Upcoming"
                            val price = doc.getLong("pricePaid")?.toInt() ?: 50000
                            val imgRes = doc.getLong("imageRes")?.toInt() ?: R.drawable.bedroom
                            val imageUri = doc.getString("imageUriString")
                            val status = doc.getString("status") ?: "Confirmed"
                            val hostUserId = doc.getString("hostUserId") ?: ""
                            val guestName = doc.getString("guestName") ?: "Guest"
                            val guestUserId = doc.getString("guestUserId") ?: ""

                            TripReservation(
                                id = id,
                                listingId = listingId,
                                listingTitle = title,
                                location = location,
                                dates = dates,
                                pricePaid = price,
                                imageRes = imgRes,
                                imageUriString = imageUri.takeIf { !it.isNullOrBlank() },
                                status = status,
                                hostUserId = hostUserId,
                                guestName = guestName,
                                guestUserId = guestUserId
                            )
                        }
                        if (fetchedRes.isNotEmpty()) {
                            reservationsFeed = fetchedRes
                        }
                    }
                }
        } catch (_: Exception) {}
    }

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
            userEmail = userEmail,
            userName = userName,
            onBackClick = { isListYourSpaceOpen = false },
            onListingSubmitted = { _ ->
                isListYourSpaceOpen = false
                selectedTab = 1 // Navigate to Listings tab for hosts
            }
        )
    } else if (selectedListingDetail != null) {
        val currentListing = selectedListingDetail!!
        ListingDetailScreen(
            listing = currentListing,
            isWishlisted = wishlistIds.contains(currentListing.id),
            isLoggedIn = isLoggedIn,
            onRequireLogin = { isAuthScreenOpen = true },
            onWishlistToggle = {
                wishlistIds = if (wishlistIds.contains(currentListing.id)) {
                    wishlistIds - currentListing.id
                } else {
                    wishlistIds + currentListing.id
                }
            },
            onBackClick = { selectedListingDetail = null },
            onReserveConfirmed = { listing ->
                val resId = "res_${System.currentTimeMillis()}"
                val activeGuestName = if (userName.isBlank()) "Guest Traveler" else userName
                val activeHostUserId = listing.hostUserId.ifBlank { "system_seed_1" }
                val currentGuestUserId = FirebaseAuth.getInstance().currentUser?.uid ?: ""

                val newReservation = TripReservation(
                    id = resId,
                    listingId = listing.id,
                    listingTitle = listing.title,
                    location = listing.location,
                    dates = listing.dates,
                    pricePaid = listing.pricePerNight * 5,
                    imageRes = listing.imageRes,
                    imageUriString = listing.imageUriString,
                    status = "Confirmed",
                    hostUserId = activeHostUserId,
                    guestName = activeGuestName,
                    guestUserId = currentGuestUserId
                )
                tripsList = listOf(newReservation) + tripsList

                try {
                    val db = FirebaseFirestore.getInstance()
                    val reservationMap = hashMapOf(
                        "id" to newReservation.id,
                        "listingId" to newReservation.listingId,
                        "hostUserId" to newReservation.hostUserId,
                        "listingTitle" to newReservation.listingTitle,
                        "location" to newReservation.location,
                        "dates" to newReservation.dates,
                        "pricePaid" to newReservation.pricePaid,
                        "imageRes" to newReservation.imageRes,
                        "imageUriString" to (newReservation.imageUriString ?: ""),
                        "status" to newReservation.status,
                        "guestName" to newReservation.guestName,
                        "guestUserId" to newReservation.guestUserId,
                        "timestamp" to System.currentTimeMillis()
                    )
                    db.collection("reservations").document(resId).set(reservationMap)
                } catch (_: Exception) {}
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
            val currentUserId = FirebaseAuth.getInstance().currentUser?.uid ?: ""

            when {
                isHost && selectedTab == 0 -> HostReservationsScreen(
                    reservations = reservationsFeed.filter { reservation ->
                        reservation.hostUserId.equals(currentUserId, ignoreCase = true) ||
                                (currentUserId.isBlank() && reservation.hostUserId == "system_seed_1")
                    },
                    modifier = screenModifier
                )

                isHost && selectedTab == 1 -> HostListingsScreen(
                    listings = listingsFeed.filter { it.hostUserId.equals(currentUserId, ignoreCase = true) },
                    onAddListingClick = { isListYourSpaceOpen = true },
                    onListingClick = { listing -> selectedListingDetail = listing },
                    onWishlistToggle = {},
                    modifier = screenModifier
                )

                selectedTab == 0 -> ExploreScreen(
                    listings = listingsFeed,
                    isLoading = isLoadingListings,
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
