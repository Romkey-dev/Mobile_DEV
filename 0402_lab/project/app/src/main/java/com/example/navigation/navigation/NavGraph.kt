package com.example.navigation.navigation

import android.widget.Toast
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.tween
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.navigation.data.SampleUsers
import com.example.navigation.screens.*

private const val ListRoute = "users"
private const val UserId = "userId"
private const val DetailRoute = "users/{$UserId}"
private const val EditRoute = "users/{$UserId}/edit"

/** Связывает список, карточку и редактор, сохраняет изменения при пересоздании Activity. */
@Composable
fun UserNavGraph() {
    val context = LocalContext.current
    val controller = rememberNavController()
    var names by rememberSaveable { mutableStateOf(ArrayList(SampleUsers.map { it.name })) }
    val users = SampleUsers.mapIndexed { index, user -> user.copy(name = names[index]) }
    val arguments = listOf(navArgument(UserId) { type = NavType.IntType })

    NavHost(
        navController = controller, startDestination = ListRoute,
        enterTransition = { fadeIn(tween(220)) },
        exitTransition = { fadeOut(tween(160)) },
        popEnterTransition = { fadeIn(tween(220)) },
        popExitTransition = { fadeOut(tween(160)) }
    ) {
        composable(ListRoute) {
            UserListScreen(users) { user ->
                Toast.makeText(context, "Открыт профиль: ${user.name}", Toast.LENGTH_SHORT).show()
                controller.navigate("users/${user.id}") { launchSingleTop = true }
            }
        }
        composable(DetailRoute, arguments = arguments) { entry ->
            val userId = entry.arguments?.getInt(UserId)
            val user = users.firstOrNull { it.id == userId }
            UserDetailScreen(
                user = user,
                onBack = { controller.popBackStack() },
                onEdit = { user?.let { controller.navigate("users/${it.id}/edit") } }
            )
        }
        composable(EditRoute, arguments = arguments) { entry ->
            val userId = entry.arguments?.getInt(UserId)
            val index = users.indexOfFirst { it.id == userId }
            if (index >= 0) {
                UserEditScreen(
                    user = users[index],
                    onBack = { controller.popBackStack() },
                    onSave = { updatedName ->
                        names = ArrayList(names).apply { set(index, updatedName) }
                        controller.popBackStack()
                    }
                )
            } else {
                UserDetailScreen(null, { controller.popBackStack() }, {})
            }
        }
    }
}
