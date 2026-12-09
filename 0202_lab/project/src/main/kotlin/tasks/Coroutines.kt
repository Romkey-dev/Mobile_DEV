package tasks

import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay

/**
 * Задачи по структурированной конкурентности.
 *
 * @author Ляхов Роман Андреевич
 * @version 1.0
 */
object Coroutines {
    /** Печатает [message], приостанавливается на [delayMs] миллисекунд и печатает итог. */
    suspend fun delayedPrint(message: String, delayMs: Long) {
        println(message)
        delay(delayMs)
        println("Готово!")
    }

    /** Запускает три задачи одновременно и возвращает результаты в порядке завершения. */
    suspend fun runParallelTasks(): List<String> = coroutineScope {
        val delays = listOf(1000L, 2000L, 3000L)
        val results = Channel<String>(capacity = delays.size)
        val tasks = delays.mapIndexed { index, delayMs ->
            async {
                delay(delayMs)
                results.send("Результат ${index + 1}")
            }
        }
        try {
            tasks.awaitAll()
            List(tasks.size) { results.receive() }
        } finally {
            results.cancel()
        }
    }
}
