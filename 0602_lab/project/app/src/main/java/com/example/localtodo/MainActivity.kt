package com.example.localtodo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.localtodo.data.AppDatabase
import com.example.localtodo.data.TaskRepository
import com.example.localtodo.ui.TaskRoute
import com.example.localtodo.ui.theme.LabTheme
import com.example.localtodo.viewmodel.TaskViewModel

/** Подключает локальный список задач к базе Room. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = TaskRepository(AppDatabase.getInstance(applicationContext).tasks())
        setContent {
            LabTheme(dynamicColor = false) {
                TaskRoute(viewModel(factory = TaskViewModel.factory(repository)))
            }
        }
    }
}
