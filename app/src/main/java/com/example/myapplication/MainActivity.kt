package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Female
import androidx.compose.material.icons.rounded.Male
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.myapplication.ui.theme.ActionPink
import com.example.myapplication.ui.theme.ActiveCard
import com.example.myapplication.ui.theme.AppBackground
import com.example.myapplication.ui.theme.CardBackground
import com.example.myapplication.ui.theme.MutedText
import com.example.myapplication.ui.theme.ResultGreen
import com.example.myapplication.ui.theme.ResultRed
import com.example.myapplication.ui.theme.TitleBar
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.theme.ResultYellow

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                BmiCalculatorApp()
            }
        }
    }
}

private enum class BmiScreen {
    Input,
    Result
}

@Composable
fun BmiCalculatorApp(modifier: Modifier = Modifier) {
    var selectedGenderIndex by rememberSaveable { mutableIntStateOf(Gender.Male.ordinal) }
    var heightCm by rememberSaveable { mutableFloatStateOf(150f) }
    var weightKg by rememberSaveable { mutableIntStateOf(60) }
    var age by rememberSaveable { mutableIntStateOf(26) }
    var currentScreen by rememberSaveable { mutableStateOf(BmiScreen.Input) }
    var latestResult by remember { mutableStateOf(calculateBmiResult(weightKg, heightCm.toInt())) }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = AppBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AppBackground)
                .safeDrawingPadding()
        ) {
            TopTitleBar()
            when (currentScreen) {
                BmiScreen.Input -> InputScreen(
                    selectedGender = Gender.entries[selectedGenderIndex],
                    heightCm = heightCm,
                    weightKg = weightKg,
                    age = age,
                    onGenderSelected = { selectedGenderIndex = it.ordinal },
                    onHeightChanged = { heightCm = it },
                    onWeightChanged = { weightKg = (weightKg + it).coerceAtLeast(1) },
                    onAgeChanged = { age = (age + it).coerceAtLeast(1) },
                    onCalculate = {
                        latestResult = calculateBmiResult(weightKg, heightCm.toInt())
                        currentScreen = BmiScreen.Result
                    }
                )

                BmiScreen.Result -> ResultScreen(
                    result = latestResult,
                    onRecalculate = { currentScreen = BmiScreen.Input }
                )
            }
        }
    }
}

@Composable
private fun TopTitleBar() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = TitleBar,
        shape = RoundedCornerShape(bottomStart = 0.dp, bottomEnd = 0.dp, topStart = 26.dp, topEnd = 26.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 18.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "BMI Calculator",
                style = MaterialTheme.typography.titleLarge,
                color = Color.White
            )
        }
    }
}

@Composable
private fun InputScreen(
    selectedGender: Gender,
    heightCm: Float,
    weightKg: Int,
    age: Int,
    onGenderSelected: (Gender) -> Unit,
    onHeightChanged: (Float) -> Unit,
    onWeightChanged: (Int) -> Unit,
    onAgeChanged: (Int) -> Unit,
    onCalculate: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GenderCard(
                modifier = Modifier.weight(1f),
                label = "Male",
                icon = { Icon(Icons.Rounded.Male, contentDescription = null, modifier = Modifier.size(96.dp)) },
                selected = selectedGender == Gender.Male,
                onClick = { onGenderSelected(Gender.Male) },
                testTag = "gender_male"
            )
            GenderCard(
                modifier = Modifier.weight(1f),
                label = "Female",
                icon = { Icon(Icons.Rounded.Female, contentDescription = null, modifier = Modifier.size(96.dp)) },
                selected = selectedGender == Gender.Female,
                onClick = { onGenderSelected(Gender.Female) },
                testTag = "gender_female"
            )
        }
        HeightCard(
            heightCm = heightCm,
            onHeightChanged = onHeightChanged
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ValueAdjustCard(
                modifier = Modifier.weight(1f),
                title = "Weight",
                value = weightKg.toString(),
                valueTag = "weight_value",
                onDecrease = { onWeightChanged(-1) },
                onIncrease = { onWeightChanged(1) }
            )
            ValueAdjustCard(
                modifier = Modifier.weight(1f),
                title = "Age",
                value = age.toString(),
                valueTag = "age_value",
                onDecrease = { onAgeChanged(-1) },
                onIncrease = { onAgeChanged(1) }
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        ActionButton(
            text = "Calculate",
            onClick = onCalculate,
            testTag = "calculate_button"
        )
    }
}

