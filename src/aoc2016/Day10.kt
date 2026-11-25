package aoc2016

import AocApplication
import utils.println

class Day10: AocApplication {
    lateinit var bots: MutableMap<Int, Bot>
    lateinit var placements: List<Pair<Int, Int>> // bot : value
    lateinit var outputs: MutableMap<Int, List<Int>>
    override fun defaultPart1(input: List<String>): Any {
        if (input.size < 10) return super.defaultPart1(input)
        else {
            var res = -1
            for (i in placements) {
                res = runInstruction(i.first, i.second)
            }
//            if (res != -1) return res
            while (
                bots.any { it ->
                    it.value.microChips.size >= 2
                }
            ) {
                val keys = bots.filter { it.value.microChips.size > 1 }.keys
                keys.forEach {
                    val bot = bots[it]!!
                    val chips = bot.microChips
                    if (chips.containsAll(listOf(61, 17))) res = it
                    bots[it] = bot.copy(microChips = listOf())
                    val c1 = chips.min()
                    val c2 = chips.max()

                    if (bot.targetBots.first != -1) {
                        val ret = runInstruction(bot.targetBots.first, c1)
                        if (ret != -1) res = ret
                    } else {
                        outputs[bot.targetOutputs.first] = outputs.getOrDefault(bot.targetOutputs.first, listOf()).plus(c1)
                    }
                    if (bot.targetBots.second != -1) {
                        val ret = runInstruction(bot.targetBots.second, c2)
                        if (ret != -1) res = ret
                    } else {
                        outputs[bot.targetOutputs.second] = outputs.getOrDefault(bot.targetOutputs.second, listOf()).plus(c2)
                    }
                }
            }
            return res
        }
//        return super.defaultPart1(input)
    }

    override fun defaultPart2(input: List<String>): Any {
        var res = 1L
        outputs[0]?.forEach { res *= it }
        outputs[1]?.forEach { res *= it }
        outputs[2]?.forEach { res *= it }
        outputs[0].println()
        outputs[1].println()
        outputs[2].println()
        return res
    }

    override fun preprocess(input: List<String>) {
        bots = mutableMapOf()
        outputs = mutableMapOf()
        input.filter {
            it.startsWith("bot")
        }.forEach {
            val strings = it.split(' ')
            val value = strings[1].toInt()
            val target1 = strings[6].toInt()
            val target2 = strings[11].toInt()
            val target1Type = strings[5] == "bot"
            val target2Type = strings[10] == "bot"
            val targetBot = Pair(if (target1Type) target1 else -1, if (target2Type) target2 else -1)
            val targetOutput = Pair(if (target1Type) -1 else target1, if (target2Type) -1 else target2)
            bots[value] = Bot(value = value, targetBots = targetBot, targetOutputs = targetOutput)
        }
        placements = input.filter { it.startsWith("value") }
            .map {
                Pair(it.split(' ')[5].toInt(), it.split(' ')[1].toInt())
            }
    }

    private fun runInstruction(botVal: Int, chip: Int): Int {
        var res = -1
        val bot = bots[botVal]!!
        val chips = bot.microChips.plus(chip).distinct()
        bots[botVal] = bot.copy(microChips = chips)
        if (chips.size == 2) {
            if (chips.containsAll(listOf(61, 17))) res = botVal
            bots[botVal] = bot.copy(microChips = listOf())
            val c1 = chips.min()
            val c2 = chips.max()
            if (bot.targetBots.first != -1) {
                val ret = runInstruction(bot.targetBots.first, c1)
                if (ret != -1) res = ret
            } else {
                outputs[bot.targetOutputs.first] = outputs.getOrDefault(bot.targetOutputs.first, listOf()).plus(c1).distinct()
            }

            if (bot.targetBots.second != -1) {
                val ret = runInstruction(bot.targetBots.second, c2)
                if (ret != -1) res = ret
            } else {
                outputs[bot.targetOutputs.second] = outputs.getOrDefault(bot.targetOutputs.second, listOf()).plus(c2).distinct()
            }
        }
        return res
    }

    data class Bot (
        val value: Int,
        var microChips: List<Int> = listOf(),
        var targetBots: Pair<Int, Int> = Pair(-1, -1), // low : high
        var targetOutputs: Pair<Int, Int> = Pair(-1, -1), // low : high
    )
}