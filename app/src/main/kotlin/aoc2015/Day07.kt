package ghoti.maedjyuk.app.aoc2015

class Day07(
    input: String,
) {
    private val data: Map<String, String> =
        input
            .lines()
            .map { line -> line.split(" -> ").let { it[1] to it[0] } }
            .associate { it.first to it.second }

    val binaryOperationsMap: Map<String, (UInt, UInt) -> UInt> =
        mapOf(
            "AND" to { a: UInt, b: UInt -> a and b },
            "OR" to { a: UInt, b: UInt -> a or b },
            "RSHIFT" to { a: UInt, b: UInt -> a shr b.toInt() },
            "LSHIFT" to { a: UInt, b: UInt -> a shl b.toInt() },
        )

    val unaryOperationsMap: Map<String, (UInt) -> UInt> =
        mapOf("NOT" to { a: UInt -> a xor UShort.MAX_VALUE.toUInt() })

    private fun Map<String, String>.read(
        wire: String,
        memo: MutableMap<String, UInt>,
    ): UInt {
        if (memo.contains(wire)) return memo.getValue(wire)

        val logic = this[wire]!!.split(' ')

        val retVal =
            when (logic.size) {
                1 -> {
                    if (logic[0].toUIntOrNull() != null) logic[0].toUInt() else read(logic[0], memo)
                }

                2 -> {
                    val op = unaryOperationsMap[logic[0]]!!
                    val v = if (logic[1].toUIntOrNull() != null) logic[1].toUInt() else read(logic[1], memo)
                    op.invoke(v)
                }

                3 -> {
                    val op = binaryOperationsMap[logic[1]]!!
                    val v1 = if (logic[0].toUIntOrNull() != null) logic[0].toUInt() else read(logic[0], memo)
                    val v2 = if (logic[2].toUIntOrNull() != null) logic[2].toUInt() else read(logic[2], memo)
                    op.invoke(v1, v2)
                }

                else -> {
                    throw AssertionError()
                }
            }

        memo[wire] = retVal
        return retVal
    }

    fun solvePart1(): Int = data.read("a", mutableMapOf()).toInt()

    fun solvePart2(): Int {
        val aVal = data.read("a", mutableMapOf())
        return data
            .toMutableMap()
            .apply { this["b"] = aVal.toString() }
            .read("a", mutableMapOf())
            .toInt()
    }
}
