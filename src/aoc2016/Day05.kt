package aoc2016

import AocApplication
import utils.md5

class Day05: AocApplication {
    override fun defaultPart1(input: List<String>): Any {
        val inputVal = input[0]
        val res = StringBuilder()
        var idx = 0L
        for (i in 0 .. 7) {
            while (true) {
                val md5Val = inputVal.plus(idx++).md5()
                if (md5Val.startsWith("00000")) {
                    res.append(md5Val[5])
                    break
                }
            }
        }
        return res.toString()
    }

    override fun defaultPart2(input: List<String>): Any {
        val inputVal = input[0]
        val res = MutableList(8) {Pair(false, '0')}
        var idx = 0L
        while (true) {
            val md5Val = inputVal.plus(idx++).md5()
            if (md5Val.startsWith("00000")) {
                val posVal = md5Val[5]
                val value = md5Val[6]
                if (posVal.isDigit()) {
                    val pos = posVal.digitToInt()
                    if (pos < 8 && !res[pos].first) {
                        res[pos] = Pair(true, value)
                        if (res.count { !it.first } == 0) break
                    }
                }
            }
        }
        return res.map { it.second }.joinToString("")
    }


}