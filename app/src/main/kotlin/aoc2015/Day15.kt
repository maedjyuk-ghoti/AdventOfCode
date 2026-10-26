package ghoti.maedjyuk.app.aoc2015

class Day15(
    input: String,
) {
    private val ingredients =
        input
            .lines()
            .map { line ->
                listOf(
                    line.substringAfter("capacity ").substringBefore(",").toInt(),
                    line.substringAfter("durability ").substringBefore(",").toInt(),
                    line.substringAfter("flavor ").substringBefore(",").toInt(),
                    line.substringAfter("texture ").substringBefore(",").toInt(),
                    line.substringAfter("calories ").substringBefore(",").toInt(),
                )
            }

    private fun getPossibleAmounts(): List<List<Int>> =
        (0..100).flatMap { w ->
            (0..100).flatMap { x ->
                (0..100).flatMap { y ->
                    (0..100).mapNotNull { z ->
                        if (w + x + y + z == 100) {
                            listOf(w, x, y, z)
                        } else {
                            null
                        }
                    }
                }
            }
        }

    private fun makeCookie(
        ingredients: List<List<Int>>,
        amounts: List<Int>,
    ): List<Int> =
        ingredients
            .mapIndexed { index, ingredient -> ingredient.map { it * amounts[index] } }
            .fold(List(ingredients.first().size) { 0 }) { scores, scaledIngredient ->
                scores.mapIndexed { index, score -> score + scaledIngredient[index] }
            }

    private fun getMaxCookieScore(calorieTarget: Int? = null): Int =
        getPossibleAmounts()
            .map { amounts -> makeCookie(ingredients, amounts) }
            .filter { cookie -> cookie.all { it > 0 } && (calorieTarget == null || cookie.last() == calorieTarget) }
            .maxOf { cookie -> cookie.dropLast(1).reduce(Int::times) }

    fun solvePart1(): Int = getMaxCookieScore()

    fun solvePart2(): Int = getMaxCookieScore(500)
}
