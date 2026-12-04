package ghoti.maedjyuk.app.aoc2026

class Day04(
    input: String,
) {
    companion object {
        private const val WILDCARD = '?'
    }

    private val data: List<String> = input.lines()

    private fun List<String>.isRepeating(): Boolean =
        fold(mutableMapOf<Int, List<Char>>()) { indexToCharMap, barcodeSubstring ->
            barcodeSubstring.forEachIndexed { index, c ->
                indexToCharMap[index] = indexToCharMap.getOrDefault(index, emptyList()).plus(c)
            }
            indexToCharMap
        }.all { (_, charsAtIndex) ->
            charsAtIndex.toSet().minus(WILDCARD).size < 2
        }

    private fun String.getMinInstructions(): Int =
        generateSequence(1) { it + 1 }
            .first { instructionCount ->
                windowed(size = instructionCount, step = instructionCount, partialWindows = true)
                    .isRepeating()
            }

    fun solvePart1(): Int = data.sumOf { it.getMinInstructions() }

    fun solvePart2(): Int = data.joinToString(separator = "").getMinInstructions()
}
