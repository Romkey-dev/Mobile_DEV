package com.example.navigation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.navigation.components.BackButton
import com.example.navigation.data.SampleUsers
import com.example.navigation.data.User
import com.example.navigation.ui.theme.NavigationTheme

/** Редактирует имя [user], вызывает [onBack] для отмены и [onSave] для сохранения. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserEditScreen(user: User, onBack: () -> Unit, onSave: (String) -> Unit) {
    var name by rememberSaveable(user.id) { mutableStateOf(user.name) }
    Scaffold(topBar = {
        TopAppBar(title = { Text("Редактирование") }, navigationIcon = { BackButton(onBack) })
    }) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).imePadding()
                .verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name, onValueChange = { name = it }, label = { Text("Имя") },
                singleLine = true, modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = { onSave(name.trim()) }, enabled = name.isNotBlank()) { Text("Сохранить") }
        }
    }
}

/** Предпросмотр формы редактирования имени. */
@Preview(showBackground = true)
@Composable
private fun UserEditPreview() {
    NavigationTheme { UserEditScreen(SampleUsers.first(), {}, {}) }
}
