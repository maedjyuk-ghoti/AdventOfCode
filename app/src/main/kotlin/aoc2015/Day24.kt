package ghoti.maedjyuk.app.aoc2015

import com.github.michaelbull.itertools.combinations
import kotlin.math.min

class Day24(
    input: String,
) {
    private val weights = input.lines().map(String::toInt)

    private fun List<Int>.groupsOfWeight(weightPerGroup: Int): Sequence<List<Int>> =
        sequence {
            (1..size).forEach { groupSize ->
                combinations(groupSize)
                    .filter { it.sum() == weightPerGroup }
                    .forEach { yield(it) }
            }
        }

    private fun List<Int>.canGroup(
        numOfGroups: Int,
        weightPerGroup: Int,
    ): Boolean {
        if (numOfGroups == 0) return isEmpty()

        return groupsOfWeight(weightPerGroup).any { group ->
            (this - group.toSet()).canGroup(numOfGroups - 1, weightPerGroup)
        }
    }

    private fun Collection<Int>.quantumEntanglement(): Long = fold(1L) { qe, weight -> qe * weight }

    private fun List<Int>.idealFirstGroupQE(numOfGroups: Int): Long {
        val weightPerGroup = sum() / numOfGroups

        var minGroupSize = Int.MAX_VALUE

        return groupsOfWeight(weightPerGroup)
            .filter { group -> (this - group.toSet()).canGroup(numOfGroups - 1, weightPerGroup) }
            .takeWhile { group -> group.size <= minGroupSize }
            .minOf { group ->
                minGroupSize = min(minGroupSize, group.size)
                group.quantumEntanglement()
            }
    }

    fun solvePart1(): Long = weights.idealFirstGroupQE(3)

    fun solvePart2(): Long = weights.idealFirstGroupQE(4)
}
