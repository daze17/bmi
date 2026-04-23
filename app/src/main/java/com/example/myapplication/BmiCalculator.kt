package com.example.myapplication

import java.util.Locale
import kotlin.math.pow

enum class Gender {
    Male,
    Female
}

data class BmiResult(
    val value: Float,
    val label: String,
    val differenceFromNormalRange: String,
    val interpretation: String
) {
    val formattedValue: String
        get() = String.format(Locale.US, "%.1f", value)
}

fun calculateBmiResult(weightKg: Int, heightCm: Int): BmiResult {
    val heightMeters = heightCm / 100f
    val bmiValue = weightKg / heightMeters.pow(2)

    return when {
        bmiValue < 18.5f -> BmiResult(
            value = bmiValue,
            label = "Underweight",
            differenceFromNormalRange = "${formatBmiDelta(18.5f - bmiValue)} BMI below normal range.",
            interpretation = "You Have a Lower Than Normal Body Weight."
        )

        bmiValue < 25f -> BmiResult(
            value = bmiValue,
            label = "Normal",
            differenceFromNormalRange = "Your BMI is within the normal range.",
            interpretation = "You Have a Normal Body Weight, Good Job."
        )

        bmiValue < 30f -> BmiResult(
            value = bmiValue,
            label = "Overweight",
            differenceFromNormalRange = "${formatBmiDelta(bmiValue - 24.9f)} BMI above normal range.",
            interpretation = "You Have a Higher Than Normal Body Weight."
        )

        else -> BmiResult(
            value = bmiValue,
            label = "Obese",
            differenceFromNormalRange = "${formatBmiDelta(bmiValue - 24.9f)} BMI above normal range.",
            interpretation = "Your BMI Is in the Obese Range."
        )
    }
}

private fun formatBmiDelta(delta: Float): String = String.format(Locale.US, "%.1f", delta)
