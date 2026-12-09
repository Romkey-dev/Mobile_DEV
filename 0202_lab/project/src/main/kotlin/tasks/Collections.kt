package tasks

/**
 * Задачи по работе со списками и функциями высшего порядка.
 *
 * @author Ляхов Роман Андреевич
 * @version 1.0
 */
object Collections {
    /** Возвращает средний возраст [people] или 0.0 для пустого списка. */
    fun averageAge(people: List<Person>): Double =
        if (people.isEmpty()) 0.0 else people.map(Person::age).average()

    /** Группирует непустые [words] по первой букве в верхнем регистре. */
    fun groupByFirstLetter(words: List<String>): Map<Char, List<String>> =
        words.filter(String::isNotEmpty).groupBy { it.first().uppercaseChar() }

    /** Возвращает первое из самых длинных [words] или null для пустого списка. */
    fun findLongestWord(words: List<String>): String? = words.maxByOrNull { it.length }
}
