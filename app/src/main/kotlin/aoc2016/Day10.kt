package ghoti.maedjyuk.app.aoc2016

import kotlin.collections.mutableMapOf

class Day10(
    input: String,
) {
    private sealed interface Destination {
        data class Bot(
            val number: Int,
        ) : Destination

        data class Output(
            val number: Int,
        ) : Destination

        companion object {
            fun parse(input: String): Destination =
                when {
                    input.startsWith("bot") -> Bot(input.substringAfter("bot ").substringBefore(" ").toInt())
                    input.startsWith("output") -> Output(input.substringAfter("output ").substringBefore(" ").toInt())
                    else -> throw Exception("Invalid destination $input")
                }
        }
    }

    private sealed interface Instruction {
        data class Grant(
            val value: Int,
            val bot: Int,
        ) : Instruction

        data class Trade(
            val bot: Int,
            val low: Destination,
            val high: Destination,
        ) : Instruction

        companion object {
            fun parse(line: String): Instruction =
                when {
                    line.startsWith("value") -> {
                        Grant(
                            value = line.substringAfter("value ").substringBefore(' ').toInt(),
                            bot = line.substringAfterLast(' ').toInt(),
                        )
                    }

                    line.startsWith("bot") -> {
                        Trade(
                            bot = line.substringAfter("bot ").substringBefore(' ').toInt(),
                            low = Destination.parse(line.substringAfter("low to ").substringBefore(" and")),
                            high = Destination.parse(line.substringAfter("high to ")),
                        )
                    }

                    else -> {
                        throw IllegalArgumentException("Unknown instruction: $line")
                    }
                }
        }
    }

    private val instructions = input.lines().map { line -> Instruction.parse(line) }

    private fun List<Instruction>.execute(
        output: MutableMap<Int, Int>,
        stopCondition: (List<Int>.() -> Boolean)? = null,
    ): Int {
        val botInstructions = instructions.filterIsInstance<Instruction.Trade>().associateBy { it.bot }
        val values = mutableMapOf<Int, List<Int>>()
        val botsWith2Values = mutableListOf<Int>()

        fun trade(
            from: Int,
            to: Destination,
            method: Iterable<Int>.() -> Int,
        ) {
            when (to) {
                is Destination.Bot -> {
                    values[to.number] =
                        values.getOrDefault(to.number, emptyList()) + values.getValue(from).method()

                    if (values[to.number]!!.size == 2) botsWith2Values.add(to.number)
                }

                is Destination.Output -> {
                    output[to.number] = values.getValue(from).min()
                }
            }
        }

        for ((value, bot) in instructions.filterIsInstance<Instruction.Grant>()) {
            values[bot] = values.getOrDefault(bot, listOf()) + value
            if (values[bot]!!.size == 2) botsWith2Values.add(bot)

            while (botsWith2Values.isNotEmpty()) {
                val workingBot = botsWith2Values.removeFirst()
                val instruction = botInstructions.getValue(workingBot)

                if (stopCondition != null && values.getValue(workingBot).stopCondition()) return workingBot

                trade(workingBot, instruction.low, Iterable<Int>::min)
                trade(workingBot, instruction.high, Iterable<Int>::max)

                values[workingBot] = emptyList()
            }
        }

        return -1
    }

    fun solvePart1(): Int = instructions.execute(mutableMapOf()) { containsAll(listOf(61, 17)) }

    fun solvePart2(): Int {
        val output = mutableMapOf<Int, Int>()
        instructions.execute(output)

        return output.getValue(0) *
            output.getValue(1) *
            output.getValue(2)
    }
}
