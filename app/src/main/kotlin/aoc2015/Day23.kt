package ghoti.maedjyuk.app.aoc2015

import kotlin.collections.set

class Day23(
    input: String,
) {
    sealed interface Instruction {
        data class HLF(
            val register: Char,
        ) : Instruction

        data class TPL(
            val register: Char,
        ) : Instruction

        data class INC(
            val register: Char,
        ) : Instruction

        data class JMP(
            val offset: Int,
        ) : Instruction

        data class JIE(
            val register: Char,
            val offset: Int,
        ) : Instruction

        data class JIO(
            val register: Char,
            val offset: Int,
        ) : Instruction

        companion object {
            fun parse(line: String): Instruction {
                val instructionParts = line.split(" ")
                return when (instructionParts[0]) {
                    "hlf" -> HLF(instructionParts[1][0])
                    "tpl" -> TPL(instructionParts[1][0])
                    "inc" -> INC(instructionParts[1][0])
                    "jmp" -> JMP(instructionParts[1].toInt())
                    "jie" -> JIE(instructionParts[1][0], instructionParts[2].toInt())
                    "jio" -> JIO(instructionParts[1][0], instructionParts[2].toInt())
                    else -> throw IllegalArgumentException(line)
                }
            }
        }
    }

    private val instructions = input.lines().map(Instruction::parse)

    private fun MutableMap<Char, Int>.execute(instructions: List<Instruction>): MutableMap<Char, Int> {
        var instPtr = 0
        while (instPtr in instructions.indices) {
            val inst = instructions[instPtr]
            instPtr +=
                when (inst) {
                    is Instruction.HLF -> {
                        this[inst.register] = getValue(inst.register) / 2
                        1
                    }

                    is Instruction.TPL -> {
                        this[inst.register] = getValue(inst.register) * 3
                        1
                    }

                    is Instruction.INC -> {
                        this[inst.register] = getValue(inst.register) + 1
                        1
                    }

                    is Instruction.JMP -> {
                        inst.offset
                    }

                    is Instruction.JIE -> {
                        if (getValue(inst.register) % 2 == 0) inst.offset else 1
                    }

                    is Instruction.JIO -> {
                        if (getValue(inst.register) == 1) inst.offset else 1
                    }
                }
        }

        return this
    }

    fun solvePart1(): Int =
        mutableMapOf('a' to 0, 'b' to 0)
            .execute(instructions)
            .getValue('b')

    fun solvePart2(): Int =
        mutableMapOf('a' to 1, 'b' to 0)
            .execute(instructions)
            .getValue('b')
}
