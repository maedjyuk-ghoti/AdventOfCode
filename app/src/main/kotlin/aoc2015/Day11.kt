package ghoti.maedjyuk.app.aoc2015

import ghoti.maedjyuk.app.utilities.takeWhileInclusive

class Day11(
    input: String,
) {
    private val data = input

    private fun String.increment(): String =
        when {
            this.isEmpty() -> "a"
            (last() == 'z') -> dropLast(1).increment() + "a"
            else -> dropLast(1) + (last() + 1)
        }

    private fun String.containsAStraight(): Boolean =
        windowed(3).any { window ->
            window[0] == (window[1] - 1) &&
                window[1] == (window[2] - 1)
        }

    private fun String.containsOnlyValidLetters(): Boolean = (this.toSet() intersect setOf('i', 'o', 'l')).isEmpty()

    private fun String.containsTwoPairs(): Boolean =
        withIndex()
            .asSequence()
            .windowed(2)
            // ensure pairs
            .filter { window -> window[0].value == window[1].value }
            // make sure indexes aren't duplicated
            .flatMap { window -> listOf(window[0].index, window[1].index) }
            .toSet()
            // if we have 4 or more left, then there are at least 2 different pairs
            .count() >= 4

    private fun String.isValid(): Boolean = containsAStraight() && containsOnlyValidLetters() && containsTwoPairs()

    fun solvePart1(): String =
        generateSequence(data) { password -> password.increment() }.takeWhileInclusive { password -> !password.isValid() }.last()

    fun solvePart2(): String =
        generateSequence("hepxxyzz") { password -> password.increment() }
            .drop(1)
            .takeWhileInclusive { password -> !password.isValid() }
            .last()
}
