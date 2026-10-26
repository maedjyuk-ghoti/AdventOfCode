package ghoti.maedjyuk.app.aoc2015

import kotlin.math.sqrt

class Day20(
    input: String,
) {
    private val data = input.toInt()

    private fun Int.getVisitingElves(): Set<Int> =
        (1..sqrt(this.toDouble()).toInt())
            .flatMap { factor -> if (this % factor == 0) listOf(factor, this / factor) else emptyList() }
            .toSet()

    fun solvePart1(): Int =
        generateSequence(1) { it + 1 }
            .first { houseNumber ->
                houseNumber
                    .getVisitingElves()
                    .sumOf { it * 10 } >= data
            }

    fun solvePart2(): Int =
        generateSequence(1) { it + 1 }
            .first { houseNumber ->
                houseNumber
                    .getVisitingElves()
                    .filter { elfNumber -> houseNumber / elfNumber <= 50 }
                    .sumOf { elfNumber -> elfNumber * 11 } >= data
            }
}
