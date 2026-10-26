package ghoti.maedjyuk.app.aoc2015

import ghoti.maedjyuk.app.utilities.Point2D

class Day03(
    input: String,
) {
    private val data: List<Char> = input.toList()

    private fun getDirection(c: Char): Point2D =
        when (c) {
            '<' -> Point2D.LEFT
            '^' -> Point2D.UP
            '>' -> Point2D.RIGHT
            'v' -> Point2D.DOWN
            else -> throw IllegalArgumentException("Invalid input: $c")
        }

    private fun deliverPresents(directions: List<Char>): Set<Point2D> =
        directions
            .runningFold(Point2D(0, 0)) { previous, step -> previous + getDirection(step) }
            .toSet()

    fun solvePart1(): Int = deliverPresents(data).size

    fun solvePart2(): Int =
        data
            .windowed(size = 2, step = 2)
            .let { stepPairs -> listOf(stepPairs.map { it[0] }, stepPairs.map { it[1] }) }
            .map(::deliverPresents)
            .reduce { acc, map -> acc.plus(map) }
            .size
}
