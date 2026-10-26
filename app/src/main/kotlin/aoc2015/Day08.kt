package ghoti.maedjyuk.app.aoc2015

class Day08(
    input: String,
) {
    private val data = input.lines()

    private fun String.memSize(): Int {
        var escapeNextCount = 0
        return fold(0) { count, c ->
            if (escapeNextCount > 0) {
                escapeNextCount +=
                    when (c) {
                        'x' -> 1
                        '\\', '\"' -> -1
                        else -> -1
                    }
                0
            } else {
                when (c) {
                    '\\' -> {
                        escapeNextCount++
                        1
                    }

                    '"' -> {
                        0
                    }

                    else -> {
                        1
                    }
                }
            } + count
        }
    }

    fun solvePart1(): Int = data.sumOf(String::length) - data.sumOf { line -> line.memSize() }

    private fun String.encodedSize(): Int =
        fold(2) { count, c ->
            when (c) {
                '"' -> 2
                '\\' -> 2
                else -> 1
            } + count
        }

    fun solvePart2(): Int = data.sumOf { line -> line.encodedSize() } - data.sumOf(String::length)
}
