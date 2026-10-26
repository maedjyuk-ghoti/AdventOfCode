package ghoti.maedjyuk.app.aoc2015

class Day10(
    input: String,
) {
    private val data = input

    private fun generateNextInput(input: String): String {
        val sb = StringBuilder()
        var lastChar = input.first()
        var count = 0
        input.forEach { char ->
            if (lastChar == char) {
                count++
            } else {
                sb.append("$count$lastChar")
                lastChar = char
                count = 1
            }
        }
        sb.append("$count$lastChar")
        return sb.toString()
    }

    fun solvePart1(): Int =
        generateSequence(data) { generateNextInput(it) }
            .take(41)
            .last()
            .length

    fun solvePart2(): Int =
        generateSequence(data) { generateNextInput(it) }
            .take(51)
            .last()
            .length
}
