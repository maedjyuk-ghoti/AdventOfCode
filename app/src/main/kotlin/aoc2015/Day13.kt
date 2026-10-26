package ghoti.maedjyuk.app.aoc2015

import kotlin.collections.getValue
import kotlin.collections.plus
import kotlin.collections.set

class Day13(
    input: String,
) {
    private val data =
        input
            .lines()
            .map { line ->
                val start = line.substringBefore(" ")
                val direction = line.substringAfter("would ").substringBefore(" ")
                val multiplier = if (direction == "gain") 1 else -1
                val points = multiplier * (line.substringAfter("$direction ").substringBefore(" ").toInt())
                val destination = line.substringAfterLast(" ").substringBefore(".")

                start to (destination to points)
            }.groupBy({ it.first }, { it.second })
            .link()

    private val part2data =
        data
            .toMutableMap()
            .apply {
                keys.forEach { k -> this[k] = this.getValue(k) + ("me" to 0) }
                this["me"] = keys.map { it to 0 }
            }.toMap()

    private fun Map<String, List<Pair<String, Int>>>.link(): Map<String, List<Pair<String, Int>>> =
        this.mapValues { (key, value) ->
            value.map { (n, v) ->
                n to (getValue(n).find { it.first == key }!!.second + v)
            }
        }

    private fun Map<String, List<Pair<String, Int>>>.visitAllNodes(path: List<String>): Set<List<String>> {
        // if we have all nodes, we're done
        if (path.containsAll(keys)) return setOf(path)

        val neighbours = getValue(path.last())
        return neighbours
            .filter { (neighbour, _) -> !path.contains(neighbour) }
            .flatMap { (neighbour, _) -> visitAllNodes(path + neighbour) }
            .toSet()
    }

    private fun Map<String, List<Pair<String, Int>>>.getAllPaths(): Set<List<String>> =
        keys
            .flatMap { location -> visitAllNodes(listOf(location)).map { it + location } }
            .toSet()

    private fun Map<String, List<Pair<String, Int>>>.getDistance(path: List<String>): Int =
        path.windowed(2).sumOf { (src, dest) -> getValue(src).find { it.first == dest }!!.second }

    fun solvePart1(): Int = data.getAllPaths().maxOf { path -> data.getDistance(path) }

    fun solvePart2(): Int = part2data.getAllPaths().maxOf { path -> part2data.getDistance(path) }
}
