package aoc2016

import AocApplication

class Day02: AocApplication {
    override fun defaultPart1(input: List<String>): Any {
        var res = 0
        var init = 5
        input.forEach { line ->
            val final = part1(init, line)
            res = res * 10 + final
            init = final
        }
        return res
    }

    override fun defaultPart2(input: List<String>): Any {
        val res = StringBuilder()
        var init = '5'
        input.forEach { line ->
            val final = part2(init, line)
            res.append(final)
            init = final
        }
        return res.toString()
    }

    private fun part1(start: Int, instruction: String): Int {
        var pos = start
        instruction.forEach { c ->
            when (c) {
                'U' -> {
                    if (pos > 3) pos -= 3
                }
                'D' -> {
                    if (pos < 7) pos += 3
                }
                'L' -> {
                    if (pos in listOf(2, 3, 5, 6, 8, 9)) pos -= 1
                }
                'R' -> {
                    if (pos in listOf(1, 2, 4, 5, 7, 8)) pos += 1
                }
                else -> {}
            }
        }
        return pos
    }

    private fun part2(start: Char, instruction: String): Char {
        var pos = start
        instruction.forEach { c ->
            pos = when (pos) {
                '1' -> {
                    when (c) {
                        'U' -> '1'
                        'D' -> '3'
                        'L' -> '1'
                        else -> '1'
                    }
                }
                '2' -> {
                    when (c) {
                        'U' -> '2'
                        'D' -> '6'
                        'L' -> '2'
                        else -> '3'
                    }
                }
                '3' -> {
                    when (c) {
                        'U' -> '1'
                        'D' -> '7'
                        'L' -> '2'
                        else -> '4'
                    }
                }
                '4' -> {
                    when (c) {
                        'U' -> '4'
                        'D' -> '8'
                        'L' -> '3'
                        else -> '4'
                    }
                }
                '5' -> {
                    when (c) {
                        'U' -> '5'
                        'D' -> '5'
                        'L' -> '5'
                        else -> '6'
                    }
                }
                '6' -> {
                    when (c) {
                        'U' -> '2'
                        'D' -> 'A'
                        'L' -> '5'
                        else -> '7'
                    }
                }
                '7' -> {
                    when (c) {
                        'U' -> '3'
                        'D' -> 'B'
                        'L' -> '6'
                        else -> '8'
                    }
                }
                '8' -> {
                    when (c) {
                        'U' -> '4'
                        'D' -> 'C'
                        'L' -> '7'
                        else -> '9'
                    }
                }
                '9' -> {
                    when (c) {
                        'U' -> '9'
                        'D' -> '9'
                        'L' -> '8'
                        else -> '9'
                    }
                }
                'A' -> {
                    when (c) {
                        'U' -> '6'
                        'D' -> 'A'
                        'L' -> 'A'
                        else -> 'B'
                    }
                }
                'B' -> {
                    when (c) {
                        'U' -> '7'
                        'D' -> 'D'
                        'L' -> 'A'
                        else -> 'C'
                    }
                }
                'C' -> {
                    when (c) {
                        'U' -> '8'
                        'D' -> 'C'
                        'L' -> 'B'
                        else -> 'C'
                    }
                }
                'D' -> {
                    when (c) {
                        'U' -> 'B'
                        'D' -> 'D'
                        'L' -> 'D'
                        else -> 'D'
                    }
                }

                else -> pos
            }
        }
        return pos
    }
}