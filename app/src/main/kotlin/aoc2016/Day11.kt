package ghoti.maedjyuk.app.aoc2016

import com.github.michaelbull.itertools.combinations
import java.util.PriorityQueue

class Day11(
    input: String,
) {
    private sealed interface Item {
        data class Generator(
            val type: String,
        ) : Item

        data class Microchip(
            val type: String,
        ) : Item
    }

    private val items =
        input
            .lines()
            .mapIndexed { index, line ->
                val generators = Regex("""(\w+) generator""").findAll(line).toList().map { Item.Generator(it.groupValues[1]) }
                val microchips = Regex("""(\w+)-\w+ microchip""").findAll(line).toList().map { Item.Microchip(it.groupValues[1]) }
                index to generators + microchips
            }.toMap()

    private fun Collection<Item>.isSafe(): Boolean =
        filterIsInstance<Item.Generator>().isEmpty() ||
            filterIsInstance<Item.Microchip>().all { mc -> filterIsInstance<Item.Generator>().any { g -> g.type == mc.type } }

    private fun Map<Int, Collection<Item>>.getPossibleNextStates(
        from: Int,
        to: Int,
    ): Sequence<Map<Int, Collection<Item>>> =
        (1..2)
            .asSequence()
            .flatMap { k -> getValue(from).toList().combinations(k) }
            .map { moving ->
                this.toMutableMap().apply {
                    this[from] = getValue(from).minus(moving.toSet())
                    this[to] = getValue(to).plus(moving.toSet())
                }
            }.filter { newState -> newState.getValue(from).isSafe() && newState.getValue(to).isSafe() }

    private fun Map<Int, Collection<Item>>.finished(): Boolean =
        this.getValue(3).isNotEmpty() && this.filter { (_, v) -> v.isNotEmpty() }.size == 1

    private fun Map<Int, Collection<Item>>.moveAllItemsToTop(): Int {
        val pq =
            PriorityQueue(
                Comparator<Pair<Pair<Int, Int>, Map<Int, Collection<Item>>>> {
                    (aSteps, _),
                    (bSteps),
                    ->
                    aSteps.first.compareTo(bSteps.first)
                },
            )
        val previous = mutableMapOf<Pair<Int, Map<Int, Collection<Item>>>, Int>()

        pq.add((0 to 0) to this)

        while (pq.isNotEmpty()) {
            val (stats, currentState) = pq.remove()
            val (steps, currentFloor) = stats

            if (currentState.finished()) return steps
            if (previous.getOrDefault(currentFloor to currentState, Int.MAX_VALUE) <= steps) continue

            previous[currentFloor to currentState] = steps

            sequenceOf(currentFloor + 1, currentFloor - 1)
                .filter { nextFloor -> nextFloor in 0..3 }
                .forEach { nextFloor ->
                    currentState
                        .getPossibleNextStates(currentFloor, nextFloor)
                        .forEach { nextState -> pq.add((steps + 1 to nextFloor) to nextState) }
                }
        }

        throw IllegalStateException("Cannot move all items to top")
    }

    fun solvePart1(): Int = items.moveAllItemsToTop()

    fun solvePart2(): Int = 0
}
