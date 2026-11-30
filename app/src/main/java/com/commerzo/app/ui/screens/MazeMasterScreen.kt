
package com.commerzo.app.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.random.Random

private enum class MazeDifficulty(val size: Int) {
    EASY(5),
    MEDIUM(10),
    HARD(15)
}

private data class MazeCell(
    val row: Int,
    val col: Int,
    var top: Boolean = true,
    var right: Boolean = true,
    var bottom: Boolean = true,
    var left: Boolean = true,
    var visited: Boolean = false
)

private enum class MazeDirection {
    UP, DOWN, LEFT, RIGHT
}

private fun generateMaze(size: Int): List<List<MazeCell>> {
    val grid = List(size) { row ->
        List(size) { col -> MazeCell(row, col) }
    }

    val stack = ArrayDeque<MazeCell>()
    val start = grid[0][0]

    start.visited = true
    stack.addLast(start)

    while (stack.isNotEmpty()) {
        val current = stack.last()

        val neighbors = mutableListOf<Pair<MazeCell, MazeDirection>>()

        if (current.row > 0) {
            val next = grid[current.row - 1][current.col]
            if (!next.visited) neighbors.add(next to MazeDirection.UP)
        }

        if (current.row < size - 1) {
            val next = grid[current.row + 1][current.col]
            if (!next.visited) neighbors.add(next to MazeDirection.DOWN)
        }

        if (current.col > 0) {
            val next = grid[current.row][current.col - 1]
            if (!next.visited) neighbors.add(next to MazeDirection.LEFT)
        }

        if (current.col < size - 1) {
            val next = grid[current.row][current.col + 1]
            if (!next.visited) neighbors.add(next to MazeDirection.RIGHT)
        }

        if (neighbors.isEmpty()) {
            stack.removeLast()
            continue
        }

        val (next, direction) = neighbors.random()

        when (direction) {
            MazeDirection.UP -> {
                current.top = false
                next.bottom = false
            }
            MazeDirection.DOWN -> {
                current.bottom = false
                next.top = false
            }
            MazeDirection.LEFT -> {
                current.left = false
                next.right = false
            }
            MazeDirection.RIGHT -> {
                current.right = false
                next.left = false
            }
        }

        next.visited = true
        stack.addLast(next)
    }

    return grid
}

