package ghoti.maedjyuk.app.aoc2024

import ghoti.maedjyuk.app.utilities.Point2D
import ghoti.maedjyuk.app.utilities.findAll
import ghoti.maedjyuk.app.utilities.get
import ghoti.maedjyuk.app.utilities.set
import java.util.PriorityQueue

class Day16(
    input: String,
) {
    private val maze: List<CharArray> = input.lines().map { it.toCharArray() }

    private data class Location(
        val positions: List<Point2D>,
        val direction: Point2D,
    ) {
        fun position(): Point2D = positions.last()

        fun key(): Pair<Point2D, Point2D> = position() to direction

        fun step(): Location = copy(positions = positions + (position() + direction))

        fun clockwise(): Location =
            copy(
                direction =
                    when (direction) {
                        Point2D.LEFT -> Point2D.UP
                        Point2D.UP -> Point2D.RIGHT
                        Point2D.RIGHT -> Point2D.DOWN
                        Point2D.DOWN -> Point2D.LEFT
                        else -> throw IllegalArgumentException("Unknown direction $direction")
                    },
            )

        fun counterClockwise(): Location =
            copy(
                direction =
                    when (direction) {
                        Point2D.LEFT -> Point2D.DOWN
                        Point2D.UP -> Point2D.LEFT
                        Point2D.RIGHT -> Point2D.UP
                        Point2D.DOWN -> Point2D.RIGHT
                        else -> throw IllegalArgumentException("Unknown direction $direction")
                    },
            )
    }

    private fun List<CharArray>.shortestPath(
        start: Point2D,
        startDirection: Point2D,
        end: Point2D,
    ): Int {
        val queue =
            PriorityQueue<Pair<Location, Int>>(compareBy { it.second })
                .apply { add(Location(listOf(start), startDirection) to 0) }
        val seen = mutableMapOf<Pair<Point2D, Point2D>, Int>()

        while (queue.isNotEmpty()) {
            val (location, cost) = queue.poll()
            if (location.position() == end) {
                return cost
            } else if (seen.getOrDefault(location.key(), Int.MAX_VALUE) > cost) {
                seen[location.key()] = cost
                location.step().apply {
                    if (this@shortestPath[position()] != '#') {
                        queue.add(this to cost + 1)
                    }
                }
                queue.add(location.clockwise() to cost + 1000)
                queue.add(location.counterClockwise() to cost + 1000)
            }
        }
        throw IllegalStateException("No path to goal")
    }

    private fun List<CharArray>.duplicate(): List<CharArray> = this.map { it.copyOf() }

    private fun List<CharArray>.markUp(
        prev: Map<Point2D, Pair<Point2D, Point2D>?>,
        from: Point2D,
        to: Point2D,
    ): String {
        var (nextPosition, nextDirection) = prev[to]!!
        while (nextPosition != from) {
            this[nextPosition] =
                when (nextDirection) {
                    Point2D.LEFT -> '<'
                    Point2D.UP -> '^'
                    Point2D.RIGHT -> '>'
                    Point2D.DOWN -> 'v'
                    else -> throw IllegalStateException()
                }

            val next = prev[nextPosition]!!
            nextPosition = next.first
            nextDirection = next.second
        }
        return joinToString("\n") { it.joinToString("") }
    }

    fun solvePart1(): Int =
        maze.shortestPath(
            maze.findAll('S').first(),
            Point2D.RIGHT,
            maze.findAll('E').first(),
        )

    private fun traverseMazeWithPath(
        start: Point2D,
        direction: Point2D,
        end: Point2D,
    ): Int {
        val queue =
            PriorityQueue<Pair<Location, Int>>(compareBy { it.second })
                .apply { add(Location(listOf(start), direction) to 0) }
        val seen = mutableMapOf<Pair<Point2D, Point2D>, Int>()
        var costAtGoal: Int? = null
        val allSpotsInAllPaths: MutableSet<Point2D> = mutableSetOf()

        while (queue.isNotEmpty()) {
            val (location, cost) = queue.poll()

            if (costAtGoal != null && cost > costAtGoal) {
                return allSpotsInAllPaths.size
            } else if (location.position() == end) {
                costAtGoal = cost
                allSpotsInAllPaths.addAll(location.positions)
            } else if (seen.getOrDefault(location.key(), Int.MAX_VALUE) >= cost) {
                seen[location.key()] = cost
                location.step().apply {
                    if (maze[position()] != '#') {
                        queue.add(this to cost + 1)
                    }
                }
                queue.add(location.clockwise() to cost + 1000)
                queue.add(location.counterClockwise() to cost + 1000)
            }
        }
        return allSpotsInAllPaths.size
    }

    fun solvePart2(): Int =
        traverseMazeWithPath(
            maze.findAll('S').first(),
            Point2D.RIGHT,
            maze.findAll('E').first(),
        )
}
