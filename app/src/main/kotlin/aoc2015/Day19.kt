package ghoti.maedjyuk.app.aoc2015

import kotlin.collections.component1
import kotlin.collections.component2

class Day19(
    input: String,
) {
    private val replacements: Map<String, List<String>>
    private val medicine: String

    init {
        val inputs = input.split(System.lineSeparator() + System.lineSeparator())
        replacements = inputs[0].lines().groupBy({ it.substringBefore(" =>") }, { it.substringAfter("=> ") })
        medicine = inputs[1]
    }

    private fun String.transform(
        initial: String,
        transformation: String,
    ): List<String> {
        var matchIndex = 0
        val transformations = mutableListOf<String>()

        while (matchIndex != -1) {
            matchIndex = indexOf(initial, matchIndex)
            if (matchIndex != -1) {
                transformations.add(substring(0, matchIndex) + transformation + this.substring(matchIndex + initial.length))
                matchIndex++
            }
        }

        return transformations
    }

    fun solvePart1(): Int =
        replacements
            .flatMap { (initial, transformations) ->
                transformations.flatMap { transformation ->
                    medicine.transform(initial, transformation)
                }
            }.distinct()
            .count()

    private fun String.countStr(str: String): Int = Regex(str).findAll(this).count()

    fun solvePart2(): Int =
        medicine.count(Char::isUpperCase) -
            medicine.countStr("Rn") -
            medicine.countStr("Ar") -
            (2 * medicine.countStr("Y")) - 1
}
