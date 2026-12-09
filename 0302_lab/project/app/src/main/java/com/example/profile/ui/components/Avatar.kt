package com.example.profile.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profile.ui.theme.ProfileTheme

/** Показывает инициалы из [name] в круге. [modifier] задаёт размер и положение. */
@Composable
fun Avatar(name: String, modifier: Modifier = Modifier) {
    val initials = remember(name) {
        name.trim().split(Regex("\\s+")).filter(String::isNotEmpty).take(2)
            .joinToString("") { it.first().uppercaseChar().toString() }
    }
    Box(
        modifier.background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(initials, color = MaterialTheme.colorScheme.onPrimaryContainer, style = MaterialTheme.typography.headlineLarge)
    }
}

/** Предпросмотр аватара. */
@Preview
@Composable
private fun AvatarPreview() {
    ProfileTheme { Avatar("Алексей Смирнов", Modifier.size(120.dp)) }
}
