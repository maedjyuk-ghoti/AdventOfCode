package ghoti.maedjyuk.app.aoc2016

import ghoti.maedjyuk.app.utilities.md5

class Day05(
    input: String,
) {
    private val doorId = input
    private val fiveZeros = "0".repeat(5)

    private fun generateValidHashes(): Sequence<String> =
        generateSequence(0) { it + 1 }
            .map { i -> "$doorId$i".md5() }
            .filter { hash -> hash.take(5) == fiveZeros }

    fun solvePart1(): String =
        generateValidHashes()
            .take(8)
            .joinToString(separator = "") { it[5].toString() }

    fun solvePart2(): String =
        generateValidHashes()
            .runningFold(List<Char?>(8) { null }) { pw, hash ->
                val index = hash[5].digitToInt(16)
                if (index !in pw.indices) return@runningFold pw
                if (pw[index] != null) return@runningFold pw

                pw.toMutableList().apply { this[index] = hash[6] }.toList()
            }.first { pw -> pw.none { it == null } }
            .joinToString(separator = "")
}
