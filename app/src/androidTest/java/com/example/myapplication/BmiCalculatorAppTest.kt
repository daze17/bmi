package com.example.myapplication

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class BmiCalculatorAppTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun inputScreenRendersExpectedDefaultValues() {
        composeTestRule.onNodeWithText("BMI Calculator").assertIsDisplayed()
        composeTestRule.onNodeWithTag("height_value").assertTextEquals("150")
        composeTestRule.onNodeWithTag("weight_value").assertTextEquals("60")
        composeTestRule.onNodeWithTag("age_value").assertTextEquals("26")
    }

    @Test
    fun plusAndMinusButtonsUpdateWeightAndAge() {
        composeTestRule.onNodeWithTag("weight_increase").performClick()
        composeTestRule.onNodeWithTag("age_decrease").performClick()

        composeTestRule.onNodeWithTag("weight_value").assertTextEquals("61")
        composeTestRule.onNodeWithTag("age_value").assertTextEquals("25")
    }

    @Test
    fun calculateShowsResultAndRecalculateReturnsToInput() {
        composeTestRule.onNodeWithTag("calculate_button").performClick()

        composeTestRule.onNodeWithText("Your Result").assertIsDisplayed()
        composeTestRule.onNodeWithTag("bmi_value").assertTextEquals("26.7")

        composeTestRule.onNodeWithTag("recalculate_button").performClick()
        composeTestRule.onNodeWithTag("calculate_button").assertIsDisplayed()
        composeTestRule.onNodeWithTag("weight_value").assertTextEquals("60")
    }
}
