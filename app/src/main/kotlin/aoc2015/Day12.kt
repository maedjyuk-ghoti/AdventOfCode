package ghoti.maedjyuk.app.aoc2015

class Day12(
    input: String,
) {
    private val data = input

    private fun String.getNumbers(): List<Int> =
        Regex("""-?\d+""")
            .findAll(this)
            .map { it.value.toInt() }
            .toList()

    fun solvePart1(): Int = data.getNumbers().sum()

    private fun String.removeRedObjects(): String {
        var editedStr = this
        val indexOfOpenBraces = mutableListOf<Int>()

        editedStr.forEachIndexed { index, ch ->
            when (ch) {
                '{' -> {
                    indexOfOpenBraces.add(index)
                }

                '}' -> {
                    val substr = editedStr.substring(indexOfOpenBraces.last(), index + 1)
                    if (substr.contains(":\"red\"")) {
                        editedStr = editedStr.replace(substr, " ".repeat(substr.length))
                    }
                    indexOfOpenBraces.removeLast()
                }
            }
        }

        return editedStr.replace(" ", "")
    }

    fun solvePart2(): Int = data.removeRedObjects().getNumbers().sum()
}
