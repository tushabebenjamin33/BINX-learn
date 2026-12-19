package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w412dp-h915dp-xxhdpi")
class MainActivityLaunchTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun welcomeBackToStart5kToPaymentScreenFlowWorks() {
        composeRule.waitForIdle()
        // Welcome back sign-in screen
        composeRule.onNodeWithText("B I N X").assertIsDisplayed()
        composeRule.onNodeWithText("Black. Gold. Beyond.").assertIsDisplayed()
        composeRule.onNodeWithTag("sign_in_button").performScrollTo().assertIsDisplayed()

        // Sign In -> Start with 5k Lesson 1
        composeRule.onNodeWithTag("sign_in_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Lesson 1").assertIsDisplayed()
        composeRule.onNodeWithText("Start with").assertIsDisplayed()
        composeRule.onNodeWithText("5k").assertIsDisplayed()
        composeRule.onNodeWithText("Unlock Sh. 5,000").assertIsDisplayed()

        // Tap Unlock Sh. 5,000 -> PaymentScreen with MTN & Airtel Money
        composeRule.onNodeWithTag("lesson_next_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText("Unlock Money Lessons").assertIsDisplayed()
        composeRule.onNodeWithText("Sh. 5,000").assertIsDisplayed()
        composeRule.onNodeWithText("MTN Mobile Money").assertIsDisplayed()
        composeRule.onNodeWithText("Airtel Money").assertIsDisplayed()
    }

    @Test
    fun earnTabDropshippingLockedRoutesToPaymentScreen() {
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("sign_in_button").performScrollTo().performClick()
        composeRule.waitForIdle()

        // Close Start with 5k intro -> Home -> Earn tab
        composeRule.onNodeWithTag("lesson_close_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("nav_tab_earn").performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithText("8 Ways with Your Phone").assertIsDisplayed()
        composeRule.onNodeWithTag("money_method_card_dropshipping").performScrollTo().performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithText("Unlock Money Lessons").assertIsDisplayed()
        composeRule.onNodeWithText("MTN Mobile Money").assertIsDisplayed()
        composeRule.onNodeWithText("Airtel Money").assertIsDisplayed()
    }
}
