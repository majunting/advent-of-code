package aoc2016

import AocApplication
import utils.findTop
import kotlin.text.forEach

class Day06: AocApplication {
    lateinit var verticalStrings: MutableList<String>
    override fun defaultPart1(input: List<String>): Any {
        preprocess(input)
        return verticalStrings.map {
            it.findTop(1)[0]
        }.joinToString("")
    }

    override fun defaultPart2(input: List<String>): Any {
        return verticalStrings.map {
            it.findTop(26).last()
        }.joinToString("")
    }

    override fun preprocess(input: List<String>) {
        verticalStrings = mutableListOf()
        for (i in input[0].indices) {
            val strBuilder = StringBuilder()
            for (j in input.indices) {
                strBuilder.append(input[j][i])
            }
            verticalStrings.add(strBuilder.toString())
        }
    }
}