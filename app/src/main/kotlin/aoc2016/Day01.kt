package ghoti.maedjyuk.app.aoc2016

import ghoti.maedjyuk.app.utilities.Line
import ghoti.maedjyuk.app.utilities.Point2D
import ghoti.maedjyuk.app.utilities.getPointsExclusive
import ghoti.maedjyuk.app.utilities.intersect
import kotlin.math.absoluteValue

class Day01(
    input: String,
) {
    private enum class Turn {
        Left,
        Right,
        ;

        companion object {
            fun of(c: Char): Turn =
                when (c) {
                    'L' -> Left
                    'R' -> Right
                    else -> throw IllegalArgumentException("$c")
                }
        }
    }

    private val instructions =
        input
            .split(", ")
            .map { instruction -> Turn.of(instruction[0]) to instruction.drop(1).toInt() }

    private val startingLocation: Point2D = Point2D(0, 0)
    private val startingDirection: Point2D = Point2D.UP

    private val directions = listOf(Point2D.LEFT, Point2D.UP, Point2D.RIGHT, Point2D.DOWN)

    private fun Point2D.turn(t: Turn) =
        when (t) {
            Turn.Left -> {
                val nextDir = directions.indexOf(this) - 1
                if (nextDir < 0) directions.last() else directions[nextDir]
            }

            Turn.Right -> {
                val nextDir = directions.indexOf(this) + 1
                if (nextDir > directions.lastIndex) directions[0] else directions[nextDir]
            }
        }

    private operator fun Point2D.times(steps: Int): Point2D = Point2D(this.x * steps, this.y * steps)

    private fun List<Pair<Turn, Int>>.walk(
        startingLocation: Point2D,
        startingDirection: Point2D,
    ): List<Pair<Point2D, Point2D>> =
        runningFold(startingLocation to startingDirection) { (location, direction), (turn, steps) ->
            val nextDirection = direction.turn(turn)
            location + (nextDirection * steps) to nextDirection
        }

    private fun Point2D.distanceFrom(other: Point2D): Int = (this.x - other.x).absoluteValue + (this.y - other.y).absoluteValue

    fun solvePart1(): Int =
        instructions
            .walk(startingLocation, startingDirection)
            .last()
            .first
            .distanceFrom(startingLocation)

    fun solvePart2(): Int {
        val locations = instructions.walk(startingLocation, startingDirection)
        val visited = mutableSetOf<Line>()

        for (path in locations.zipWithNext { (start), (end) -> Line(start, end) }) {
            val intersectingLine =
                visited.firstOrNull { visitedPath ->
                    visitedPath
                        .getPointsExclusive()
                        .intersect(path.getPoints())
                        .isNotEmpty()
                }
            if (intersectingLine == null) {
                visited.add(path)
            } else {
                return intersectingLine
                    .intersect(path)
                    .first()
                    .distanceFrom(startingLocation)
            }
        }

        throw IllegalStateException("No Revisited Location")
    }
}