@Composable
private fun ResultScreen(
    result: BmiResult,
    onRecalculate: () -> Unit
) {
    val resultColor = when (result.label) {
        "Normal" -> ResultGreen
        "Obese" -> ResultRed
        else -> ResultYellow
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Your Result",
            modifier = Modifier.padding(horizontal = 8.dp),
            style = MaterialTheme.typography.displayMedium,
            color = Color.White
        )
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 4.dp),
            colors = CardDefaults.cardColors(containerColor = CardBackground),
            shape = RoundedCornerShape(18.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 18.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = result.label,
                    color = resultColor,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(28.dp))
                Text(
                    text = result.formattedValue,
                    modifier = Modifier.testTag("bmi_value"),
                    color = Color.White,
                    style = MaterialTheme.typography.displayLarge
                )
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = result.differenceFromNormalRange,
                    modifier = Modifier.testTag("normal_range_difference"),
                    color = Color.White,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = result.interpretation,
                    color = MutedText,
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
            }
        }
        ActionButton(
            text = "Re - Calculate",
            onClick = onRecalculate,
            testTag = "recalculate_button"
        )
    }
}

@Composable
private fun GenderCard(
    modifier: Modifier = Modifier,
    label: String,
    icon: @Composable () -> Unit,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Card(
        modifier = modifier.testTag(testTag),
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = if (selected) ActiveCard else CardBackground),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(contentAlignment = Alignment.Center) {
                icon()
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                color = MutedText,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
private fun HeightCard(
    heightCm: Float,
    onHeightChanged: (Float) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Height",
                color = MutedText,
                style = MaterialTheme.typography.bodyLarge
            )
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = heightCm.toInt().toString(),
                    color = Color.White,
                    style = MaterialTheme.typography.displaySmall,
                    modifier = Modifier.testTag("height_value")
                )
                Text(
                    text = "cm",
                    color = Color.White,
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.padding(start = 2.dp, bottom = 8.dp)
                )
            }
            Slider(
                value = heightCm,
                onValueChange = onHeightChanged,
                valueRange = 120f..220f,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp),
                colors = SliderDefaults.colors(
                    thumbColor = ActionPink,
                    activeTrackColor = ActionPink,
                    inactiveTrackColor = Color.White
                )
            )
        }
    }
}

@Composable
private fun ValueAdjustCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    valueTag: String,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                color = MutedText,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = value,
                color = Color.White,
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.testTag(valueTag)
            )
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RoundActionButton(
                    symbol = "-",
                    onClick = onDecrease,
                    testTag = "${title.lowercase()}_decrease"
                )
                Spacer(modifier = Modifier.width(18.dp))
                RoundActionButton(
                    symbol = "+",
                    onClick = onIncrease,
                    testTag = "${title.lowercase()}_increase"
                )
            }
        }
    }
}

@Composable
private fun RoundActionButton(
    symbol: String,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        modifier = Modifier
            .size(42.dp)
            .shadow(8.dp, CircleShape)
            .testTag(testTag),
        shape = CircleShape,
        color = Color(0xFF8E8F9C)
    ) {
        IconButton(
            onClick = onClick,
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = symbol,
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ActionButton(
    text: String,
    onClick: () -> Unit,
    testTag: String
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .testTag(testTag),
        colors = CardDefaults.cardColors(containerColor = ActionPink),
        shape = RoundedCornerShape(bottomStart = 26.dp, bottomEnd = 26.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0E1021)
@Composable
private fun InputScreenPreview() {
    MyApplicationTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AppBackground)
        ) {
            TopTitleBar()
            InputScreen(
                selectedGender = Gender.Male,
                heightCm = 150f,
                weightKg = 60,
                age = 26,
                onGenderSelected = {},
                onHeightChanged = {},
                onWeightChanged = {},
                onAgeChanged = {},
                onCalculate = {}
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0E1021)
@Composable
private fun ResultScreenPreview() {
    MyApplicationTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(AppBackground)
        ) {
            TopTitleBar()
            ResultScreen(
                result = calculateBmiResult(60, 177),
                onRecalculate = {}
            )
        }
    }
}
