package com.example.navigation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.navigation.data.User

/** Показывает имя, контакты и описание [user]. */
@Composable
fun DetailCard(user: User) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(user.name, style = MaterialTheme.typography.headlineMedium)
            Text("Возраст: ${user.age}")
            Text("Город: ${user.city}")
            Text("Почта: ${user.email}")
            HorizontalDivider()
            Text(user.bio, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
