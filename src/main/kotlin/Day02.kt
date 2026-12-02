import io.github.gr33zy.adventofcodeutils.puzzle.AbstractDay
import io.github.gr33zy.adventofcodeutils.puzzle.PuzzleInput
import io.github.gr33zy.adventofcodeutils.puzzle.Solution
import io.github.gr33zy.adventofcodeutils.text.printSolution

fun main() {
    class Day02 : AbstractDay(2, true) {
        private val pattern = "roygbv"
        private val wayPointColorToIndex = pattern
            .withIndex()
            .associate { (index, wayPointColor) -> Pair(wayPointColor, index) }
        private val startColor = 'r'

        private fun getDistance(currentPosition: Char, nextPosition: Char) =
            Math.floorMod(wayPointColorToIndex[nextPosition]!! - wayPointColorToIndex[currentPosition]!!, pattern.length).let {
                if (it == 0) pattern.length else it
            }

        private fun PuzzleInput.getDistanceOfProgram() = raw
            .zipWithNext()
            .fold(getDistance(startColor, raw.first())) { currentDistance, (currentPosition, nextPosition) ->
                currentDistance + getDistance(currentPosition, nextPosition)
            }

        private fun PuzzleInput.getDistanceOfRearrangedProgram() = raw
            .groupingBy { it }
            .eachCount()
            .let { instructionCount ->
                val greedyOrderedInstructions = "${pattern.drop(1)}$startColor"
                    .filter { it in instructionCount }
                    .reversed()

                greedyOrderedInstructions
                    .zipWithNext()
                    .fold((instructionCount[startColor] ?: 0) * pattern.length) { currentDistance, (previousWayPointColor, currentWayPointColor) ->
                        currentDistance +
                                getDistance(previousWayPointColor, currentWayPointColor) +
                                (instructionCount[currentWayPointColor]!! - 1) * pattern.length
                    }
        }

        override fun part1(input: PuzzleInput): Solution {
            return input
                .getDistanceOfProgram()
        }

        override fun part2(input: PuzzleInput): Solution {
            return input
                .getDistanceOfRearrangedProgram()
        }
    }

    val day = Day02()
    day.check(16 to 32)
    day.solve().printSolution()
}
