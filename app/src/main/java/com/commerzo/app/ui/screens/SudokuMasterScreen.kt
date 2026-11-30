
package com.commerzo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.random.Random

private enum class SudokuDifficulty {
    EASY, MEDIUM, HARD
}

private data class SudokuPuzzle(
    val size: Int,
    val solution: List<Int>,
    val starting: List<Int>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SudokuMasterScreen(
    onBack: () -> Unit
) {
    var boardSize by remember { mutableIntStateOf(4) }
    var difficulty by remember { mutableStateOf(SudokuDifficulty.EASY) }
    var puzzle by remember { mutableStateOf(createSudokuPuzzle(4, SudokuDifficulty.EASY)) }

    val board = remember(puzzle) {
        mutableStateListOf<Int>().apply {
            addAll(puzzle.starting)
        }
    }

    var selectedCell by remember(puzzle) { mutableIntStateOf(-1) }
    var mistakes by remember(puzzle) { mutableIntStateOf(0) }
    var hints by remember(puzzle) { mutableIntStateOf(3) }
    var seconds by remember(puzzle) { mutableIntStateOf(0) }
    var paused by remember { mutableStateOf(false) }
    var completed by remember { mutableStateOf(false) }
    var showSolution by remember { mutableStateOf(false) }

    val fixedCells = remember(puzzle) {
        puzzle.starting.map { it != 0 }
    }

    val boxSize = if (boardSize == 4) 2 else 3
    val symbols = (1..boardSize).toList()

    LaunchedEffect(paused, completed) {
        while (!paused && !completed) {
            delay(1000)
            seconds++
        }
    }

    fun newGame(
        size: Int = boardSize,
        level: SudokuDifficulty = difficulty
    ) {
        boardSize = size
        difficulty = level
        puzzle = createSudokuPuzzle(size, level)
        selectedCell = -1
        mistakes = 0
        hints = 3
        seconds = 0
        paused = false
        completed = false
        showSolution = false
    }

    fun checkCompletion() {
        if (board.allIndexed { index, value ->
                value == puzzle.solution[index]
            }) {
            completed = true
        }
    }

    fun enterNumber(number: Int) {
        if (
            selectedCell < 0 ||
            fixedCells[selectedCell] ||
            paused ||
            completed
        ) return

        val correct = puzzle.solution[selectedCell] == number

        if (correct) {
            board[selectedCell] = number
            checkCompletion()
        } else {
            mistakes++
        }
    }

    fun giveHint() {
        if (hints <= 0 || selectedCell < 0 || paused || completed) return
        if (fixedCells[selectedCell]) return

        board[selectedCell] = puzzle.solution[selectedCell]
        hints--
        checkCompletion()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Sudoku Master", fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                },
                actions = {
                    TextButton(
                        onClick = { paused = !paused },
                        enabled = !completed
                    ) {
                        Text(if (paused) "Resume" else "Pause")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(4, 9).forEach { size ->
                    FilterChip(
                        selected = boardSize == size,
                        onClick = {
                            newGame(size, difficulty)
                        },
                        label = {
                            Text(if (size == 4) "4×4 Beginner" else "9×9 Standard")
                        }
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                SudokuDifficulty.entries.forEach { level ->
                    FilterChip(
                        selected = difficulty == level,
                        onClick = {
                            newGame(boardSize, level)
                        },
                        label = {
                            Text(level.name.lowercase().replaceFirstChar { it.uppercase() })
                        },
                        modifier = Modifier.padding(horizontal = 2.dp)
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    SudokuStat("TIME", formatSudokuTime(seconds))
                    SudokuStat("MISTAKES", mistakes.toString())
                    SudokuStat("HINTS", hints.toString())
                }
            }

            Text(
                "Select a cell, then enter its number.",
                style = MaterialTheme.typography.bodySmall
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
            ) {
                if (paused) {
                    Card(
                        modifier = Modifier.fillMaxSize(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text("GAME PAUSED", fontWeight = FontWeight.Bold)
                            Button(onClick = { paused = false }) {
                                Text("Resume")
                            }
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .border(
                                2.dp,
                                MaterialTheme.colorScheme.outline,
                                RoundedCornerShape(5.dp)
                            )
                    ) {
                        repeat(boardSize) { row ->
                            Row(
                                modifier = Modifier.weight(1f)
                            ) {
                                repeat(boardSize) { col ->
                                    val index = row * boardSize + col
                                    val value = board[index]
                                    val isSelected = selectedCell == index
                                    val isFixed = fixedCells[index]

                                    val background = when {
                                        isSelected ->
                                            MaterialTheme.colorScheme.primaryContainer
                                        isFixed ->
                                            MaterialTheme.colorScheme.surfaceVariant
                                        else ->
                                            MaterialTheme.colorScheme.surface
                                    }

                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxSize()
                                            .padding(0.5.dp)
                                            .background(background)
                                            .border(
                                                width = if (
                                                    (col + 1) % boxSize == 0 &&
                                                    col != boardSize - 1
                                                ) 1.5.dp else 0.4.dp,
                                                color = MaterialTheme.colorScheme.outlineVariant
                                            )
                                            .clickable(
                                                enabled = !completed
                                            ) {
                                                selectedCell = index
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            if (value == 0) "" else value.toString(),
                                            fontWeight = if (isFixed) {
                                                FontWeight.ExtraBold
                                            } else {
                                                FontWeight.SemiBold
                                            },
                                            color = if (isFixed) {
                                                MaterialTheme.colorScheme.onSurface
                                            } else {
                                                MaterialTheme.colorScheme.primary
                                            },
                                            style = MaterialTheme.typography.titleLarge
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (!paused) {
                Text(
                    "Number Pad",
                    fontWeight = FontWeight.Bold
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(if (boardSize == 4) 4 else 5),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(if (boardSize == 4) 52.dp else 100.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(symbols) { number ->
                        Button(
                            onClick = { enterNumber(number) },
                            modifier = Modifier.height(42.dp),
                            enabled = !completed
                        ) {
                            Text(number.toString())
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { giveHint() },
                        modifier = Modifier.weight(1f),
                        enabled = hints > 0 && !completed
                    ) {
                        Text("Hint")
                    }

                    OutlinedButton(
                        onClick = {
                            if (
                                selectedCell >= 0 &&
                                !fixedCells[selectedCell] &&
                                !completed
                            ) {
                                board[selectedCell] = 0
                            }
                        },
                        modifier = Modifier.weight(1f),
                        enabled = !completed
                    ) {
                        Text("Erase")
                    }
                }
            }

            if (completed) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "SUDOKU COMPLETED 🏆",
                            fontWeight = FontWeight.Bold
                        )
                        Text("Time: ${formatSudokuTime(seconds)}")
                        Text("Mistakes: $mistakes")
                    }
                }
            }

            Button(
                onClick = { newGame() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("New Puzzle")
            }

            if (showSolution) {
                Text("Solution preview is not available in this version.")
            }
        }
    }
}

@Composable
private fun SudokuStat(
    label: String,
    value: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            label,
            style = MaterialTheme.typography.labelSmall
        )
        Text(
            value,
            fontWeight = FontWeight.Bold
        )
    }
}

private fun formatSudokuTime(seconds: Int): String {
    return "%02d:%02d".format(seconds / 60, seconds % 60)
}

private fun List<Int>.allIndexed(
    predicate: (Int, Int) -> Boolean
): Boolean {
    return indices.all { index -> predicate(index, this[index]) }
}

private fun createSudokuPuzzle(
    size: Int,
    difficulty: SudokuDifficulty
): SudokuPuzzle {
    val box = if (size == 4) 2 else 3

    val base = List(size) { row ->
        List(size) { col ->
            ((row * box + row / box + col) % size) + 1
        }
    }.flatten()

    val solution = base.toMutableList()

    val rowOrder = (0 until size).toMutableList()
    val colOrder = (0 until size).toMutableList()

    val rows = rowOrder.shuffled()
    val cols = colOrder.shuffled()

    val shuffledSolution = List(size) { row ->
        List(size) { col ->
            base[rows[row] * size + cols[col]]
        }
    }.flatten()

    val symbols = (1..size).shuffled()
    val mappedSolution = shuffledSolution.map { symbols[it - 1] }

    val removalCount = when (difficulty) {
        SudokuDifficulty.EASY -> if (size == 4) 5 else 35
        SudokuDifficulty.MEDIUM -> if (size == 4) 7 else 45
        SudokuDifficulty.HARD -> if (size == 4) 9 else 52
    }

    val starting = mappedSolution.toMutableList()
    (0 until size * size).shuffled()
        .take(removalCount)
        .forEach { starting[it] = 0 }

    return SudokuPuzzle(
        size = size,
        solution = mappedSolution,
        starting = starting
    )
}
