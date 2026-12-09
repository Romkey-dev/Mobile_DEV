package tasks

/**
 * Задачи по базовому синтаксису Kotlin.
 *
 * @author Ляхов Роман Андреевич
 * @version 1.0
 */
object BasicSyntax {
    /** Возвращает приветствие с возрастом [age] пользователя [name] через десять лет. */
    fun greetUser(name: String, age: Int): String =
        "Привет, $name! Через 10 лет тебе будет ${age.toLong() + 10} лет."

    /** Возвращает время года по номеру [month] или сообщение об ошибке. */
    fun getSeason(month: Int): String = when (month) {
        12, 1, 2 -> "Зима"
        in 3..5 -> "Весна"
        in 6..8 -> "Лето"
        in 9..11 -> "Осень"
        else -> "Некорректный месяц"
    }

    /**
     * Возвращает факториал [n] или -1 для отрицательного аргумента.
     *
     * @throws IllegalArgumentException если результат не помещается в Long (n > 20).
     */
    fun factorial(n: Int): Long {
        require(n <= 20) { "Факториал $n не помещается в Long" }
        return if (n < 0) -1L else factorialTail(n, 1L)
    }

    /** Накапливает произведение хвостовой рекурсией. */
    private tailrec fun factorialTail(n: Int, accumulator: Long): Long =
        if (n <= 1) accumulator else factorialTail(n - 1, accumulator * n)
}
