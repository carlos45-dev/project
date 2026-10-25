package com.example.project

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.project.ui.screens.ListYourSpaceScreen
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
                    onBackClick = {},
                    onListingSubmitted = {}
                )
            }
        }

        composeTestRule.onNodeWithText("List your space on alendoHome").assertIsDisplayed()
        composeTestRule.onNodeWithText("District of Malawi").assertIsDisplayed()
        composeTestRule.onNodeWithText("Publish Listing").assertIsDisplayed()
    }
}
