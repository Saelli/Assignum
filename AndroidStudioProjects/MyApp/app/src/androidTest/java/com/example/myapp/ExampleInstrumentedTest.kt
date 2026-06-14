package com.example.myapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation.compose.rememberNavController
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AppUITest {

    @get:Rule
    val composeTestRule = createComposeRule()

    // Test 1: Home screen displays greeting
    @Test
    fun homeScreen_displaysGreeting() {
        composeTestRule.setContent {
            MaterialTheme {
                HomeScreen(navController = rememberNavController())
            }
        }
        composeTestRule.onNodeWithText("Good Morning, Name").assertIsDisplayed()
    }

    // Test 2: Notifications button is visible on home screen
    @Test
    fun homeScreen_notificationsButtonExists() {
        composeTestRule.setContent {
            MaterialTheme {
                HomeScreen(navController = rememberNavController())
            }
        }
        composeTestRule.onNodeWithText("Notifications").assertIsDisplayed()
    }

    // Test 3: Notifications screen displays back button
    @Test
    fun notificationsScreen_backButtonExists() {
        composeTestRule.setContent {
            MaterialTheme {
                NotificationsScreen(navController = rememberNavController())
            }
        }
        composeTestRule.onNodeWithContentDescription("Back").assertIsDisplayed()
    }
}