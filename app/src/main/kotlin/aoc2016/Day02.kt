package ghoti.maedjyuk.app.aoc2016

import ghoti.maedjyuk.app.utilities.Point2D

class Day02(
    input: String,
) {
    private val data = input.lines()
    private val keypad1: Map<Point2D, Char> =
        mapOf(
            Point2D(0, 0) to '1',
            Point2D(1, 0) to '2',
            Point2D(2, 0) to '3',
            Point2D(0, 1) to '4',
            Point2D(1, 1) to '5',
            Point2D(2, 1) to '6',
            Point2D(0, 2) to '7',
            Point2D(1, 2) to '8',
            Point2D(2, 2) to '9',
        )
    private val keypad2: Map<Point2D, Char> =
        mapOf(
            Point2D(2, 0) to '1',
            Point2D(1, 1) to '2',
            Point2D(2, 1) to '3',
            Point2D(3, 1) to '4',
            Point2D(0, 2) to '5',
            Point2D(1, 2) to '6',
            Point2D(2, 2) to '7',
            Point2D(3, 2) to '8',
            Point2D(4, 2) to '9',
            Point2D(1, 3) to 'A',
            Point2D(2, 3) to 'B',
            Point2D(3, 3) to 'C',
            Point2D(2, 4) to 'D',
        )

    private fun Char.toDirection(): Point2D =
        when (this) {
            'L' -> Point2D.LEFT
            'U' -> Point2D.UP
            'R' -> Point2D.RIGHT
            'D' -> Point2D.DOWN
            else -> throw IllegalArgumentException()
        }

    private fun Point2D.findNext(
        moves: List<Char>,
        validKeys: Set<Point2D>,
    ): Point2D =
        moves.fold(this) { button, dir ->
            val next = (button + dir.toDirection())
            if (validKeys.contains(next)) next else button
        }

    fun solvePart1(): String =
        data
            .runningFold(Point2D(1, 1)) { button, moves -> button.findNext(moves.toList(), keypad1.keys) }
            .drop(1)
            .map { keypad1.getValue(it) }
            .joinToString(separator = "")

    fun solvePart2(): String =
        data
            .runningFold(Point2D(0, 2)) { button, moves -> button.findNext(moves.toList(), keypad2.keys) }
            .drop(1)
            .map { keypad2.getValue(it) }
            .joinToString(separator = "")
}
