package ghoti.maedjyuk.app.aoc2016

class Day04(
    input: String,
) {
    private data class Room(
        val name: String,
        val sectorId: Int,
        val checksum: String,
    ) {
        companion object {
            fun from(line: String): Room =
                Room(
                    name = line.substringBeforeLast("-"),
                    sectorId = line.substringAfterLast('-').substringBefore("[").toInt(),
                    checksum = line.substringAfterLast('[').substringBeforeLast("]"),
                )
        }
    }

    private val rooms = input.lines().map { line -> Room.from(line) }

    private fun Room.isReal(): Boolean {
        val top5 =
            name
                .replace("-", "")
                .groupBy { it }
                .map { it.key to it.value.size }
                .sortedWith { o1, o2 ->
                    if (o1.second == o2.second) {
                        o1.first.compareTo(o2.first)
                    } else {
                        o1.second.compareTo(o2.second) * -1
                    }
                }.take(5)
                .joinToString(separator = "") { it.first.toString() }
        return top5 == checksum
    }

    fun solvePart1(): Int =
        rooms
            .filter { it.isReal() }
            .sumOf { it.sectorId }

    private fun Char.shift(steps: Int): Char = ((((code - 'a'.code) + steps) % 26) + 'a'.code).toChar()

    private fun Room.decryptName(): String =
        name
            .map { c -> if (c == '-') ' ' else c.shift(sectorId) }
            .joinToString(separator = "")

    fun solvePart2(): Int =
        rooms
            .filter { it.isReal() }
            .find { it.decryptName() == "northpole object storage" }
            ?.sectorId ?: -1
}
