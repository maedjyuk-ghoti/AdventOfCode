package ghoti.maedjyuk.app.aoc2016

class Day06(
    input: String,
) {
    private val data = input.lines()

    private fun List<String>.groupCharactersByColumn(): Map<Int, List<Char>> =
        fold(mutableMapOf<Int, List<Char>>()) { acc, line ->
            line.foldIndexed(acc) { index, acc, c ->
                acc[index] = acc.getOrDefault(index, emptyList()) + c
                acc
            }
        }.toMap()

    private fun List<Char>.countFrequency(): Map<Char, Int> =
        groupBy({ it }, { 1 })
            .mapValues { it.value.sum() }

    fun solvePart1(): String =
        data
            .groupCharactersByColumn()
            .entries
            .sortedBy { it.key }
            .joinToString(separator = "") { (_, values) ->
                values
                    .countFrequency()
                    .maxBy { it.value }
                    .key
                    .toString()
            }

    fun solvePart2(): String =
        data
            .groupCharactersByColumn()
            .entries
            .sortedBy { it.key }
            .joinToString(separator = "") { (_, values) ->
                values
                    .countFrequency()
                    .minBy { it.value }
                    .key
                    .toString()
            }
}
