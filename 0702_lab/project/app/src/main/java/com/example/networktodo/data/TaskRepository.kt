package com.example.networktodo.data

import android.content.SharedPreferences
import androidx.room.withTransaction
import com.example.networktodo.network.ApiService
import com.example.networktodo.network.NewTaskDTO
import kotlinx.coroutines.delay
import retrofit2.HttpException
import java.io.IOException

/** Хранит список в [database] и согласует кеш с источником [api]. */
class TaskRepository(
    private val database: AppDatabase,
    private val api: ApiService,
    private val cache: SharedPreferences
) {
    private val dao = database.tasks()
    val tasks = dao.getAll()
    val hasMore: Boolean get() = cache.getBoolean("hasMore", true)

    /** Сообщает, старше ли последнее успешное обновление пяти минут. */
    fun cacheExpired(): Boolean =
        System.currentTimeMillis() - cache.getLong("lastRefresh", 0) !in 0L until 300_000L

    /** Загружает первую либо следующую страницу и обновляет записи Room одной транзакцией. */
    suspend fun fetchTasksFromNetwork(reset: Boolean): Int {
        val page = if (reset) 1 else cache.getInt("nextPage", 1)
        val rows = retryRead { api.getTasks(page, 20) }
        database.withTransaction {
            for (row in rows) {
                if (dao.isDeleted(row.id)) continue
                val existing = dao.findRemote(row.id)
                when {
                    existing == null -> dao.insert(
                        Task(row.title, "Из сети", row.completed, remoteId = row.id)
                    )
                    !existing.changedLocally -> dao.update(existing.copy(title = row.title, isCompleted = row.completed))
                }
            }
        }
        cache.edit().apply {
            putInt("nextPage", page + 1)
            putBoolean("hasMore", rows.size == 20)
            if (reset) putLong("lastRefresh", System.currentTimeMillis())
        }.apply()
        return rows.size
    }

    /** Сохраняет локальную задачу, затем отправляет демонстрационный POST. */
    suspend fun add(title: String, category: String) {
        val id = dao.insert(Task(title, category))
        val created = api.createTask(NewTaskDTO(title))
        dao.setPostedId(id, created.id)
    }

    /** Сохраняет изменение [task] в Room. */
    suspend fun update(task: Task) = dao.update(task.copy(changedLocally = true))

    /** Удаляет [task] локально и передаёт удаление серверу, если известен его ID. */
    suspend fun delete(task: Task) {
        database.withTransaction {
            task.remoteId?.let { dao.rememberDeletion(RemoteDeletion(it)) }
            dao.delete(task)
        }
        (task.remoteId ?: task.postedId)?.let { api.deleteTask(it).close() }
    }

    /** Повторяет запрос чтения [request] при временных ошибках сети. */
    private suspend fun <T> retryRead(request: suspend () -> T): T {
        repeat(2) { attempt ->
            try {
                return request()
            } catch (failure: HttpException) {
                if (failure.code() !in 500..599 && failure.code() !in listOf(408, 429)) throw failure
            } catch (_: IOException) {
                // A failed read can be retried without duplicating writes.
            }
            delay(300L * (attempt + 1))
        }
        return request()
    }
}
