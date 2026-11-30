package ghoti.maedjyuk.app.aoc2016

class Day03(
    input: String,
) {
    private val data = input.lines().map { line -> line.trim().split("""\s+""".toRegex()).map { it.trim().toInt() } }

    private fun List<Int>.isTriangle(): Boolean = max() < minus(max()).sum()

    fun solvePart1(): Int = data.count { it.isTriangle() }

    private fun List<List<Int>>.parseVerticalTriangles(): List<List<Int>> =
        windowed(size = 3, step = 3) { (a, b, c) -> List(3) { index -> listOf(a[index], b[index], c[index]) } }
            .flatten()

    fun solvePart2(): Int = data.parseVerticalTriangles().count { it.isTriangle() }
}
