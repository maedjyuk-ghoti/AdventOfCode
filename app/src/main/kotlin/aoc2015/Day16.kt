package ghoti.maedjyuk.app.aoc2015

import kotlin.collections.map

class Day16(
    input: String,
) {
    private fun String.getIntWithLabel(label: String): Int? =
        Regex("""$label: (\d+)""")
            .find(this)
            ?.destructured
            ?.component1()
            ?.toInt()

    private val labels =
        listOf(
            "children",
            "cats",
            "samoyeds",
            "pomeranians",
            "akitas",
            "vizslas",
            "goldfish",
            "trees",
            "cars",
            "perfumes",
        )

    private val sues: List<Map<String, Int>> =
        input
            .lines()
            .map { line ->
                labels
                    .mapNotNull { label -> line.getIntWithLabel(label).let { if (it != null) label to it else null } }
                    .toMap()
            }

    private val targetSue: Map<String, Int> = labels.zip(listOf(3, 7, 2, 3, 0, 0, 5, 3, 2, 1)).toMap()

    private fun findSue(scorer: Map<String, Int>.(Map<String, Int>) -> Int): Int =
        sues
            .map { sue -> sue.scorer(targetSue) }
            .withIndex()
            .maxByOrNull { it.value }
            ?.index
            ?.plus(1) ?: -1

    fun solvePart1(): Int =
        findSue { target ->
            keys.fold(0) { matchScore, category -> matchScore + if (this[category] == target.getValue(category)) 1 else 0 }
        }

    fun solvePart2(): Int =
        findSue { target ->
            keys.fold(0) { matchScore, category ->
                when (category) {
                    "cats", "trees" -> if (this.getOrDefault(category, Int.MIN_VALUE) > target.getValue(category)) 1 else 0
                    "pomeranians", "goldfish" -> if (this.getOrDefault(category, Int.MAX_VALUE) < target.getValue(category)) 1 else 0
                    else -> if (this[category] == target.getValue(category)) 1 else 0
                } + matchScore
            }
        }
}
