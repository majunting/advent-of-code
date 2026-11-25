package aoc2016

import AocApplication

class Day07: AocApplication {
    lateinit var insideWords: List<List<String>>
    lateinit var outsideWords: List<List<String>>
    override fun defaultPart1(input: List<String>): Any {
        var res = 0
        outsideWords.zip(insideWords).forEach { pr ->
            if (pr.first.count{ it -> it.hasABBA()} > 0 && pr.second.count { it.hasABBA()} == 0) res++
        }
        return res
    }

    override fun defaultPart2(input: List<String>): Any {
        return outsideWords.zip(insideWords).count { pr ->
            pr.second.containsAnyBAB(pr.first.getAllABA())
        }
    }

    override fun preprocess(input: List<String>) {
        outsideWords = input.map {
            it.split(']').map { i ->
                i.split('[').first()
            }.plus(it.split('[').first())
        }
        insideWords = input.map {
            it.split('[').drop(1).map { i ->
                i.split(']').first()
            }
        }
    }

    private fun String.hasABBA(): Boolean {
        for (i in 0 .. this.lastIndex - 3) {
            if (this[i] == this[i + 3] && this[i + 1] == this[i + 2] && this[i] != this[i + 1]) return true
        }
        return false
    }

    private fun List<String>.getAllABA(): List<String> =
        this.fold(listOf<String>()) { acc, string ->
            acc.plus(string.getABA()).distinct()
        }

    private fun String.getABA(): List<String> {
        val abaList = mutableListOf<String>()
        for (i in 0 .. this.lastIndex - 2) {
            if (this[i] == this[i + 2] && this[i] != this[i + 1]) {
                if (!abaList.contains(this.substring(i, i + 2))) {
                    abaList.add(this.substring(i, i + 2))
                }
            }
        }
        return abaList.toList()
    }

    private fun List<String>.containsAnyBAB(abaList: List<String>): Boolean =
        this.any { str ->
            abaList.any { it ->
                str.contains(it.toBAB())
            }
        }

    private fun String.toBAB(): String = this[1].plus(this[0].toString()).plus(this[1])
}