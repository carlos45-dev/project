package com.example.project

import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.project.model.AirbnbSampleData
import com.example.project.ui.screens.HostListingsScreen
import com.example.project.ui.screens.HostReservationsScreen
import com.example.project.ui.screens.ListYourSpaceScreen
import com.example.project.ui.screens.ListingDetailScreen
import com.example.project.ui.theme.ProjectTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HostPostingAndBookingTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testListYourSpaceDisplaysMalawiDistrictsAndPublishButton() {
        composeTestRule.setContent {
            ProjectTheme {
                ListYourSpaceScreen(
                    userEmail = "carlos@alendohome.com",
                    userName = "Carlos Muleke",
                    onBackClick = {},
                    onListingSubmitted = {}
                )
            }
        }

        composeTestRule.onNodeWithText("List your space on alendoHome").assertIsDisplayed()
        composeTestRule.onNodeWithText("District of Malawi").assertIsDisplayed()
        composeTestRule.onNodeWithText("Publish Listing").assertIsDisplayed()
    }

    @Test
    fun testHostListingsScreenDisplaysMyListingsAndAddButton() {
        composeTestRule.setContent {
            ProjectTheme {
                HostListingsScreen(
                    listings = AirbnbSampleData.sampleListings,
                    onAddListingClick = {},
                    onListingClick = {},
                    onWishlistToggle = {}
                )
            }
        }

        composeTestRule.onNodeWithText("My Listings").assertIsDisplayed()
        composeTestRule.onNodeWithText("Add Listing").assertIsDisplayed()
    }

    @Test
    fun testHostReservationsScreenDisplaysGuestBookings() {
        composeTestRule.setContent {
            ProjectTheme {
                HostReservationsScreen(
                    reservations = AirbnbSampleData.sampleTrips,
                    modifier = Modifier
                )
            }
        }

        composeTestRule.onNodeWithText("Guest Reservations").assertIsDisplayed()
    }

    @Test
    fun testListingDetailScreenDisplaysReservationConfirmationForLoggedInUser() {
        val sampleListing = AirbnbSampleData.sampleListings.first()

        composeTestRule.setContent {
            ProjectTheme {
                ListingDetailScreen(
                    listing = sampleListing,
                    isWishlisted = false,
                    isLoggedIn = true,
                    onWishlistToggle = {},
                    onBackClick = {},
                    onRequireLogin = {},
                    onReserveConfirmed = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Reserve").performClick()
        composeTestRule.onNodeWithText("Reservation Confirmed!").assertIsDisplayed()
    }
}
