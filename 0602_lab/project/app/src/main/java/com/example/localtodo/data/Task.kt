package com.example.localtodo.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Строка списка задач, сохраняемая в Room. */
@Entity(tableName = "tasks")
data class Task(
    val title: String,
    val category: String = TaskCategories.first(),
    val isCompleted: Boolean = false,
    @PrimaryKey(autoGenerate = true) val id: Long = 0
)

internal val TaskCategories = listOf("Учёба", "Работа", "Личное")
