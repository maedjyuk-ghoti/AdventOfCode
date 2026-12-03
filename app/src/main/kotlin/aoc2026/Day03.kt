package ghoti.maedjyuk.app.aoc2026

import ghoti.maedjyuk.app.utilities.Point2D

class Day03(
    input: String,
) {
    private val trees: Set<Point2D> =
        input
            .lines()
            .flatMapIndexed { y, line ->
                line.mapIndexedNotNull { x, c ->
                    if (c == '#') Point2D(x, y) else null
                }
            }.toSet()

    private fun countTreeSquares(isValid: Point2D.() -> Boolean): Int =
        trees.sumOf { tree ->
            trees.count { otherTree ->
                val vector = (otherTree - tree)
                vector.isValid() &&
                    trees.contains(tree + Point2D(-vector.y, vector.x)) &&
                    trees.contains(tree + Point2D(vector.x - vector.y, vector.y + vector.x))
            }
        }

    fun solvePart1(): Int = countTreeSquares { x > 0 && y == 0 }

    fun solvePart2(): Int = countTreeSquares { x > 0 && y >= 0 }
}
