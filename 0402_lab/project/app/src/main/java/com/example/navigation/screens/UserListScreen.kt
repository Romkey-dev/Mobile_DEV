package com.example.navigation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.navigation.components.UserCard
import com.example.navigation.data.SampleUsers
import com.example.navigation.data.User
import com.example.navigation.ui.theme.NavigationTheme

/** Показывает список [users] и передаёт выбранного пользователя в [onUserClick]. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserListScreen(users: List<User>, onUserClick: (User) -> Unit) {
    val listState = rememberLazyListState()
    Scaffold(topBar = { TopAppBar(title = { Text("Список пользователей") }) }) { padding ->
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(users, key = User::id) { user -> UserCard(user) { onUserClick(user) } }
        }
    }
}

/** Предпросмотр списка пользователей. */
@Preview(showBackground = true)
@Composable
private fun UserListPreview() {
    NavigationTheme { UserListScreen(SampleUsers) {} }
}
