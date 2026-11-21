package com.example.project.model

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.project.R

data class AirbnbCategory(
    val id: String,
    val name: String,
    val icon: ImageVector
)

data class Listing(
    val id: String,
    val title: String,
    val location: String,
    val distance: String,
    val dates: String,
    val pricePerNight: Int, // Price in MWK (Malawi Kwacha)
    val rating: Double,
    val reviewsCount: Int,
    val isGuestFavorite: Boolean = false,
    val category: String,
    val description: String,
    val hostName: String,
    val hostRating: Double,
    val bedrooms: Int,
    val beds: Int,
    val baths: Int,
    val maxGuests: Int,
    val amenities: List<String>,
    @DrawableRes val imageRes: Int,
    val imageSubtitle: String = "Lake & Mountain Views",
    val district: String = "Lilongwe",
    val imageUriString: String? = null,
    val hostEmail: String = "",
    val hostUserId: String = ""
)

data class TripReservation(
    val id: String,
    val listingId: String = "",
    val listingTitle: String,
    val location: String,
    val dates: String,
    val pricePaid: Int,
    @DrawableRes val imageRes: Int,
    val imageUriString: String? = null,
    val status: String = "Upcoming",
    val hostUserId: String = "",
    val guestName: String = "",
    val guestUserId: String = ""
)

data class ChatMessage(
    val id: String,
    val senderName: String,
    val lastMessage: String,
    val timestamp: String,
    val avatarColor: Color,
    val unread: Boolean = false
)

object AirbnbSampleData {

    val categories = listOf(
        AirbnbCategory("1", "Icons", Icons.Default.Star),
        AirbnbCategory("2", "Beachfront", Icons.Default.LocationOn),
        AirbnbCategory("3", "Cabins", Icons.Default.Home),
        AirbnbCategory("4", "OMG!", Icons.Default.Place),
        AirbnbCategory("5", "Trending", Icons.Default.DateRange),
        AirbnbCategory("6", "Mansions", Icons.Default.Home),
        AirbnbCategory("7", "Views", Icons.Default.LocationOn)
    )

