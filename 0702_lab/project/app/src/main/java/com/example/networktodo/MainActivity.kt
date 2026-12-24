package com.example.networktodo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.networktodo.data.AppDatabase
import com.example.networktodo.data.TaskRepository
import com.example.networktodo.network.NetworkClient
import com.example.networktodo.ui.TaskRoute
import com.example.networktodo.ui.theme.LabTheme
import com.example.networktodo.viewmodel.TaskViewModel

/** Подключает экран к Room и сетевому репозиторию. */
class MainActivity : ComponentActivity() {
    /** Создаёт зависимости приложения и запускает интерфейс Compose. */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = TaskRepository(
            AppDatabase.getInstance(applicationContext),
            NetworkClient.create(applicationContext),
            getSharedPreferences("todo-cache", MODE_PRIVATE)
        )
        setContent {
            LabTheme(dynamicColor = false) {
                TaskRoute(viewModel(factory = TaskViewModel.factory(repository)))
            }
        }
    }
}
