package com.example.networktodo.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.networktodo.data.Task
import com.example.networktodo.data.TaskCategories
import com.example.networktodo.ui.theme.LabTheme
import com.example.networktodo.viewmodel.TaskFilter
import com.example.networktodo.viewmodel.TaskSort
import com.example.networktodo.viewmodel.TaskViewModel

/** Подписывается на список, фильтры и ошибки [model]. */
@Composable
fun TaskRoute(model: TaskViewModel) {
    val tasks by model.tasks.collectAsStateWithLifecycle()
    val filter by model.filter.collectAsStateWithLifecycle()
    val error by model.error.collectAsStateWithLifecycle()
    val network by model.network.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    LaunchedEffect(error) {
        error?.let {
            snackbar.showSnackbar(it)
            model.dismissError()
        }
    }
    TaskScreen(
        tasks, filter, snackbar, model::search, model::filterCategory, model::sort,
        model::add, model::toggle, model::delete, model::edit,
        networkHeader = {
            Text(network.status, style = MaterialTheme.typography.labelLarge)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = model::refresh, enabled = !network.loading) { Text("Обновить") }
                OutlinedButton(onClick = model::loadMore, enabled = !network.loading && network.hasMore) {
                    Text("Ещё задачи")
                }
            }
            if (network.loading) CircularProgressIndicator(Modifier.size(24.dp))
        }
    )
}

/**
 * Показывает [tasks], [filter] и [snackbar]. Поиск, фильтрация, сортировка,
 * добавление, выполнение, свайп и редактирование передаются в соответствующие обработчики.
 * [networkHeader] показывает действия и состояние сетевого слоя.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(
    tasks: List<Task>, filter: TaskFilter, snackbar: SnackbarHostState,
    onSearch: (String) -> Unit, onCategory: (String?) -> Unit, onSort: (TaskSort) -> Unit,
    onAdd: (String, String) -> Unit, onToggle: (Task) -> Unit, onDelete: (Task) -> Unit,
    onEdit: (Task, String, String) -> Unit,
    networkHeader: @Composable ColumnScope.() -> Unit = {}
) {
    var title by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf(TaskCategories.first()) }
    var editingId by rememberSaveable { mutableStateOf<Long?>(null) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Задачи: Room и Retrofit") }) },
        snackbarHost = { SnackbarHost(snackbar) }
    ) { padding ->
        LazyColumn(
            Modifier.fillMaxSize().padding(padding).imePadding(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item { Column(verticalArrangement = Arrangement.spacedBy(6.dp), content = networkHeader) }
            item {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = title, onValueChange = { title = it }, label = { Text("Новая задача") },
                        singleLine = true, modifier = Modifier.weight(1f)
                    )
                    Button(
                        enabled = title.isNotBlank(),
                        onClick = { onAdd(title, category); title = "" }
                    ) { Text("Добавить") }
                }
            }
            item { CategoryPicker(category) { category = it } }
            item {
                OutlinedTextField(
                    value = filter.query, onValueChange = onSearch, label = { Text("Поиск по названию") },
                    singleLine = true, modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    (listOf(null) + TaskCategories).forEach { value ->
                        FilterChip(
                            selected = filter.category == value, onClick = { onCategory(value) },
                            label = { Text(value ?: "Все") }
                        )
                    }
                }
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TaskSort.entries.forEach { sort ->
                        FilterChip(selected = filter.sort == sort, onClick = { onSort(sort) }, label = { Text(sort.label) })
                    }
                }
            }
            if (tasks.isEmpty()) item {
                Text("Задач нет", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            items(tasks, key = Task::id) { task ->
                TaskRow(task, { onToggle(task) }, { onDelete(task) }, { editingId = task.id })
            }
        }
    }
    tasks.firstOrNull { it.id == editingId }?.let { task ->
        EditTaskDialog(task, onDismiss = { editingId = null }) { updatedTitle, updatedCategory ->
            onEdit(task, updatedTitle, updatedCategory)
            editingId = null
        }
    }
}

/** Позволяет выбрать [category] через меню и передаёт выбор в [onChange]. */
@Composable
private fun CategoryPicker(category: String, onChange: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { expanded = true }) { Text("Категория: $category") }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            TaskCategories.forEach { item ->
                DropdownMenuItem(text = { Text(item) }, onClick = { onChange(item); expanded = false })
            }
        }
    }
}

/** Показывает [task], обрабатывает [onToggle], свайп [onDelete] и долгий клик [onEdit]. */
@Suppress("DEPRECATION")
@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
private fun TaskRow(task: Task, onToggle: () -> Unit, onDelete: () -> Unit, onEdit: () -> Unit) {
    val deleteCurrent by rememberUpdatedState(onDelete)
    val dismiss = rememberSwipeToDismissBoxState(
        confirmValueChange = { target ->
            if (target == SwipeToDismissBoxValue.EndToStart) deleteCurrent()
            false
        }
    )
    SwipeToDismissBox(
        state = dismiss,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            Box(Modifier.fillMaxSize().padding(horizontal = 16.dp), contentAlignment = Alignment.CenterEnd) {
                Text("Удалить", color = MaterialTheme.colorScheme.error)
            }
        }
    ) {
        Card(Modifier.fillMaxWidth().combinedClickable(onClick = {}, onLongClick = onEdit)) {
            Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = task.isCompleted, onCheckedChange = { onToggle() },
                    modifier = Modifier.semantics { contentDescription = "Выполнена: ${task.title}" }
                )
                Column(Modifier.weight(1f)) {
                    Text(task.title, style = MaterialTheme.typography.titleMedium)
                    Text(task.category, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                TextButton(onClick = onEdit, modifier = Modifier.semantics {
                    contentDescription = "Редактировать: ${task.title}"
                }) { Text("Изменить") }
            }
        }
    }
}

/** Редактирует [task]. Кнопки вызывают [onDismiss] или [onSave]. */
@Composable
private fun EditTaskDialog(task: Task, onDismiss: () -> Unit, onSave: (String, String) -> Unit) {
    var title by rememberSaveable(task.id) { mutableStateOf(task.title) }
    var category by rememberSaveable(task.id) { mutableStateOf(task.category) }
    AlertDialog(
        onDismissRequest = onDismiss, title = { Text("Редактирование задачи") },
        text = {
            Column {
                OutlinedTextField(title, { title = it }, label = { Text("Название") }, singleLine = true)
                CategoryPicker(category) { category = it }
            }
        },
        confirmButton = { TextButton(onClick = { onSave(title, category) }, enabled = title.isNotBlank()) { Text("Сохранить") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } }
    )
}

/** Предпросмотр списка с одной локальной задачей. */
@Preview(showBackground = true)
@Composable
private fun TaskPreview() {
    LabTheme {
        TaskScreen(listOf(Task("Подготовить отчёт", id = 1)), TaskFilter(), SnackbarHostState(),
            {}, {}, {}, { _, _ -> }, {}, {}, { _, _, _ -> })
    }
}
