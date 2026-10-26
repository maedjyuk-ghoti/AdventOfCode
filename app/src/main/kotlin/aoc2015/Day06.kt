package ghoti.maedjyuk.app.aoc2015

import ghoti.maedjyuk.app.utilities.Point2D
import ghoti.maedjyuk.app.utilities.Rectangle
import ghoti.maedjyuk.app.utilities.get
import ghoti.maedjyuk.app.utilities.set
import kotlin.math.max

class Day06(
    input: String,
) {
    private val data: List<String> = input.lines()

    private fun String.getActionStr(): String = takeWhile { !it.isDigit() }.trim()

    private fun String.getStart(): Point2D =
        dropWhile { !it.isDigit() }
            .takeWhile { it != ' ' }
            .split(',')
            .let { Point2D(it[0].toInt(), it[1].toInt()) }

    private fun String.getThrough(): Point2D =
        takeLastWhile { it != ' ' }
            .split(',')
            .let { Point2D(it[0].toInt(), it[1].toInt()) }

    private fun List<MutableList<Int>>.executeInstruction(
        instruction: String,
        actionStrToFunc: Map<String, (Int) -> Int>,
    ): List<MutableList<Int>> {
        val action = actionStrToFunc[instruction.getActionStr()] ?: throw IllegalArgumentException("Invalid action: $instruction")
        val rectangle = Rectangle.of(instruction.getStart(), instruction.getThrough())

        return rectangle
            .points()
            .fold(this) { grid, point ->
                grid[point] = action(this[point]!!)
                grid
            }
    }

    fun solvePart1(): Int =
        data
            .fold(List(1000) { MutableList(1000) { 0 } }) { acc, instruction ->
                acc.executeInstruction(
                    instruction,
                    mapOf(
                        "turn on" to { _: Int -> 1 },
                        "turn off" to { _: Int -> 0 },
                        "toggle" to { i: Int -> if (i == 0) 1 else 0 },
                    ),
                )
            }.sumOf { line -> line.count { it != 0 } }

    fun solvePart2(): Int =
        data
            .fold(List(1000) { MutableList(1000) { 0 } }) { acc, instruction ->
                acc.executeInstruction(
                    instruction,
                    mapOf(
                        "turn on" to { i: Int -> i + 1 },
                        "turn off" to { i: Int -> max(i - 1, 0) },
                        "toggle" to { i: Int -> i + 2 },
                    ),
                )
            }.sumOf { line -> line.sumOf { it } }
}
