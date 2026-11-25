package aoc2016

import AocApplication
import utils.Point
import utils.directions
import kotlin.math.abs

class Day01 : AocApplication {
    lateinit var moves: List<Pair<Int, Int>>
    override fun defaultPart1(input: List<String>): Any {
        preprocess(input)
        val pos = findFinalPos()
        return abs(pos.x) + abs(pos.y)
    }

    override fun defaultPart2(input: List<String>): Any {
        val pos = findFinalPos(true)
        return abs(pos.x) + abs(pos.y)
    }

    private fun findFinalPos(isPart2: Boolean = false): Point {
        val points = mutableSetOf<Point>()
        var pos = Point(
            0, 0
        )
        points.add(pos)
        var currHeading = 0
        moves.forEach { mv ->
            currHeading = (currHeading + mv.first + 4) % 4
            for (i in 0 ..< mv.second) {
                val newPos = Point(
                    pos.x + directions[currHeading].first,
                    pos.y + directions[currHeading].second
                )
                if (points.contains(newPos)) {
                    if (isPart2) return newPos
                } else {
                    points.add(newPos)
                }
                pos = newPos
            }
        }
        return pos
    }

    override fun preprocess(input: List<String>) {
        moves = input[0].split(", ").map { it ->
            val rot = if (it[0] == 'R') 1 else -1
            val dist = it.substring(1).toInt()
            Pair(rot, dist)
        }
    }
}