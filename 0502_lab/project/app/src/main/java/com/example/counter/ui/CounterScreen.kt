package com.example.counter.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.counter.ui.theme.LabTheme
import com.example.counter.viewmodel.CounterState
import com.example.counter.viewmodel.CounterSteps
import com.example.counter.viewmodel.CounterViewModel

/** Подписывается на состояние [model] и соединяет события экрана с ViewModel. */
@Composable
fun CounterRoute(model: CounterViewModel = viewModel()) {
    val state by model.state.collectAsStateWithLifecycle()
    CounterScreen(state, model::increment, model::decrement, model::reset, model::setStep, model::loadInitialValue)
}

/**
 * Рисует [state] и передаёт действия в [onIncrement], [onDecrement],
 * [onReset], [onStep] и [onLoad].
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CounterScreen(
    state: CounterState,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onReset: () -> Unit,
    onStep: (Int) -> Unit,
    onLoad: () -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Счётчик MVVM") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding)
                .verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Card(Modifier.fillMaxWidth()) {
                Column(
                    Modifier.fillMaxWidth().padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Текущее значение", style = MaterialTheme.typography.titleMedium)
                    AnimatedContent(state.count, label = "Изменение счётчика") { count ->
                        Text(count.toString(), style = MaterialTheme.typography.displayLarge)
                    }
                    Text("Диапазон: 0–${CounterState.MaxValue}")
                }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = onDecrement, enabled = !state.isLoading && state.count > 0, modifier = Modifier.weight(1f)) { Text("−") }
                Button(onClick = onIncrement, enabled = !state.isLoading && state.count < CounterState.MaxValue, modifier = Modifier.weight(1f)) { Text("+") }
            }
            Text("Шаг счёта", style = MaterialTheme.typography.titleMedium)
            Row(Modifier.fillMaxWidth().selectableGroup()) {
                CounterSteps.forEach { step ->
                    Row(
                        Modifier.weight(1f).selectable(
                            selected = state.step == step, enabled = !state.isLoading,
                            role = Role.RadioButton, onClick = { onStep(step) }
                        ).heightIn(min = 48.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        RadioButton(selected = state.step == step, onClick = null, enabled = !state.isLoading)
                        Text(step.toString())
                    }
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedButton(onClick = onReset, enabled = !state.isLoading) { Text("Сброс") }
                FilledTonalButton(onClick = onLoad, enabled = !state.isLoading) { Text("Загрузить 42") }
            }
            if (state.isLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
            Text("История действий", style = MaterialTheme.typography.titleMedium)
            if (state.history.isEmpty()) Text("Действий пока нет")
            state.history.forEach { entry ->
                Text(entry, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

/** Предпросмотр состояния счётчика с историей. */
@Preview(showBackground = true)
@Composable
private fun CounterPreview() {
    LabTheme { CounterScreen(CounterState(count = 17, step = 5), {}, {}, {}, {}, {}) }
}
