package com.example.labs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.labs.ui.theme.LabsTheme

private const val StudentName = "Ляхов Роман Андреевич"
private const val StudentGroup = "ПИН-б-о-24-2"

/**
 * Отображает главный экран первого приложения на Jetpack Compose.
 *
 * @author Ляхов Роман Андреевич
 * @version 1.0
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LabsTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color(0xFFEAF2FF)
                ) { innerPadding ->
                    Greeting(
                        name = StudentName,
                        group = StudentGroup,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

/**
 * Показывает заголовок приложения, имя студента и учебную группу.
 *
 * @param name ФИО студента.
 * @param group Учебная группа студента.
 * @param modifier Модификатор для размещения экрана.
 */
@Composable
fun Greeting(name: String, group: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFEAF2FF))
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically)
    ) {
        Text(
            text = "Моё первое приложение",
            color = Color(0xFF152A48),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            text = name,
            color = Color(0xFF184B91),
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Группа $group",
            color = Color(0xFF405573),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
    }
}

/** Показывает экран с данными студента в предпросмотре Android Studio. */
@Preview(showBackground = true)
@Composable
private fun GreetingPreview() {
    LabsTheme {
        Greeting(name = StudentName, group = StudentGroup)
    }
}
