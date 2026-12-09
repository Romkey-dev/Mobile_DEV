package com.example.localtodo.data

/** Предоставляет операции сохранения через [dao]. */
class TaskRepository(private val dao: TaskDao) {
    val tasks = dao.getAll()

    /** Добавляет задачу с [title] и [category]. */
    suspend fun add(title: String, category: String) = dao.insert(Task(title, category))

    /** Обновляет [task]. */
    suspend fun update(task: Task) = dao.update(task)

    /** Удаляет [task]. */
    suspend fun delete(task: Task) = dao.delete(task)
}
