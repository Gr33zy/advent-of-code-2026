import io.github.gr33zy.adventofcodeutils.collections.toEachAsInteger
import io.github.gr33zy.adventofcodeutils.math.product
import io.github.gr33zy.adventofcodeutils.puzzle.AbstractDay
import io.github.gr33zy.adventofcodeutils.puzzle.PuzzleInput
import io.github.gr33zy.adventofcodeutils.puzzle.Solution
import io.github.gr33zy.adventofcodeutils.text.printSolution

fun main() {
    class Day01 : AbstractDay(1) {
        private fun PuzzleInput.findMostCommonIds(descending: Boolean) = this.lines
            .toEachAsInteger()
            .groupingBy { it }
            .eachCount()
            .toList()
            .sortedWith(compareBy<Pair<Int, Int>> { it.second }.let { if (descending) it.reversed() else it })
            .take(3)
            .map { it.first }

        override fun part1(input: PuzzleInput): Solution {
            return input
                .findMostCommonIds(true)
                .product()
        }

        override fun part2(input: PuzzleInput): Solution {
            return input
                .findMostCommonIds(false)
                .product()
        }
    }

    val day = Day01()
    day.check(186276L to 193050L)
    day.solve().printSolution()
}
