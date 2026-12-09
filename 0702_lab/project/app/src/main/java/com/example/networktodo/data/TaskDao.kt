package com.example.networktodo.data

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
    suspend fun insert(task: Task): Long

    /** Удаляет [task] по ключу. */
    @Delete
    suspend fun delete(task: Task)

    /** Сохраняет текущее состояние [task]. */
    @Update
    suspend fun update(task: Task)

    /** Ищет импортированную задачу по [remoteId]. */
    @Query("SELECT * FROM tasks WHERE remoteId = :remoteId")
    suspend fun findRemote(remoteId: Int): Task?

    /** Записывает ID, который сервер вернул при демонстрационном POST. */
    @Query("UPDATE tasks SET postedId = :postedId WHERE id = :id")
    suspend fun setPostedId(id: Long, postedId: Int)

    /** Проверяет, удалил ли пользователь импортированную задачу с [remoteId]. */
    @Query("SELECT EXISTS(SELECT 1 FROM remote_deletions WHERE remoteId = :remoteId)")
    suspend fun isDeleted(remoteId: Int): Boolean

    /** Отмечает сетевую строку как удалённую локально. */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun rememberDeletion(deletion: RemoteDeletion)
}
