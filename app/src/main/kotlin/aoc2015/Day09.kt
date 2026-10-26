package ghoti.maedjyuk.app.aoc2015

class Day09(
    input: String,
) {
    private val locations =
        input
            .lines()
            .flatMap { line ->
                val source = line.substringBefore(" to ")
                val destination = line.substringAfter(" to ").substringBefore(" = ")
                val distance = line.substringAfter(" = ").toInt()

                listOf(
                    source to (destination to distance),
                    destination to (source to distance),
                )
            }.groupBy({ it.first }, { it.second })

    private fun visitAllNodes(path: List<String>): Set<List<String>> {
        // if we have all nodes, we're done
        if (path.containsAll(locations.keys)) return setOf(path)

        val neighbours = locations.getValue(path.last())
        return neighbours
            .filter { (neighbour, _) -> !path.contains(neighbour) }
            .flatMap { (neighbour, _) -> visitAllNodes(path + neighbour) }
            .toSet()
    }

    private fun getAllPaths(): Set<List<String>> =
        locations.keys
            .flatMap { location -> visitAllNodes(listOf(location)) }
            .toSet()

    private fun getDistance(path: List<String>): Int =
        path.windowed(2).sumOf { (src, dest) -> locations.getValue(src).find { it.first == dest }!!.second }

    fun solvePart1(): Int = getAllPaths().minOf { path -> getDistance(path) }

    fun solvePart2(): Int = getAllPaths().maxOf { path -> getDistance(path) }
}
