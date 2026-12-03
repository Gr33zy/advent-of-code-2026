import io.github.gr33zy.adventofcodeutils.grid.Cell
import io.github.gr33zy.adventofcodeutils.grid.CellValue
import io.github.gr33zy.adventofcodeutils.puzzle.AbstractDay
import io.github.gr33zy.adventofcodeutils.puzzle.PuzzleInput
import io.github.gr33zy.adventofcodeutils.puzzle.Solution
import io.github.gr33zy.adventofcodeutils.text.printSolution

fun main() {
    class Day03 : AbstractDay(3, true) {
        private fun List<List<CellValue<Char>>>.withoutRotatedSquares(topLeftTree: CellValue<Char>): List<CellValue<Char>> = this[topLeftTree.row]
            .takeLastWhile { topRightTree -> topRightTree.column > topLeftTree.column }

        private fun List<List<CellValue<Char>>>.withRotatedSquares(topLeftTree: CellValue<Char>): List<CellValue<Char>> = this
            .drop(topLeftTree.row)
            .flatMap { it.takeLastWhile { topRightTree -> topRightTree.column > topLeftTree.column } }

        private fun PuzzleInput.getNumberOfSquares(
            topRightTreesSupplier: (treesByRow: List<List<CellValue<Char>>>, currentTopLeftTree: CellValue<Char>) -> List<CellValue<Char>>
        ): Int = this['#']
            .let { trees ->
                val treesByRow = buildList {
                    for ((_, rowTrees) in trees.groupBy { it.row }.toSortedMap()) {
                        add(rowTrees)
                    }
                }

                treesByRow.fold(0) { currentTotalSquares, topLeftTrees ->
                    currentTotalSquares + topLeftTrees.fold(0) { currentRowSquares, topLeftTree ->
                        val topRightTrees = topRightTreesSupplier(treesByRow, topLeftTree)

                        currentRowSquares + topRightTrees.count { topRightTree ->
                            val rowLength = topRightTree.column - topLeftTree.column
                            val columnLength = topRightTree.row - topLeftTree.row

                            val bottomLeft = Cell.of(topLeftTree.row + rowLength, topLeftTree.column - columnLength)
                            val bottomRight = Cell.of(topRightTree.row + rowLength, topRightTree.column - columnLength)

                            this.getOrDefault(bottomLeft, '.') == '#' &&
                                    this.getOrDefault(bottomRight, '.') == '#'
                        }
                    }
                }
            }

        override fun part1(input: PuzzleInput): Solution {
            return input
                .getNumberOfSquares { treesByRow, currentTopLeftTree -> treesByRow.withoutRotatedSquares(currentTopLeftTree) }
        }

        override fun part2(input: PuzzleInput): Solution {
            return input
                .getNumberOfSquares { treesByRow, currentTopLeftTree -> treesByRow.withRotatedSquares(currentTopLeftTree) }
        }
    }

    val day = Day03()
    day.check(30 to 196)
    day.solve().printSolution()
}
