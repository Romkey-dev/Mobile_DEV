package com.example.navigation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.navigation.components.BackButton
import com.example.navigation.components.DetailCard
import com.example.navigation.data.SampleUsers
import com.example.navigation.data.User
import com.example.navigation.ui.theme.NavigationTheme

/** Показывает [user] и передаёт события возврата и редактирования в [onBack] и [onEdit]. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDetailScreen(user: User?, onBack: () -> Unit, onEdit: () -> Unit) {
    Scaffold(topBar = {
        TopAppBar(title = { Text("Профиль пользователя") }, navigationIcon = { BackButton(onBack) })
    }) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (user == null) {
                Text("Пользователь не найден")
            } else {
                DetailCard(user)
                Button(onClick = onEdit) { Text("Редактировать") }
            }
        }
    }
}

/** Предпросмотр детальной карточки пользователя. */
@Preview(showBackground = true)
@Composable
private fun UserDetailPreview() {
    NavigationTheme { UserDetailScreen(SampleUsers.first(), {}, {}) }
}
