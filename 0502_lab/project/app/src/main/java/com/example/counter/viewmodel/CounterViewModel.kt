package com.example.counter.viewmodel

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

internal val CounterSteps = listOf(1, 5, 10, 25)

/** Текущее значение, выбранный шаг, история и состояние загрузки. */
data class CounterState(
    val count: Int = 0,
    val step: Int = 1,
    val history: List<String> = emptyList(),
    val isLoading: Boolean = false
) {
    companion object {
        const val MaxValue = 100
    }
}

/** Управляет счётчиком и сохраняет его снимок в [savedState]. */
class CounterViewModel(private val savedState: SavedStateHandle) : ViewModel() {
    private val saved: Bundle? = savedState["counter"]
    private val mutableState = MutableStateFlow(
        CounterState(
            count = saved?.getInt("count") ?: 0,
            step = saved?.getInt("step", 1) ?: 1,
            history = saved?.getStringArrayList("history").orEmpty()
        )
    )
    val state = mutableState.asStateFlow()

    /** Увеличивает значение на выбранный шаг. */
    fun increment() = changeCount(state.value.count + state.value.step, "+")

    /** Уменьшает значение на выбранный шаг. */
    fun decrement() = changeCount(state.value.count - state.value.step, "−")

    /** Сбрасывает значение до нуля. */
    fun reset() = changeCount(0, "Сброс")

    /** Задаёт поддерживаемый шаг [step]. */
    fun setStep(step: Int) {
        val current = state.value
        if (!current.isLoading && step in CounterSteps && step != current.step) {
            save(current.copy(step = step, history = history(current, "Выбран шаг $step")))
        }
    }

    /** Имитирует загрузку значения 42 и публикует промежуточное состояние. */
    fun loadInitialValue() {
        val current = state.value
        if (current.isLoading) return
        mutableState.value = current.copy(isLoading = true)
        viewModelScope.launch {
            delay(1000)
            save(current.copy(count = 42, history = history(current, "Загрузка: 42")))
        }
    }

    private fun changeCount(value: Int, action: String) {
        val current = state.value
        if (current.isLoading) return
        val bounded = value.coerceIn(0, CounterState.MaxValue)
        if (bounded != current.count) {
            save(current.copy(count = bounded, history = history(current, "$action: ${current.count} → $bounded")))
        }
    }

    private fun history(current: CounterState, entry: String) = (listOf(entry) + current.history).take(6)

    private fun save(next: CounterState) {
        savedState["counter"] = Bundle().apply {
            putInt("count", next.count)
            putInt("step", next.step)
            putStringArrayList("history", ArrayList(next.history))
        }
        mutableState.value = next
    }
}