    val sampleListings = listOf(
        // Lilongwe Listings
        Listing(
            id = "1",
            title = "Room in Lilongwe",
            location = "Area 10, Lilongwe",
            distance = "2 km from city center",
            dates = "Nov 12 – 17",
            pricePerNight = 55000,
            rating = 4.75,
            reviewsCount = 124,
            isGuestFavorite = true,
            category = "Trending",
            description = "Cozy executive room in Area 10, Lilongwe. Fully furnished with high-speed internet, solar power backup, air conditioning, and quiet garden surroundings.",
            hostName = "Chifundo Banda",
            hostRating = 4.95,
            bedrooms = 1,
            beds = 1,
            baths = 1,
            maxGuests = 2,
            amenities = listOf("Wifi", "Solar Backup", "Free Parking", "Air Conditioning", "Kitchen"),
            imageRes = R.drawable.bedroom,
            imageSubtitle = "Quiet Area 10 Residence",
            district = "Lilongwe"
        ),
        Listing(
            id = "2",
            title = "Room in Lilongwe",
            location = "Area 43, Lilongwe",
            distance = "5 km from city center",
            dates = "Nov 15 – 20",
            pricePerNight = 85000,
            rating = 5.00,
            reviewsCount = 88,
            isGuestFavorite = true,
            category = "Mansions",
            description = "Spacious modern suite in Area 43 diplomatic zone. Features private balcony, swimming pool access, security guard 24/7, and complimentary breakfast.",
            hostName = "Takondwa Mwale",
            hostRating = 5.0,
            bedrooms = 1,
            beds = 2,
            baths = 1,
            maxGuests = 2,
            amenities = listOf("Pool", "Breakfast Included", "Security 24/7", "Wifi", "Generator"),
            imageRes = R.drawable.bed,
            imageSubtitle = "Diplomatic Zone Suite",
            district = "Lilongwe"
        ),
        Listing(
            id = "3",
            title = "Garden Villa in Lilongwe",
            location = "Area 12, Lilongwe",
            distance = "3 km from city center",
            dates = "Dec 1 – 6",
            pricePerNight = 120000,
            rating = 4.92,
            reviewsCount = 64,
            isGuestFavorite = false,
            category = "Views",
            description = "Full 3-bedroom bungalow surrounded by lush tropical gardens in Area 12. Perfect for families, business travelers, or groups visiting Malawi.",
            hostName = "Kondwani Phiri",
            hostRating = 4.90,
            bedrooms = 3,
            beds = 4,
            baths = 2,
            maxGuests = 6,
            amenities = listOf("Private Garden", "Wifi", "Housekeeping", "Solar Power", "Gated Security"),
            imageRes = R.drawable.backyard,
            imageSubtitle = "Lush Tropical Garden Haven",
            district = "Lilongwe"
        ),

        // Lake Malawi & Cape Maclear Listings
        Listing(
            id = "4",
            title = "Lakeside Cottage in Cape Maclear",
            location = "Cape Maclear, Mangochi",
            distance = "Lake Malawi Front",
            dates = "Nov 20 – 25",
            pricePerNight = 95000,
            rating = 4.98,
            reviewsCount = 210,
            isGuestFavorite = true,
            category = "Beachfront",
            description = "Beachfront wooden cottage right on the golden sands of Lake Malawi in Cape Maclear National Park. Sunset views, kayaking, and clear turquoise waters.",
            hostName = "Limbani Kachingwe",
            hostRating = 4.99,
            bedrooms = 2,
            beds = 3,
            baths = 1,
            maxGuests = 4,
            amenities = listOf("Lake View", "Kayaks Included", "Wifi", "Beachfront", "BBQ Grill"),
            imageRes = R.drawable.bedroom2,
            imageSubtitle = "Golden Sand & Turquoise Water",
            district = "Mangochi"
        ),
        Listing(
            id = "5",
            title = "Nkhata Bay Eco Lodge",
            location = "Nkhata Bay, Northern Region",
            distance = "Lake Cliff Edge",
            dates = "Dec 5 – 10",
            pricePerNight = 65000,
            rating = 4.88,
            reviewsCount = 145,
            isGuestFavorite = false,
            category = "Cabins",
            description = "Eco-friendly cliffside wooden chalet overlooking the crystal-clear waters of Nkhata Bay. Direct lake swimming access, fresh tilapia fish meals, and hammock relaxation.",
            hostName = "Grace Nyirenda",
            hostRating = 4.89,
            bedrooms = 1,
            beds = 2,
            baths = 1,
            maxGuests = 3,
            amenities = listOf("Cliffside View", "Restaurant", "Wifi", "Snorkeling Equipment"),
            imageRes = R.drawable.backyard,
            imageSubtitle = "Cliffside Lake Sanctuary",
            district = "Nkhata Bay"
        ),

        // Blantyre Listings
        Listing(
            id = "6",
            title = "Room in Blantyre",
            location = "Sunnyside, Blantyre",
            distance = "1.5 km from CBD",
            dates = "Nov 18 – 22",
            pricePerNight = 70000,
            rating = 4.85,
            reviewsCount = 92,
            isGuestFavorite = true,
            category = "Icons",
            description = "Stylish modern room located in the prestigious Sunnyside neighborhood of Blantyre. Panoramic views of Michiru Mountain, solar electricity, and fast fiber internet.",
            hostName = "Chawanangwa Chirwa",
            hostRating = 4.92,
            bedrooms = 1,
            beds = 1,
            baths = 1,
            maxGuests = 2,
            amenities = listOf("Mountain View", "Fiber Wifi", "Solar Power", "Secure Parking"),
            imageRes = R.drawable.bedroom2,
            imageSubtitle = "Michiru Mountain Backdrop",
            district = "Blantyre"
        ),
        Listing(
            id = "7",
            title = "Executive Estate Mansion",
            location = "Nyambadwe, Blantyre",
            distance = "3 km from CBD",
            dates = "Dec 12 – 16",
            pricePerNight = 150000,
            rating = 4.96,
            reviewsCount = 82,
            isGuestFavorite = true,
            category = "Mansions",
            description = "Grand executive estate featuring expansive lawns, stone architecture, solar backup, private chef available, and scenic mountain views.",
            hostName = "Mwai Gondwe",
            hostRating = 4.96,
            bedrooms = 4,
            beds = 5,
            baths = 3,
            maxGuests = 8,
            amenities = listOf("Private Grounds", "Chef Available", "Solar Electricity", "Wifi"),
            imageRes = R.drawable.mansion,
            imageSubtitle = "Executive Mountain Mansion",
            district = "Blantyre"
        )
    )

    val sampleTrips = listOf(
        TripReservation(
            id = "t1",
            listingId = "1",
            listingTitle = "Room in Lilongwe",
            location = "Area 10, Lilongwe",
            dates = "Nov 12 – 17, 2026",
            pricePaid = 110000,
            imageRes = R.drawable.bedroom,
            status = "Confirmed",
            hostUserId = "system_seed_1",
            guestName = "Carlos Muleke"
        ),
        TripReservation(
            id = "t2",
            listingId = "4",
            listingTitle = "Lakeside Cottage in Cape Maclear",
            location = "Cape Maclear, Mangochi",
            dates = "Dec 20 – 25, 2026",
            pricePaid = 190000,
            imageRes = R.drawable.bedroom2,
            status = "Upcoming",
            hostUserId = "system_seed_2",
            guestName = "Guest Traveler"
        )
    )

    val sampleChats = listOf(
        ChatMessage(
            id = "m1",
            senderName = "Chifundo (Host)",
            lastMessage = "Muli Bwanji Carlos! We're excited to host you in Area 10 next week. Let us know if you need transport from Kamuzu International Airport!",
            timestamp = "10:42 AM",
            avatarColor = Color(0xFF0066CC),
            unread = true
        ),
        ChatMessage(
            id = "m2",
            senderName = "alendoHome Malawi Support",
            lastMessage = "Your reservation for Cape Maclear Lakeside Cottage is officially confirmed. Enjoy your stay in Mangochi!",
            timestamp = "Yesterday",
            avatarColor = Color(0xFF2196F3),
            unread = false
        ),
        ChatMessage(
            id = "m3",
            senderName = "Limbani Kachingwe",
            lastMessage = "The lake waters in Cape Maclear are crystal clear right now! Kayaks are ready for your arrival.",
            timestamp = "Oct 12",
            avatarColor = Color(0xFF4CAF50),
            unread = false
        )
    )
}
