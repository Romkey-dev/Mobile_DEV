import kotlinx.coroutines.runBlocking
import tasks.BasicSyntax
import tasks.Collections
import tasks.Coroutines
import tasks.NullSafety
import tasks.Person
import tasks.processUserInput
import kotlin.time.measureTime

/** Запускает примеры из методички и проверяет основные и граничные случаи. */
fun main() {
    println("=== Лабораторная работа № 2. Основы Kotlin ===")

    println("\n--- Блок 1. Базовый синтаксис ---")
    val greeting = BasicSyntax.greetUser("Анна", 25)
    check(greeting == "Привет, Анна! Через 10 лет тебе будет 35 лет.")
    println(greeting)
    check(BasicSyntax.getSeason(3) == "Весна")
    check(BasicSyntax.getSeason(12) == "Зима")
    check(BasicSyntax.getSeason(6) == "Лето")
    check(BasicSyntax.getSeason(11) == "Осень")
    check(BasicSyntax.getSeason(13) == "Некорректный месяц")
    println("Месяц 3 → ${BasicSyntax.getSeason(3)}")
    check(BasicSyntax.factorial(5) == 120L)
    check(BasicSyntax.factorial(0) == 1L)
    check(BasicSyntax.factorial(-3) == -1L)
    check(BasicSyntax.factorial(20) == 2_432_902_008_176_640_000L)
    check(runCatching { BasicSyntax.factorial(21) }.exceptionOrNull() is IllegalArgumentException)
    println("5! = ${BasicSyntax.factorial(5)}, 0! = ${BasicSyntax.factorial(0)}")

    println("\n--- Блок 2. Null-безопасность ---")
    check(NullSafety.parseIntSafe("123") == 123)
    check(NullSafety.parseIntSafe("abc") == null)
    check(NullSafety.parseIntSafe(null) == null)
    check(NullSafety.parseIntSafe("2147483648") == null)
    println("Преобразование: 123 → ${NullSafety.parseIntSafe("123")}, abc → ${NullSafety.parseIntSafe("abc")}")
    val doubled = NullSafety.filterNonNullAndDouble(listOf(1, null, 3, null, 5))
    check(doubled == listOf(2, 6, 10))
    println("Удвоенные числа: $doubled")

    println("\n--- Блок 3. Коллекции ---")
    val people = listOf(Person("Анна", 25), Person("Иван", 30), Person("Мария", 35))
    val average = Collections.averageAge(people)
    check(average == 30.0 && Collections.averageAge(emptyList()) == 0.0)
    val groups = Collections.groupByFirstLetter(listOf("apple", "Apricot", "banana", ""))
    check(groups == mapOf('A' to listOf("apple", "Apricot"), 'B' to listOf("banana")))
    val longest = Collections.findLongestWord(listOf("apple", "banana", "pineapple"))
    check(longest == "pineapple" && Collections.findLongestWord(emptyList()) == null)
    println("Средний возраст: $average")
    println("Группы: $groups")
    println("Самое длинное слово: $longest")

    println("\n--- Блок 4. Корутины ---")
    runBlocking {
        Coroutines.delayedPrint("Начинаем...", 2000L)
        val elapsed = measureTime {
            val results = Coroutines.runParallelTasks()
            check(results == listOf("Результат 1", "Результат 2", "Результат 3"))
            results.forEach(::println)
        }
        println("Время выполнения трёх задач: ${elapsed.inWholeMilliseconds} мс")
    }

    println("\n--- Дополнительное задание ---")
    val numbers = processUserInput("3,1,2,5,4")
    check(numbers == mapOf("sum" to 15L, "average" to 3.0, "count" to 5, "sorted" to listOf(1, 2, 3, 4, 5)))
    val text = processUserInput("Kotlin   для Android")
    check(text == mapOf("wordCount" to 3, "longestWord" to "Android", "charCount" to 16))
    check(processUserInput(null).isEmpty() && processUserInput("   ").isEmpty())
    println(numbers)
    println(text)
    println("\nВсе проверки пройдены.")
}
