package aoc2016

import AocApplication
import utils.println
import utils.transpose

class Day08: AocApplication {
    lateinit var rects: List<Pair<Int, Int>>
    lateinit var xRot: List<Pair<Int, Int>>
    lateinit var yRot: List<Pair<Int, Int>>
    lateinit var board: MutableList<MutableList<Boolean>>

    override fun defaultPart1(input: List<String>): Any {
        board = MutableList(50) {
            MutableList(6) { false }
        }
        input.forEach { str ->
            when {
                str.startsWith("rect") -> {
                    addRect(str)
                }
                str.startsWith("rotate col") -> {
                    rotX(str)
                }
                str.startsWith("rotate row") -> {
                    rotY(str)
                }
                else -> {}
            }
        }
        return board.sumOf { it.count { bool -> bool } }
    }

    override fun defaultPart2(input: List<String>): Any {
        val newBoard = board.transpose()
        newBoard.forEach { it.map { i ->
            if (i) '#'
            else '.'
        }.joinToString("").println() }
        return super.defaultPart2(input)
    }

    override fun preprocess(input: List<String>) {
        rects = input.filter {
            it.startsWith("rect")
        }.map {
            val str = it.split(' ').last()
            Pair(str.split('x').first().toInt(), str.split('x').last().toInt())
        }

        xRot = input.filter {
            it.startsWith("rotate col")
        }.map {
            val str = it.split("x=").last()
            Pair(str.split(' ').first().toInt(), str.split("by ").last().toInt())
        }

        yRot = input.filter {
            it.startsWith("rotate row")
        }.map {
            val str = it.split("y=").last()
            Pair(str.split(' ').first().toInt(), str.split("by ").last().toInt())
        }
    }

    private fun addRect(str: String) {
        val s = str.split(' ').last()
        val x = s.split('x').first().toInt()
        val y = s.split('x').last().toInt()
        for (i in 0 ..< x) {
            for (j in 0 ..< y) {
                board[i][j] = true
            }
        }
    }

    private fun rotX(s: String) {
        val str = s.split("x=").last()
        val row = str.split(' ').first().toInt()
        val count = str.split("by ").last().toInt()
        val currPos = mutableListOf<Int>()
        for (i in board[row].indices) {
            if (board[row][i]) currPos.add(i)
        }
        val newPos = currPos.map {
            (it + count) % board[row].size
        }
        for (i in board[row].indices) {
            board[row][i] = i in newPos
        }
    }

    private fun rotY(s: String) {
        val str = s.split("y=").last()
        val col = str.split(' ').first().toInt()
        val count = str.split("by ").last().toInt()
        val currPos = mutableListOf<Int>()
        for (i in board.indices) {
            if (board[i][col]) currPos.add(i)
        }
        val newPos = currPos.map {
            (it + count) % board.size
        }
        for (i in board.indices) {
            board[i][col] = i in newPos
        }
    }
}