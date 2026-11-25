package aoc2016

import AocApplication

class Day12 : AocApplication {
    lateinit var instructions: List<Instruction>
    val variables = mutableListOf<Long>(0, 0, 0, 0) // a, b. c, d
    override fun defaultPart1(input: List<String>): Any {
        var idx = 0
        do {
            idx = runInstruction(idx)
        } while (idx < instructions.size)
        return variables[0]
    }

    override fun defaultPart2(input: List<String>): Any {
        variables[0] = 0
        variables[1] = 0
        variables[2] = 1
        variables[3] = 0
        var idx = 0
        do {
            idx = runInstruction(idx)
        } while (idx < instructions.size)
        return variables[0]
    }

    override fun preprocess(input: List<String>) {
        instructions = input.map {
            val type = when (it.split(' ').first()) {
                "cpy" -> InstructionType.Cpy
                "inc" -> InstructionType.Inc
                "dec" -> InstructionType.Dec
                else -> InstructionType.Jnz
            }
            when (type) {
                InstructionType.Cpy -> Instruction(
                    type = type,
                    variable = it.split(' ').last()[0],
                    value = if (it.split(' ')[1].any{ c -> c.isLetter() }) null else it.split(' ')[1].toInt(),
                    additionalVar = if (it.split(' ')[1].any{ c -> c.isLetter() }) it.split(' ')[1][0] else null,
                )

                InstructionType.Inc -> Instruction(
                    type = type,
                    variable = it.split(' ').last()[0],
                )

                InstructionType.Dec -> Instruction(
                    type = type,
                    variable = it.split(' ').last()[0],
                )

                InstructionType.Jnz -> Instruction(
                    type = type,
                    variable = it.split(' ')[1][0],
                    value = it.split(' ').last().toInt(),
                )
            }
        }
    }

    private fun runInstruction(idx: Int): Int {
        var nextIdx =  if (instructions[idx].type == InstructionType.Jnz) {
            if (instructions[idx].variable.isDigit() && instructions[idx].variable.digitToInt() > 0) {
                idx + instructions[idx].value!!
            } else {
                if (variables[instructions[idx].variable.getVarIdx()] != 0L) {
                    idx + instructions[idx].value!!
                }
                else idx + 1

            }
        } else idx + 1
        processInstruction(instructions[idx])
        return nextIdx
    }

    private fun processInstruction(ins: Instruction) {
        val value = ins.value?.toLong()
        val additionalVar = if (ins.additionalVar != null) variables[ins.additionalVar.getVarIdx()] else null
        when(ins.type) {
            InstructionType.Cpy -> {
                if (value != null) {
                    variables[ins.variable.getVarIdx()] = value
                } else {
                    variables[ins.variable.getVarIdx()] = additionalVar!!
                }
            }
            InstructionType.Inc -> {
                variables[ins.variable.getVarIdx()]++
            }
            InstructionType.Dec -> {
                variables[ins.variable.getVarIdx()]--
            }
            InstructionType.Jnz -> {
            }
        }
    }

    private fun Char.getVarIdx(): Int {
        if (this == 'a') return 0
        if (this == 'b') return 1
        if (this == 'c') return 2
        if (this == 'd') return 3
        return -1
    }
}

data class Instruction(
    val type: InstructionType,
    val variable: Char,
    val value: Int? = null,
    val additionalVar: Char? = null
)

enum class InstructionType {
    Cpy,
    Inc,
    Dec,
    Jnz,
}