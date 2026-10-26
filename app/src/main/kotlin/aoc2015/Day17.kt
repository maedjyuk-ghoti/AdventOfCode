package ghoti.maedjyuk.app.aoc2015

class Day17(
    input: String,
) {
    private val containers: List<Int> = input.lines().map(String::toInt)

    private fun <T> List<T>.combinations(): List<List<T>> =
        if (isEmpty()) {
            listOf(emptyList())
        } else {
            drop(1)
                .combinations()
                .let { powerSetRest -> powerSetRest + powerSetRest.map { it + first() } }
        }

    fun solvePart1(): Int =
        containers
            .combinations()
            .count { it.sum() == 150 }

    fun solvePart2(): Int =
        containers
            .combinations()
            .filter { it.sum() == 150 }
            .groupBy({ it.size }, { it })
            .minBy { it.key }
            .value
            .count()
}
