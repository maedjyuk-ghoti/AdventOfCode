package ghoti.maedjyuk.app.aoc2015

class Day25(
    val input: String,
) {
    private val data =
        input.substringAfter("row ").substringBefore(",").toInt() to
            input.substringAfter("column ").substringBefore(".").toInt()

    private val firstCode: Long = 20151125

    private fun Long.nextCode(): Long = (this * 252533) % 33554393

    private fun getInstructionNumberAt(
        row: Int,
        column: Int,
    ): Int {
        val diagonalNumber = row + column
        val diagonalStart = diagonalNumber * (diagonalNumber + 1) / 2
        return diagonalStart + column
    }

    private fun codeAt(
        row: Int,
        column: Int,
    ) = generateSequence(firstCode) { it.nextCode() }
        .take(getInstructionNumberAt(row, column) + 1)
        .last()

    fun solvePart1(): Long = codeAt(data.first - 1, data.second - 1)
}
