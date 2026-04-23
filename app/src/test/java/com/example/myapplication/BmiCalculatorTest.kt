package com.example.myapplication

import org.junit.Assert.assertEquals
import org.junit.Test

class BmiCalculatorTest {
    @Test
    fun calculatesNormalBmiWithOneDecimalPrecision() {
        val result = calculateBmiResult(weightKg = 60, heightCm = 177)

        assertEquals("Normal", result.label)
        assertEquals("19.2", result.formattedValue)
        assertEquals("Your BMI is within the normal range.", result.differenceFromNormalRange)
    }

    @Test
    fun mapsUnderweightThreshold() {
        val result = calculateBmiResult(weightKg = 45, heightCm = 175)

        assertEquals("Underweight", result.label)
        assertEquals("3.8 BMI below normal range.", result.differenceFromNormalRange)
    }

    @Test
    fun mapsOverweightThreshold() {
        val result = calculateBmiResult(weightKg = 80, heightCm = 170)

        assertEquals("Overweight", result.label)
        assertEquals("2.8 BMI above normal range.", result.differenceFromNormalRange)
    }

    @Test
    fun mapsObeseThreshold() {
        val result = calculateBmiResult(weightKg = 110, heightCm = 170)

        assertEquals("Obese", result.label)
        assertEquals("13.2 BMI above normal range.", result.differenceFromNormalRange)
    }
}
