package com.example.networktodo.network

import kotlinx.serialization.Serializable

/** Представление задачи в JSONPlaceholder. */
@Serializable
data class TaskDTO(val userId: Int, val id: Int, val title: String, val completed: Boolean)

/** Тело запроса создания задачи. */
@Serializable
data class NewTaskDTO(val title: String, val userId: Int = 1, val completed: Boolean = false)

/** Идентификатор задачи из ответа на POST. */
@Serializable
data class CreatedTaskDTO(val id: Int)
