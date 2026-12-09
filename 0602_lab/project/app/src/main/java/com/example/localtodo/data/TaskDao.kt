package com.example.localtodo.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

/** Операции записи и наблюдения за таблицей задач. */
@Dao
interface TaskDao {
    /** Наблюдает за задачами от новых к старым. */
    @Query("SELECT * FROM tasks ORDER BY id DESC")
    fun getAll(): Flow<List<Task>>

    /** Сохраняет новую [task]. */
    @Insert
    suspend fun insert(task: Task)

    /** Удаляет [task] по ключу. */
    @Delete
    suspend fun delete(task: Task)

    /** Сохраняет текущее состояние [task]. */
    @Update
    suspend fun update(task: Task)
}
