package com.example.project

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.project.ui.screens.ProfileScreen
import com.example.project.ui.screens.SignInSignUpScreen
import com.example.project.ui.theme.ProjectTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AuthenticationAndRoleTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun testSignInSignUpScreenDisplaysTabsAndRoleSelector() {
        composeTestRule.setContent {
            ProjectTheme {
                SignInSignUpScreen(
                    onDismiss = {},
                    onSuccessfulAuth = { _, _, _ -> }
                )
            }
        }

        composeTestRule.onNodeWithText("Welcome to alendoHome").assertIsDisplayed()
        composeTestRule.onNodeWithText("Log In").assertIsDisplayed()
        composeTestRule.onNodeWithText("Sign Up").assertIsDisplayed()
        composeTestRule.onNodeWithText("Account Role").assertIsDisplayed()

        // Switch to Sign Up tab
        composeTestRule.onNodeWithText("Sign Up").performClick()
        composeTestRule.onNodeWithText("Full Name").assertIsDisplayed()
    }

    @Test
    fun testGuestProfileScreenDisplaysUserInfo() {
        composeTestRule.setContent {
            ProjectTheme {
                ProfileScreen(
                    isLoggedIn = true,
                    userName = "Carlos Muleke",
                    userEmail = "carlos@example.com",
                    userRole = "Guest",
                    onLoginClick = {},
                    onLogoutClick = {},
                    onBecomeHostClick = {},
                    onListYourSpaceClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Profile").assertIsDisplayed()
        composeTestRule.onNodeWithText("Carlos Muleke").assertIsDisplayed()
    }
}
