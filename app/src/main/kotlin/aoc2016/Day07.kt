package ghoti.maedjyuk.app.aoc2016

class Day07(
    input: String,
) {
    private val data = input.lines()

    private fun String.hasABBA(): Boolean =
        toList()
            .windowed(size = 4)
            .any { (a1, b1, b2, a2) -> a1 == a2 && b1 == b2 && a1 != b1 }

    private fun String.supportsTLS(): Boolean {
        val sequences = split('[', ']')

        val validABBA =
            sequences
                .filterIndexed { index, _ -> index % 2 == 0 }
                .any { string -> string.hasABBA() }

        val invalidABBA =
            sequences
                .filterIndexed { index, _ -> index % 2 != 0 }
                .any { string -> string.hasABBA() }

        return validABBA && !invalidABBA
    }

    private fun String.getValidABAs(): List<List<Char>> =
        toList()
            .windowed(size = 3)
            .filter { (a1, b, a2) -> a1 == a2 && a1 != b }

    private fun String.supportsSSL(): Boolean {
        val sequences = split('[', ']')

        val potentialBABs =
            sequences
                .filterIndexed { index, _ -> index % 2 == 0 }
                .flatMap { string -> string.getValidABAs() }
                .map { (a1, b, _) -> "$b$a1$b" }

        return sequences
            .filterIndexed { index, _ -> index % 2 != 0 }
            .any { hypernetSequence -> potentialBABs.any { potentialBAB -> hypernetSequence.contains(potentialBAB) } }
    }

    fun solvePart1(): Int = data.count { it.supportsTLS() }

    fun solvePart2(): Int = data.count { it.supportsSSL() }
}