@Composable
fun MazeMasterScreen(
    onBack: () -> Unit
) {
    var difficulty by remember {
        mutableStateOf(MazeDifficulty.EASY)
    }

    var maze by remember {
        mutableStateOf(generateMaze(MazeDifficulty.EASY.size))
    }

    var playerRow by remember { mutableIntStateOf(0) }
    var playerCol by remember { mutableIntStateOf(0) }
    var moves by remember { mutableIntStateOf(0) }
    var seconds by remember { mutableIntStateOf(0) }
    var paused by remember { mutableStateOf(false) }
    var completed by remember { mutableStateOf(false) }

    fun restart(level: MazeDifficulty = difficulty) {
        difficulty = level
        maze = generateMaze(level.size)
        playerRow = 0
        playerCol = 0
        moves = 0
        seconds = 0
        paused = false
        completed = false
    }

    fun move(direction: MazeDirection) {
        if (paused || completed) return

        val cell = maze[playerRow][playerCol]

        when (direction) {
            MazeDirection.UP -> {
                if (cell.top) return
                playerRow--
            }
            MazeDirection.DOWN -> {
                if (cell.bottom) return
                playerRow++
            }
            MazeDirection.LEFT -> {
                if (cell.left) return
                playerCol--
            }
            MazeDirection.RIGHT -> {
                if (cell.right) return
                playerCol++
            }
        }

        moves++

        if (
            playerRow == difficulty.size - 1 &&
            playerCol == difficulty.size - 1
        ) {
            completed = true
        }
    }

    LaunchedEffect(paused, completed) {
        while (!paused && !completed) {
            delay(1000)
            seconds++
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Maze Master",
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                    )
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
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp)
                ) {
                    Text(
                        "FIND YOUR WAY OUT",
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                    )

                    Text(
                        "Navigate through the maze and reach the green exit."
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                MazeDifficulty.entries.forEach { level ->
                    FilterChip(
                        selected = difficulty == level,
                        onClick = { restart(level) },
                        label = {
                            Text(
                                when (level) {
                                    MazeDifficulty.EASY -> "5×5"
                                    MazeDifficulty.MEDIUM -> "10×10"
                                    MazeDifficulty.HARD -> "15×15"
                                }
                            )
                        },
                        modifier = Modifier.padding(horizontal = 3.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MazeStat("MOVES", moves.toString(), Modifier.weight(1f))
                MazeStat("TIME", formatMazeTime(seconds), Modifier.weight(1f))
                MazeStat("LEVEL", difficulty.name, Modifier.weight(1f))
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                AnimatedContent(
                    targetState = paused,
                    transitionSpec = {
                        fadeIn() togetherWith fadeOut()
                    },
                    label = "mazePause"
                ) { isPaused ->

                    if (isPaused) {
                        Card {
                            Column(
                                modifier = Modifier.padding(28.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    "GAME PAUSED",
                                    style = MaterialTheme.typography.headlineSmall
                                )
                                Button(onClick = { paused = false }) {
                                    Text("Resume")
                                }
                            }
                        }
                    } else {
                        MazeBoard(
                            maze = maze,
                            playerRow = playerRow,
                            playerCol = playerCol,
                            completed = completed,
                            onSwipe = { direction ->
                                move(direction)
                            }
                        )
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
                            "MAZE COMPLETED! 🏆",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.ExtraBold
                        )
                        Text("$moves moves • ${formatMazeTime(seconds)}")
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { restart() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("New Maze")
                }

                Button(
                    onClick = { paused = !paused },
                    enabled = !completed,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (paused) "Resume" else "Pause")
                }
            }

            Text(
                "Swipe in the direction you want to move.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun MazeBoard(
    maze: List<List<MazeCell>>,
    playerRow: Int,
    playerCol: Int,
    completed: Boolean,
    onSwipe: (MazeDirection) -> Unit
) {
    val size = maze.size

    val wallColor = MaterialTheme.colorScheme.onSurface
    val floorColor = MaterialTheme.colorScheme.surfaceVariant
    val playerColor = Color(0xFF2878E8)
    val exitColor = Color(0xFF2E9D62)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clip(RoundedCornerShape(8.dp))
            .background(floorColor)
            .pointerInput(maze, playerRow, playerCol, completed) {
                var totalX = 0f
                var totalY = 0f

                detectDragGestures(
                    onDragEnd = {
                        if (
                            kotlin.math.abs(totalX) >
                            kotlin.math.abs(totalY)
                        ) {
                            if (totalX > 0) onSwipe(MazeDirection.RIGHT)
                            else if (totalX < 0) onSwipe(MazeDirection.LEFT)
                        } else {
                            if (totalY > 0) onSwipe(MazeDirection.DOWN)
                            else if (totalY < 0) onSwipe(MazeDirection.UP)
                        }

                        totalX = 0f
                        totalY = 0f
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        totalX += dragAmount.x
                        totalY += dragAmount.y
                    }
                )
            }
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            for (row in 0 until size) {
                Row(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    for (col in 0 until size) {
                        val cell = maze[row][col]

                        val isPlayer =
                            row == playerRow && col == playerCol

                        val isExit =
                            row == size - 1 && col == size - 1

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxSize()
                                .background(
                                    when {
                                        isPlayer -> playerColor.copy(alpha = 0.15f)
                                        isExit -> exitColor.copy(alpha = 0.20f)
                                        else -> floorColor
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isPlayer) {
                                Text(
                                    "●",
                                    color = playerColor,
                                    fontSize = if (size == 15) {
                                        MaterialTheme.typography.bodySmall.fontSize
                                    } else {
                                        MaterialTheme.typography.titleMedium.fontSize
                                    }
                                )
                            } else if (isExit) {
                                Text(
                                    "★",
                                    color = exitColor,
                                    fontSize = MaterialTheme.typography.titleMedium.fontSize
                                )
                            }

                            // Draw maze walls.
                            Column(
                                modifier = Modifier.fillMaxSize()
                            ) {
                                Box(
                                    Modifier
                                        .fillMaxWidth()
                                        .weight(1f)
                                        .background(
                                            if (cell.top) wallColor else Color.Transparent
                                        )
                                )

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .weight(1f)
                                ) {
                                    Box(
                                        Modifier
                                            .weight(1f)
                                            .fillMaxSize()
                                            .background(
                                                if (cell.left) wallColor else Color.Transparent
                                            )
                                    )
                                    Box(
                                        Modifier
                                            .weight(1f)
                                            .fillMaxSize()
                                            .background(
                                                if (cell.right) wallColor else Color.Transparent
                                            )
                                    )
                                }

                                Box(
                                    Modifier
                                        .fillMaxWidth()
                                        .weight(1f)
                                        .background(
                                            if (cell.bottom) wallColor else Color.Transparent
                                        )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MazeStat(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(9.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                title,
                style = MaterialTheme.typography.labelSmall
            )
            Text(
                value,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                style = MaterialTheme.typography.titleSmall
            )
        }
    }
}

private fun formatMazeTime(seconds: Int): String {
    return "%02d:%02d".format(seconds / 60, seconds % 60)
}
