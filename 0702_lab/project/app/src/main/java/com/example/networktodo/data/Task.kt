package com.example.networktodo.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/** Задача Room. [remoteId] связывает импортированную строку с ответом API. */
@Entity(tableName = "tasks", indices = [Index(value = ["remoteId"], unique = true)])
data class Task(
    val title: String,
    val category: String = TaskCategories.first(),
    val isCompleted: Boolean = false,
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val remoteId: Int? = null,
    val postedId: Int? = null,
    val changedLocally: Boolean = false
)

/** Запоминает локальное удаление импортированной строки. */
@Entity(tableName = "remote_deletions")
data class RemoteDeletion(@PrimaryKey val remoteId: Int)

internal val TaskCategories = listOf("Учёба", "Работа", "Личное", "Из сети")
