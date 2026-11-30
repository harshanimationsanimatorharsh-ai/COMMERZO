
package com.commerzo.app.ui.screens

import android.content.Context
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.consume
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.abs
import kotlin.random.Random

private enum class MergeDirection {
    LEFT, RIGHT, UP, DOWN
}

private data class MergeSnapshot(
    val board: List<Int>,
    val score: Int
)

private const val MERGE_PREFS = "commerzo_number_merge"
private const val MERGE_BEST_KEY = "best_score"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NumberMergeScreen(onBack: () -> Unit) {
    val context = LocalContext.current.applicationContext

    var board by remember { mutableStateOf(createMergeBoard()) }
    var score by remember { mutableIntStateOf(0) }

    var bestScore by remember {
        mutableIntStateOf(
            context.getSharedPreferences(MERGE_PREFS, Context.MODE_PRIVATE)
                .getInt(MERGE_BEST_KEY, 0)
        )
    }

    var previous by remember { mutableStateOf<MergeSnapshot?>(null) }
    var won by remember { mutableStateOf(false) }
    var continued by remember { mutableStateOf(false) }
    var gameOver by remember { mutableStateOf(false) }

    fun restart() {
        board = createMergeBoard()
        score = 0
        previous = null
        won = false
        continued = false
        gameOver = false
    }

    fun move(direction: MergeDirection) {
        if (gameOver || (won && !continued)) return

        val result = moveMergeBoard(board, direction)
        if (result.board == board) return

        previous = MergeSnapshot(board, score)

        board = spawnMergeTile(result.board)
        score += result.points

        if (score > bestScore) {
            bestScore = score
            context.getSharedPreferences(
                MERGE_PREFS,
                Context.MODE_PRIVATE
            ).edit().putInt(MERGE_BEST_KEY, bestScore).apply()
        }

        if (!won && board.any { it == 2048 }) {
            won = true
        }

        gameOver = !hasMergeMoves(board)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Number Merge 2048", fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        "MERGE. THINK. REACH 2048.",
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text("Combine matching numbers to reach the target tile.")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MergeScoreCard(
                    "SCORE",
                    score.toString(),
                    Modifier.weight(1f)
                )
                MergeScoreCard(
                    "BEST",
                    bestScore.toString(),
                    Modifier.weight(1f)
                )
            }

            Text(
                "Swipe the board in any direction",
                fontWeight = FontWeight.SemiBold
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFB9ADA0)
                ),
                elevation = CardDefaults.cardElevation(5.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp)
                        .pointerInput(board, gameOver, won, continued) {
                            var totalX = 0f
                            var totalY = 0f

                            detectDragGestures(
                                onDragStart = {
                                    totalX = 0f
                                    totalY = 0f
                                },
                                onDrag = { change, dragAmount ->
                                    totalX += dragAmount.x
                                    totalY += dragAmount.y
                                    change.consume()
                                },
                                onDragEnd = {
                                    if (abs(totalX) > abs(totalY)) {
                                        if (totalX > 25f) move(MergeDirection.RIGHT)
                                        else if (totalX < -25f) move(MergeDirection.LEFT)
                                    } else {
                                        if (totalY > 25f) move(MergeDirection.DOWN)
                                        else if (totalY < -25f) move(MergeDirection.UP)
                                    }
                                }
                            )
                        }
                ) {
                    repeat(4) { row ->
                        Row(
                            modifier = Modifier.weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            repeat(4) { col ->
                                val value = board[row * 4 + col]
                                MergeTile(
                                    value = value,
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxSize()
                                )
                            }
                        }
                    }
                }
            }

            if (won && !continued) {
                MergeMessageCard(
                    "2048 REACHED! 🏆",
                    "Excellent! You reached the target tile."
                )
                Button(
                    onClick = { continued = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Continue Playing")
                }
            } else if (gameOver) {
                MergeMessageCard(
                    "GAME OVER",
                    "No more moves available. Final score: $score"
                )
                Button(
                    onClick = { restart() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Play Again")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        previous?.let {
                            board = it.board
                            score = it.score
                            previous = null
                            won = board.any { tile -> tile == 2048 }
                            continued = won
                            gameOver = !hasMergeMoves(board)
                        }
                    },
                    enabled = previous != null,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Undo")
                }

                OutlinedButton(
                    onClick = { restart() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Restart")
                }
            }

            Text(
                "2 + 2 = 4   •   4 + 4 = 8   •   Keep merging!",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun MergeScoreCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, style = MaterialTheme.typography.labelSmall)
            Text(
                value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

@Composable
private fun MergeTile(
    value: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .padding(2.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(mergeTileColor(value))
            .animateContentSize(),
        contentAlignment = Alignment.Center
    ) {
        AnimatedContent(
            targetState = value,
            transitionSpec = {
                (scaleIn(
                    initialScale = 0.65f,
                    animationSpec = tween(170)
                ) + fadeIn(tween(170))) togetherWith
                    (scaleOut(
                        targetScale = 0.75f,
                        animationSpec = tween(120)
                    ) + fadeOut(tween(120)))
            },
            label = "merge_tile_animation"
        ) { animatedValue ->
            if (animatedValue != 0) {
                Text(
                    animatedValue.toString(),
                    color = if (animatedValue <= 4)
                        Color(0xFF665C53)
                    else Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    style = when {
                        animatedValue >= 1024 ->
                            MaterialTheme.typography.titleMedium
                        animatedValue >= 128 ->
                            MaterialTheme.typography.titleLarge
                        else ->
                            MaterialTheme.typography.headlineSmall
                    }
                )
            } else {
                Spacer(Modifier.size(1.dp))
            }
        }
    }
}

@Composable
private fun MergeMessageCard(
    title: String,
    subtitle: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, fontWeight = FontWeight.ExtraBold)
            Text(subtitle)
        }
    }
}

