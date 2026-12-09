package com.example.profile.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profile.data.User
import com.example.profile.ui.components.*
import com.example.profile.ui.theme.ProfileTheme

/**
 * Показывает профиль [user] и управляет именем, подпиской, счётчиком и темой.
 */
@Composable
fun ProfileScreen(user: User = User()) {
    var name by rememberSaveable(user.name) { mutableStateOf(user.name) }
    var subscribed by rememberSaveable { mutableStateOf(false) }
    var darkTheme by rememberSaveable { mutableStateOf(false) }
    val count = rememberSaveable { mutableIntStateOf(0) }
    val displayedName = name.ifBlank { user.name }

    ProfileTheme(darkTheme = darkTheme, dynamicColor = false) {
        Scaffold { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding)
                    .imePadding().verticalScroll(rememberScrollState()).padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("Профиль", Modifier.weight(1f), style = MaterialTheme.typography.headlineSmall)
                    Text("Тёмная тема", Modifier.padding(end = 8.dp))
                    Switch(checked = darkTheme, onCheckedChange = { darkTheme = it })
                }
                Avatar(displayedName, Modifier.size(120.dp))
                ProfileInfo(displayedName, user.status, user.followers + if (subscribed) 1 else 0)
                HorizontalDivider()
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Имя") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                ActionButtons(subscribed, { subscribed = !subscribed }, { name = user.name })
                HorizontalDivider()
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Text("Количество нажатий: ${count.intValue}", Modifier.weight(1f))
                    FilledTonalButton(onClick = { count.intValue++ }) { Text("+") }
                }
            }
        }
    }
}

/** Предпросмотр полного экрана профиля. */
@Preview(showBackground = true)
@Composable
private fun ProfileScreenPreview() = ProfileScreen()
