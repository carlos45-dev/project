package com.example.project

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.project.model.AirbnbSampleData
import com.example.project.ui.screens.ExploreScreen
import com.example.project.ui.theme.ProjectTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ExploreAndDistrictSearchTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testExploreScreenDisplaysMalawiAccommodations() {
        composeTestRule.setContent {
            ProjectTheme {
                ExploreScreen(
                    listings = AirbnbSampleData.sampleListings,
                    isLoading = false,
                    selectedCategoryId = "1",
                    searchQuery = "",
                    wishlistIds = emptySet(),
                    onCategorySelected = {},
                    onSearchBarClick = {},
                    onFilterClick = {},
                    onWishlistToggle = {},
                    onListingClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Start your search").assertIsDisplayed()
        composeTestRule.onNodeWithText("Stays in Lilongwe").assertIsDisplayed()
        composeTestRule.onNodeWithText("Stays in Mangochi").assertIsDisplayed()
    }

    @Test
    fun testExploreScreenDisplaysLoadingState() {
        composeTestRule.setContent {
            ProjectTheme {
                ExploreScreen(
                    listings = emptyList(),
                    isLoading = true,
                    selectedCategoryId = "1",
                    searchQuery = "",
                    wishlistIds = emptySet(),
                    onCategorySelected = {},
                    onSearchBarClick = {},
                    onFilterClick = {},
                    onWishlistToggle = {},
                    onListingClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Loading stays across Malawi...").assertIsDisplayed()
    }
}
