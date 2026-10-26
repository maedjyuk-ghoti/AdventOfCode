package ghoti.maedjyuk.app.aoc2015

import ghoti.maedjyuk.app.utilities.Point2D
import ghoti.maedjyuk.app.utilities.Rectangle
import ghoti.maedjyuk.app.utilities.get
import ghoti.maedjyuk.app.utilities.set
import kotlin.collections.map

class Day18(
    input: String,
) {
    private val lightGrid: List<List<Char>> = input.lines().map { line -> line.toList() }
    private val grid: Rectangle = Rectangle.of(Point2D(0, 0), Point2D(100, 100))

    private fun List<List<Char>>.getNeighborOnCount(point: Point2D): Int =
        point
            .allNeighbors()
            .map { neighbor ->
                if (grid.contains(point)) {
                    if (this[neighbor] == '#') 1 else 0
                } else {
                    0
                }
            }.sum()

    private fun List<List<Char>>.update(): List<List<Char>> =
        mapIndexed { y, row ->
            row.mapIndexed { x, char ->

                val neighborOnCount = getNeighborOnCount(Point2D(x, y))
                when (char) {
                    '#' -> if (neighborOnCount in 2..3) '#' else '.'
                    '.' -> if (neighborOnCount == 3) '#' else '.'
                    else -> throw IllegalStateException()
                }
            }
        }

    private fun List<List<Char>>.turnOnCorners(): List<List<Char>> {
        val newLightGrid = toMutableList().map { row -> row.toMutableList() }
        grid.corners().forEach { point -> newLightGrid[point] = '#' }
        return newLightGrid.toList().map { row -> row.toList() }
    }

    fun solvePart1(): Int =
        generateSequence(lightGrid) { lights -> lights.update() }
            .drop(1)
            .take(100)
            .last()
            .sumOf { row -> row.count { it == '#' } }

    fun solvePart2(): Int =
        generateSequence(lightGrid.turnOnCorners()) { lights -> lights.update().turnOnCorners() }
            .drop(1)
            .take(100)
            .last()
            .sumOf { row -> row.count { it == '#' } }
}