private fun mergeTileColor(value: Int): Color {
    return when (value) {
        0 -> Color(0xFFCDC1B4)
        2 -> Color(0xFFEEE4DA)
        4 -> Color(0xFFEDE0C8)
        8 -> Color(0xFFF2B179)
        16 -> Color(0xFFF59563)
        32 -> Color(0xFFF67C5F)
        64 -> Color(0xFFF65E3B)
        128 -> Color(0xFFEDCF72)
        256 -> Color(0xFFEDCC61)
        512 -> Color(0xFFEDC850)
        1024 -> Color(0xFFEDC53F)
        else -> Color(0xFFEDC22E)
    }
}

private data class MergeResult(
    val board: List<Int>,
    val points: Int
)

private fun createMergeBoard(): List<Int> {
    var board = List(16) { 0 }
    board = spawnMergeTile(board)
    return spawnMergeTile(board)
}

private fun spawnMergeTile(board: List<Int>): List<Int> {
    val empty = board.indices.filter { board[it] == 0 }
    if (empty.isEmpty()) return board

    val index = empty.random()
    val value = if (Random.nextFloat() < 0.9f) 2 else 4

    return board.toMutableList().also {
        it[index] = value
    }
}

private fun moveMergeBoard(
    board: List<Int>,
    direction: MergeDirection
): MergeResult {
    val result = board.toMutableList()
    var points = 0

    for (line in 0 until 4) {
        val indices = when (direction) {
            MergeDirection.LEFT ->
                (0..3).map { line * 4 + it }

            MergeDirection.RIGHT ->
                (3 downTo 0).map { line * 4 + it }

            MergeDirection.UP ->
                (0..3).map { it * 4 + line }

            MergeDirection.DOWN ->
                (3 downTo 0).map { it * 4 + line }
        }

        val values = indices.map { board[it] }.filter { it != 0 }
        val merged = mutableListOf<Int>()

        var i = 0
        while (i < values.size) {
            if (i + 1 < values.size && values[i] == values[i + 1]) {
                val value = values[i] * 2
                merged.add(value)
                points += value
                i += 2
            } else {
                merged.add(values[i])
                i++
            }
        }

        while (merged.size < 4) merged.add(0)

        indices.forEachIndexed { index, boardIndex ->
            result[boardIndex] = merged[index]
        }
    }

    return MergeResult(result, points)
}

private fun hasMergeMoves(board: List<Int>): Boolean {
    if (board.any { it == 0 }) return true

    for (row in 0 until 4) {
        for (col in 0 until 4) {
            val value = board[row * 4 + col]

            if (col < 3 && value == board[row * 4 + col + 1]) {
                return true
            }

            if (row < 3 && value == board[(row + 1) * 4 + col]) {
                return true
            }
        }
    }

    return false
}
