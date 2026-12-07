package aoc2016

import AocApplication

class Day13: AocApplication {
    var finalPos = Pair(0,0)
    var dimension = 0
    lateinit var map: MutableList<MutableList<Int>>
    override fun defaultPart1(input: List<String>): Any {
        finalPos = if (dimension == 10) Pair(7, 4) else Pair(31, 39)
        return super.defaultPart1(input)
    }

    override fun defaultPart2(input: List<String>): Any {
        return super.defaultPart2(input)
    }

    override fun preprocess(input: List<String>) {
        dimension = input[0].toInt()
        map = MutableList(dimension) {
            MutableList(dimension) { 0 }
        }
        for (i in 0 ..< dimension) {
            for (j in 0 ..< dimension) {
                if (!compute(i, j)) map[i][j] = -1
                else map[i][j] = Int.MAX_VALUE
            }
        }
        map[1][1] = 0
    }

    private fun compute(x: Int, y: Int): Boolean =
        (x * x + 3 * x + 2 * x * y + y + y * y).toString(2).count { it == '1' } % 2 == 0
}