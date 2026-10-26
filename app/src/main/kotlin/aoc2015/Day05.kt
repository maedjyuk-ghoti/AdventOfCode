package ghoti.maedjyuk.app.aoc2015

class Day05(
    input: String,
) {
    private val data: List<String> = input.lines()

    private val vowels = listOf('a', 'e', 'i', 'o', 'u')

    private val naughtyCombos = listOf("ab", "cd", "pq", "xy")

    private fun String.containsThreeOrMoreVowels(): Boolean = fold(0) { acc, c -> acc + if (c in vowels) 1 else 0 } >= 3

    private fun String.containsDoubles(): Boolean = windowed(size = 2).any { it[0] == it[1] }

    private fun String.containsNaughtyCombos(): Boolean = naughtyCombos.any { naughtyCombo -> this.contains(naughtyCombo) }

    private fun String.isNice(): Boolean =
        when {
            this.containsNaughtyCombos() -> false
            this.containsThreeOrMoreVowels() && this.containsDoubles() -> true
            else -> false
        }

    fun solvePart1(): Int = data.count { it.isNice() }

    private tailrec fun String.containsDoublePair(): Boolean =
        when {
            (length < 4) -> false
            (drop(2).contains(take(2))) -> true
            else -> drop(1).containsDoublePair()
        }

    private fun String.containsLetterSpaceLetter(): Boolean = windowed(size = 3, partialWindows = false).any { it[0] == it[2] }

    fun solvePart2(): Int = data.count { it.containsDoublePair() && it.containsLetterSpaceLetter() }
}
