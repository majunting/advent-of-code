package aoc2016

import AocApplication
import utils.findTop
import utils.println

class Day04: AocApplication {
    lateinit var nameList: List<String>
    lateinit var scoreList: List<Int>
    lateinit var checksumList: List<String>
    lateinit var realRooms: MutableList<Pair<String, Int>>
    override fun defaultPart1(input: List<String>): Any {
        realRooms = mutableListOf()
        var res = 0
        for (i in nameList.indices) {
            if (nameList[i].findTop(5) == checksumList[i]) {
                res += scoreList[i]
                realRooms.add(Pair(nameList[i], scoreList[i]))
            }
        }
        return res
    }

    override fun defaultPart2(input: List<String>): Any {
        // depends on part 1 to produce realRooms list
        return realRooms.find { it ->
            val newStr = rotate(it.first, it.second)
            newStr.println()
            newStr == "northpole object storage"
        }?.second ?: 0
    }

    override fun preprocess(input: List<String>) {
        checksumList = input.map { it ->
            it.split('[').last().split(']').first()
        }
        scoreList = input.map { it ->
            it.split('[').first().split('-').last().toInt()
        }
        nameList = input.map { it ->
            it.split('[').first().split('-').dropLast(1).joinToString(separator = "-")
        }
    }

    private fun rotate(str: String, rot: Int): String =
        str.map { c ->
            if (c == '-') ' '
            else {
                'a' + ((c - 'a' + rot) % 26)
            }
        }.joinToString("")
}