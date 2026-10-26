package ghoti.maedjyuk.app.aoc2015

class Day01(
    input: String,
) {
    private val data = input

    private fun charToDirection(ch: Char) =
        when (ch) {
            '(' -> 1
            ')' -> -1
            else -> 0
        }

    fun solvePart1(): Int =
        data.fold(0) { acc, c ->
            acc + charToDirection(c)
        }

    fun solvePart2(): Int =
        data.foldIndexed(0) { index, acc, c ->
            when (val floor = acc + charToDirection(c)) {
                -1 -> return@solvePart2 index + 1
                else -> floor
            }
        }
}
