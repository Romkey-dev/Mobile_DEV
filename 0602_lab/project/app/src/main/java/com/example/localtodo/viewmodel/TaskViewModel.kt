package com.example.localtodo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.localtodo.data.Task
import com.example.localtodo.data.TaskRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/** Доступные варианты сортировки. */
enum class TaskSort(val label: String) { Newest("Новые"), Alphabetical("А–Я"), Status("Статус") }

/** Поиск, категория и порядок отображения. */
data class TaskFilter(val query: String = "", val category: String? = null, val sort: TaskSort = TaskSort.Newest)

/** Преобразует поток из [repository] в состояние экрана и обрабатывает действия. */
class TaskViewModel(private val repository: TaskRepository) : ViewModel() {
    private val mutableFilter = MutableStateFlow(TaskFilter())
    val filter = mutableFilter.asStateFlow()
    private val mutableError = MutableStateFlow<String?>(null)
    val error = mutableError.asStateFlow()

    val tasks = combine(repository.tasks, filter) { tasks, current ->
        val matching = tasks.filter {
            it.title.contains(current.query.trim(), ignoreCase = true) &&
                (current.category == null || current.category == it.category)
        }
        when (current.sort) {
            TaskSort.Newest -> matching
            TaskSort.Alphabetical -> matching.sortedWith(compareBy(String.CASE_INSENSITIVE_ORDER) { it.title })
            TaskSort.Status -> matching.sortedBy { it.isCompleted }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** Применяет [query] к заголовкам. */
    fun search(query: String) = mutableFilter.update { it.copy(query = query) }

    /** Фильтрует по [category] или показывает все категории при null. */
    fun filterCategory(category: String?) = mutableFilter.update { it.copy(category = category) }

    /** Устанавливает [sort]. */
    fun sort(sort: TaskSort) = mutableFilter.update { it.copy(sort = sort) }

    /** Добавляет задачу с [title] и [category], пропуская пустые названия. */
    fun add(title: String, category: String) {
        if (title.isNotBlank()) write { repository.add(title.trim(), category) }
    }

    /** Изменяет заголовок и категорию у [task]. */
    fun edit(task: Task, title: String, category: String) {
        if (title.isNotBlank()) write { repository.update(task.copy(title = title.trim(), category = category)) }
    }

    /** Переключает выполненность [task]. */
    fun toggle(task: Task) = write { repository.update(task.copy(isCompleted = !task.isCompleted)) }

    /** Удаляет [task]. */
    fun delete(task: Task) = write { repository.delete(task) }

    /** Помечает сообщение об ошибке обработанным. */
    fun dismissError() { mutableError.value = null }

    private fun write(operation: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                operation()
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                mutableError.value = "Не удалось изменить список задач"
            }
        }
    }

    companion object {
        /** Создаёт ViewModel с [repository]. */
        fun factory(repository: TaskRepository) = viewModelFactory { initializer { TaskViewModel(repository) } }
    }
}
