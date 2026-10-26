package ghoti.maedjyuk.app.aoc2015

import ghoti.maedjyuk.app.utilities.takeWhileInclusive
import java.security.MessageDigest

class Day04(
    input: String,
) {
    private val data: String = input

    private fun String.md5(): String {
        val md = MessageDigest.getInstance("MD5")
        val digest = md.digest(this.toByteArray())
        return digest.toHexString()
    }

    fun solvePart1(): Int =
        generateSequence(0) { it + 1 }
            .takeWhileInclusive { modifier -> (data + modifier.toString()).md5().take(5) != "00000" }
            .last()

    fun solvePart2(): Int =
        generateSequence(0) { it + 1 }
            .takeWhileInclusive { modifier -> (data + modifier.toString()).md5().take(6) != "000000" }
            .last()
}
