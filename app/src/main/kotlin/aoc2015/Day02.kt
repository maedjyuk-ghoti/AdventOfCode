package ghoti.maedjyuk.app.aoc2015

class Day02(
    input: String,
) {
    private val data = input.lines().map { line -> line.split('x').map(String::toInt) }

    private fun computeSurfaceArea(
        l: Int,
        w: Int,
        h: Int,
    ): Int {
        val surfaces = listOf((l * w), (w * h), (h * l))
        return surfaces
            .map { 2 * it }
            .plus(surfaces.min())
            .sum()
    }

    private fun computeSmallestPerimeter(
        l: Int,
        w: Int,
        h: Int,
    ): Int =
        listOf(l, w, h)
            .sorted()
            .take(2)
            .sumOf { it * 2 }

    private fun getRibbonLength(
        l: Int,
        w: Int,
        h: Int,
    ): Int = computeSmallestPerimeter(l, w, h) + (l * w * h)

    fun solvePart1(): Int =
        data.sumOf { (l, w, h) ->
            computeSurfaceArea(l, w, h)
        }

    fun solvePart2(): Int =
        data.sumOf { (l, w, h) ->
            getRibbonLength(l, w, h)
        }
}
