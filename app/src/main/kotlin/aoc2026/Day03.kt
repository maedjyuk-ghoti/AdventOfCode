package ghoti.maedjyuk.app.aoc2026

import ghoti.maedjyuk.app.utilities.Point2D
import ghoti.maedjyuk.app.utilities.Rectangle
import ghoti.maedjyuk.app.utilities.get

class Day03(
    input: String,
) {
    private val data: List<List<Char>> = input.lines().map { line -> line.toList() }

    private fun Rectangle.generateSquaresFrom(corner: Point2D): Sequence<List<Point2D>> =
        generateSequence(corner + Point2D(1, 1)) { it + Point2D(1, 1) }
            .takeWhile { it in this.points() }
            .map { Rectangle.of(corner, it).corners() }

    private fun Rectangle.rotationsAroundTopLeft(): Sequence<List<Point2D>> =
        generateSequence(listOf(topLeft, topRight, bottomRight, bottomLeft)) { (tl, tr, br, bl) ->
            // Needs to be in clockwise rotation
            listOf(
                tl,
                tr + Point2D(-1, 1),
                br + Point2D(-2, 0),
                bl + Point2D(-1, -1),
            )
        }.takeWhile { (tl, _, _, bl) -> tl.y < bl.y }

    private fun Rectangle.generateSquaresWithRotationFrom(corner: Point2D): Sequence<List<Point2D>> =
        generateSequence(corner + Point2D(1, 1)) { it + Point2D(1, 1) }
            .takeWhile { it.y in this.y }
            .map { Rectangle.of(corner, it) }
            .flatMap { rectangle ->
                rectangle
                    .rotationsAroundTopLeft()
                    .takeWhile { it.last() in this.points() }
            }

    private fun List<List<Char>>.countTrees(squareGenerator: Rectangle.(Point2D) -> Sequence<List<Point2D>>): Int =
        Rectangle(indices, first().indices)
            .let { grid ->
                grid
                    .points()
                    .filter { this[it] == '#' }
                    .sumOf { point ->
                        grid
                            .squareGenerator(point)
                            .count { corners -> corners.all { corner -> this[corner] == '#' } }
                    }
            }

    fun solvePart1(): Int = data.countTrees { generateSquaresFrom(it) }

    fun solvePart2(): Int = data.countTrees { generateSquaresWithRotationFrom(it) }
}
