package com.example.profile.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profile.ui.theme.ProfileTheme

/** Показывает [name], [status] и количество подписчиков [followers]. */
@Composable
fun ProfileInfo(name: String, status: String, followers: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(name, style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
        Text(status, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
        Text("Подписчиков: $followers", style = MaterialTheme.typography.labelLarge)
    }
}

/** Предпросмотр имени, статуса и счётчика подписчиков. */
@Preview
@Composable
private fun ProfileInfoPreview() {
    ProfileTheme { ProfileInfo("Алексей Смирнов", "Занимаюсь мобильной разработкой", 128) }
}
