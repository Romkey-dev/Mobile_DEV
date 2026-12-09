package tasks

/**
 * Возвращает статистику по [input]. Для null и пустого ввода возвращает пустую карту.
 *
 * Строка из целых чисел обрабатывается как числовой список. Остальной ввод
 * разбивается на слова по пробельным символам.
 */
fun processUserInput(input: String?): Map<String, Any> {
    val text = input?.trim().orEmpty()
    if (text.isEmpty()) return emptyMap()

    val parts = text.split(',')
    val numbers = parts.mapNotNull { it.trim().toIntOrNull() }
    if (numbers.size == parts.size) {
        return mapOf(
            "sum" to numbers.sumOf(Int::toLong),
            "average" to numbers.average(),
            "count" to numbers.size,
            "sorted" to numbers.sorted()
        )
    }

    val words = text.split(Regex("\\s+"))
    return mapOf(
        "wordCount" to words.size,
        "longestWord" to words.maxBy { it.length },
        "charCount" to text.count { !it.isWhitespace() }
    )
}
