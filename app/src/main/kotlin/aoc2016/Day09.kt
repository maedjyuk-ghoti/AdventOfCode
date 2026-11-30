package ghoti.maedjyuk.app.aoc2016

class Day09(
    input: String,
) {
    private val data = input

    private fun String.decompress(): String {
        var iter = 0
        val sb = StringBuilder()

        while (iter < this.length) {
            if (this[iter] != '(') {
                sb.append(this[iter])
                iter++
            } else {
                val closingMarkerIndex = indexOf(')', iter)
                val (characters, times) = substring(iter + 1, closingMarkerIndex).split('x').map { it.toInt() }

                sb.append(substring(closingMarkerIndex + 1, closingMarkerIndex + 1 + characters).repeat(times))
                iter = closingMarkerIndex + 1 + characters
            }
        }
        return sb.toString()
    }

    private fun String.decompressV2Length(): Long {
        var iter = 0
        var length = 0L

        while (iter < this.length) {
            if (this[iter] != '(') {
                length++
                iter++
            } else {
                val closingMarkerIndex = indexOf(')', iter)
                val (characters, times) = substring(iter + 1, closingMarkerIndex).split('x').map { it.toInt() }

                length += (times * substring(closingMarkerIndex + 1, closingMarkerIndex + 1 + characters).decompressV2Length())
                iter = closingMarkerIndex + 1 + characters
            }
        }
        return length
    }

    fun solvePart1(): Int = data.decompress().length

    fun solvePart2(): Long = data.decompressV2Length()
}
