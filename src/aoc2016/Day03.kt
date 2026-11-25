package aoc2016

import AocApplication
import utils.println
import kotlin.math.max
import kotlin.math.min

class Day03: AocApplication {
    lateinit var triplets: List<List<Int>>
    override fun defaultPart1(input: List<String>): Any {
        preprocess(input)
        return triplets.count { it ->
            val max = it.max()
            val min = it.min()
            val mid = it.sum() - max - min
            max < min + mid
        }
    }

    override fun defaultPart2(input: List<String>): Any {
        preprocessPart2()
        return triplets.count { it ->
            val max = it.max()
            val min = it.min()
            val mid = it.sum() - max - min
            max < min + mid
        }
    }

    override fun preprocess(input: List<String>) {
        triplets = input.map { it ->
            val ints = it.split(" ").filter { s -> s.isNotEmpty() }
            listOf(ints[0].toInt(), ints[1].toInt(), ints[2].toInt())
        }
    }

    private fun preprocessPart2() {
        val newList = mutableListOf<List<Int>>()
        for (i in 0 .. 2) {
            for (j in 0 .. triplets.lastIndex / 3) {
                newList.add(listOf(triplets[j * 3][i], triplets[j * 3 + 1][i], triplets[j * 3 + 2][i]))
            }
        }
        triplets= newList.toList()
    }
}