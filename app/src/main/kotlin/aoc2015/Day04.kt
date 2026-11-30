package ghoti.maedjyuk.app.aoc2015

import ghoti.maedjyuk.app.utilities.md5

class Day04(
    input: String,
) {
    private val data: String = input

    fun solvePart1(): Int = generateSequence(0) { it + 1 }.first { modifier -> "$data$modifier".md5().take(5) == "0".repeat(5) }

    fun solvePart2(): Int = generateSequence(0) { it + 1 }.first { modifier -> "$data$modifier".md5().take(6) == "0".repeat(6) }
}
