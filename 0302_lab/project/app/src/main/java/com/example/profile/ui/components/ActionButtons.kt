package com.example.profile.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.profile.ui.theme.ProfileTheme

/** Показывает состояние [subscribed] и передаёт нажатия в [onToggle] и [onReset]. */
@Composable
fun ActionButtons(subscribed: Boolean, onToggle: () -> Unit, onReset: () -> Unit) {
    val colors = MaterialTheme.colorScheme
    val background by animateColorAsState(
        if (subscribed) colors.tertiary else colors.primary, label = "Цвет кнопки подписки"
    )
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Button(
            onClick = onToggle,
            modifier = Modifier.weight(1f),
            colors = ButtonDefaults.buttonColors(
                containerColor = background,
                contentColor = if (subscribed) colors.onTertiary else colors.onPrimary
            )
        ) { Text(if (subscribed) "Отписаться" else "Подписаться") }
        OutlinedButton(onClick = onReset) { Text("Сброс") }
    }
}

/** Предпросмотр кнопок подписки и сброса. */
@Preview
@Composable
private fun ActionButtonsPreview() {
    ProfileTheme { ActionButtons(false, {}, {}) }
}
