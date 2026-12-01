package ghoti.maedjyuk.app.aoc2026

class Day01(
    input: String,
) {
    companion object {
        private val descending: Comparator<Map.Entry<Int, Int>> = Comparator { a, b -> b.value - a.value }
        private val ascending: Comparator<Map.Entry<Int, Int>> = Comparator { a, b -> a.value - b.value }
    }

    private val data = input.lines().map(String::toInt)

    private fun List<Int>.sortByFrequency(comparator: Comparator<Map.Entry<Int, Int>>): List<Int> =
        this
            .fold(mutableMapOf<Int, Int>()) { acc, id ->
                acc[id] = acc.getOrDefault(id, 0) + 1
                acc
            }.entries
            .sortedWith(comparator)
            .map(Map.Entry<Int, Int>::key)

    fun solvePart1(): Int =
        data
            .sortByFrequency(descending)
            .take(3)
            .reduce(Int::times)

    fun solvePart2(): Int =
        data
            .sortByFrequency(ascending)
            .take(3)
            .reduce(Int::times)
}
