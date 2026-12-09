package tasks

/**
 * Задачи на обработку nullable-значений.
 *
 * @author Ляхов Роман Андреевич
 * @version 1.0
 */
object NullSafety {
    /** Преобразует [str] в Int и возвращает null при отсутствии корректного числа. */
    fun parseIntSafe(str: String?): Int? = str?.toIntOrNull()

    /** Удаляет null из [list] и удваивает оставшиеся числа. */
    fun filterNonNullAndDouble(list: List<Int?>): List<Int> =
        list.filterNotNull().map { it * 2 }
}
