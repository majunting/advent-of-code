package aoc2016

import AocApplication

class Day09: AocApplication {
    override fun defaultPart1(input: List<String>): Any {
        val str = input.first()
        var res = 0L
        var isMarker = false
        var markedLength = 0L
        var markedRep = 0L
        var beforeMarkerX = true
        for (i in str.indices) {
            if (isMarker) {
                if (beforeMarkerX) {
                    if (str[i] == 'x') {
                        beforeMarkerX = false
                    } else {
                        markedLength = 10 * markedLength + str[i].digitToInt()
                    }
                } else {
                    if (str[i] == ')') {
                        isMarker = false
                        res += markedLength * markedRep
                        markedRep = 0
                        beforeMarkerX = true
                    } else {
                        markedRep = markedRep * 10 + str[i].digitToInt()
                    }
                }
                continue
            }
            if (markedLength > 0) {
                markedLength--
                continue
            }
            if (str[i] == '(') {
                isMarker = true
                continue
            }
            res++
        }
        return res
    }

    override fun defaultPart2(input: List<String>): Any {
        return runSubstring(input[0])
    }

    private fun runSubstring(input: String): Long {
        if (input.isEmpty()) return 0
        var res = input.split('(').first().length.toLong()
        if (res == input.length.toLong()) { return res }
        val marker = input.split('(', limit = 2)[1].split(')').first()
        val remainingString = input.split(')', limit = 2)[1]
        val markerLength = marker.split('x').first().toInt()
        val markerRep = marker.split('x').last().toLong()
        res += markerRep * runSubstring(remainingString.substring(0, markerLength))
        return res + runSubstring(remainingString.substring(markerLength))
    }

}