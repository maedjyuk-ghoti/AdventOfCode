package ghoti.maedjyuk.app.aoc2016

import ghoti.maedjyuk.app.utilities.Rectangle
import ghoti.maedjyuk.app.utilities.get
import ghoti.maedjyuk.app.utilities.set
import kotlin.collections.forEachIndexed
import kotlin.collections.map

class Day08(
    input: String,
) {
    private sealed interface Instruction {
        data class Rect(
            val x: Int,
            val y: Int,
        ) : Instruction {
            companion object {
                fun parse(line: String): Rect {
                    val (x, y) = line.substringAfterLast(' ').split('x').map(String::toInt)
                    return Rect(x, y)
                }
            }
        }

        data class RotateRow(
            val y: Int,
            val steps: Int,
        ) : Instruction {
            companion object {
                fun parse(line: String): RotateRow {
                    val (y, steps) = line.substringAfterLast("y=").split(" by ").map(String::toInt)
                    return RotateRow(y, steps)
                }
            }
        }

        data class RotateColumn(
            val x: Int,
            val steps: Int,
        ) : Instruction {
            companion object {
                fun parse(line: String): RotateColumn {
                    val (x, steps) = line.substringAfterLast("x=").split(" by ").map(String::toInt)
                    return RotateColumn(x, steps)
                }
            }
        }

        companion object {
            fun parse(line: String): Instruction =
                when {
                    line.contains("rect") -> Rect.parse(line)
                    line.contains("rotate row") -> RotateRow.parse(line)
                    line.contains("rotate column") -> RotateColumn.parse(line)
                    else -> throw IllegalArgumentException("Unexpected line $line")
                }
        }
    }

    private val instructions = input.lines().map { line -> Instruction.parse(line) }

    private val screen = Rectangle(0..49, 0..5)
    private val screenVals: MutableList<MutableList<Char>> = MutableList(6) { MutableList(50) { '.' } }

    private fun MutableList<MutableList<Char>>.rect(
        w: Int,
        h: Int,
    ): MutableList<MutableList<Char>> {
        Rectangle(0..(w - 1), 0..(h - 1))
            .points()
            .forEach { point -> this[point] = '#' }
        return this
    }

    private fun MutableList<MutableList<Char>>.rotateRow(
        y: Int,
        steps: Int,
    ): MutableList<MutableList<Char>> {
        this[y] = (this[y].takeLast(steps) + this[y].dropLast(steps)).toMutableList()
        return this
    }

    private fun MutableList<MutableList<Char>>.rotateColumn(
        x: Int,
        steps: Int,
    ): MutableList<MutableList<Char>> {
        val column = Rectangle(x..x, this.indices)
        val slice = column.points().map { point -> this[point] }
        val shiftedSlice = slice.takeLast(steps) + slice.dropLast(steps)
        column.points().forEachIndexed { index, point ->
            this[point] = shiftedSlice[index]!!
        }

        return this
    }

    private fun MutableList<MutableList<Char>>.execute(instructions: List<Instruction>): MutableList<MutableList<Char>> =
        instructions.fold(this) { screen, instruction ->
            when (instruction) {
                is Instruction.Rect -> screen.rect(instruction.x, instruction.y)
                is Instruction.RotateRow -> screen.rotateRow(instruction.y, instruction.steps)
                is Instruction.RotateColumn -> screen.rotateColumn(instruction.x, instruction.steps)
            }
        }

    fun solvePart1(): Int = screenVals.execute(instructions).sumOf { row -> row.count { it == '#' } }

    fun solvePart2() {
        screenVals.execute(instructions).joinToString(separator = System.lineSeparator()) { it.joinToString("") }.also(::println)
    }
}
