package utils

import AocApplication
import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readText
import kotlin.math.sqrt

fun readInput(year: Int, name: String) = Path("src/aoc$year/resources/$name.txt").readText().trim().lines()

/**
 * Converts string to md5 hash.
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)

fun Pair<Int, Int>.plus(b: Pair<Int, Int>) = Pair(this.first + b.first, this.second + b.second)

fun <T> List<List<T>>.transpose(): List<List<T>> {
    val cols = firstOrNull()?.size ?: return emptyList()
    return List(cols) { col ->
        List(size) { row ->
            this[row][col]
        }
    }
}

data class Point3D(
    val x: Double,
    val y: Double,
    val z: Double,
)

data class Point(
    val x: Long,
    val y: Long,
)

data class Node<T>(
    val value: T,
    val children: MutableList<T> = mutableListOf()
)

fun distance3D(p1: Point3D, p2: Point3D): Double =
    sqrt((p1.x - p2.x).times(p1.x - p2.x) + (p1.y - p2.y).times(p1.y - p2.y) + (p1.z - p2.z).times(p1.z - p2.z))

fun String.longNumPlus(str: String): String {
    val res = StringBuilder()
    var i = 1
    var carry = 0
    while (i <= this.length || i <= str.length) {
        val idx1 = this.length - i
        val idx2 = str.length - i
        val num1 = if (idx1 < 0) 0 else this[idx1].digitToInt()
        val num2 = if (idx2 < 0) 0 else str[idx2].digitToInt()
        val sum = num1 + num2 + carry
        res.insert(0, sum % 10)
        carry = if (sum >= 10) 1 else 0
        i++
    }
    if (carry == 1) res.insert(0, 1)
    return res.toString()
}

fun String.findTop(n: Int): String {
    val count = MutableList(26) {0}
    this.forEach { c ->
        if (c != '-') {
            count[c - 'a']++
        }
    }
    val res = StringBuilder()
    for (i in 0 ..< n) {
        var max = 0
        var maxIdx = 0
        var idx = 0
        while (idx < 26) {
            if (count[idx] > max) {
                max = count[idx]
                maxIdx = idx
            }
            idx++
        }
        count[maxIdx] = 0
        val newC: Char = 'a' + maxIdx
        res.append(newC)
    }
    return res.toString()
}

// clockwise direction, north - east - south - west
val directions = listOf(Pair(-1, 0), Pair(0, 1), Pair(1, 0), Pair(0, -1))

val allDirections = directions.plus(listOf(Pair(-1, 1), Pair(1, 1), Pair(1, -1), Pair(-1, -1)))

fun chooseClass(year: Int, day: Int): AocApplication =
    when (year) {
        2016 -> when (day) {
            1 -> aoc2016.Day01()
            2 -> aoc2016.Day02()
            3 -> aoc2016.Day03()
            4 -> aoc2016.Day04()
            5 -> aoc2016.Day05()
            6 -> aoc2016.Day06()
            7 -> aoc2016.Day07()
            8 -> aoc2016.Day08()
            9 -> aoc2016.Day09()
            10 -> aoc2016.Day10()
            11 -> aoc2016.Day11()
            12 -> aoc2016.Day12()
            13 -> aoc2016.Day13()
            14 -> aoc2016.Day14()
            15 -> aoc2016.Day15()
            16 -> aoc2016.Day16()
            17 -> aoc2016.Day17()
            18 -> aoc2016.Day18()
            19 -> aoc2016.Day19()
            20 -> aoc2016.Day20()
            21 -> aoc2016.Day21()
            22 -> aoc2016.Day22()
            23 -> aoc2016.Day23()
            24 -> aoc2016.Day24()
            25 -> aoc2016.Day25()
            else -> throw IllegalArgumentException("Unknown day for $year: $day")
        }

        2024 -> when (day) {
            9 -> aoc2024.Day09()
            10 -> aoc2024.Day10()
            11 -> aoc2024.Day11()
            12 -> aoc2024.Day12()
            13 -> aoc2024.Day13()
            14 -> aoc2024.Day14()
            15 -> aoc2024.Day15()
            16 -> aoc2024.Day16()
            17 -> aoc2024.Day17()
            18 -> aoc2024.Day18()
            19 -> aoc2024.Day19()
            20 -> aoc2024.Day20()
            21 -> aoc2024.Day21()
            22 -> aoc2024.Day22()
            23 -> aoc2024.Day23()
            24 -> aoc2024.Day24()
            25 -> aoc2024.Day25()
            else -> throw IllegalArgumentException("Unknown day for $year: $day")
        }

        2025 -> when (day) {
            1 -> aoc2025.Day01()
            2 -> aoc2025.Day02()
            3 -> aoc2025.Day03()
            4 -> aoc2025.Day04()
            5 -> aoc2025.Day05()
            6 -> aoc2025.Day06()
            7 -> aoc2025.Day07()
            8 -> aoc2025.Day08()
            9 -> aoc2025.Day09()
            10 -> aoc2025.Day10()
            11 -> aoc2025.Day11()
            12 -> aoc2025.Day12()
            else -> throw IllegalArgumentException("Unknown day for $year: $day")
        }

        else -> throw IllegalArgumentException("Unknown year: $year")
    }
