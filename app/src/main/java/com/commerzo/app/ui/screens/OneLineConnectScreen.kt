
package com.commerzo.app.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.consume
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import kotlin.math.hypot

private val oneLinePathColor = Color(0xFF3979E8)
private val oneLineStartColor = Color(0xFF20A66A)
private val oneLineEndColor = Color(0xFFE69A32)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OneLineConnectScreen(
    onBack: () -> Unit
) {
    var boardSize by remember { mutableIntStateOf(3) }

    val path = remember(boardSize) {
        mutableStateListOf<Int>()
    }

    var isDrawing by remember(boardSize) {
        mutableStateOf(false)
    }

    var isCompleted by remember(boardSize) {
        mutableStateOf(false)
    }

    var attempts by remember(boardSize) {
        mutableIntStateOf(0)
    }

    var message by remember(boardSize) {
        mutableStateOf("Start from the green dot.")
    }

    val totalDots = boardSize * boardSize

    val solutionPath = remember(boardSize) {
        createSnakePath(boardSize)
    }

    val startNode = solutionPath.first()
    val finishNode = solutionPath.last()

    fun resetGame() {
        path.clear()
        isDrawing = false
        isCompleted = false
        message = "Start from the green dot."
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "One Line Connect",
                        fontWeight = FontWeight.Bold
                    )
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
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        "ONE STROKE. ALL DOTS.",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "Connect every dot using one continuous line.",
                        fontWeight = FontWeight.SemiBold
                    )

                    Text(
                        "You can lift your finger and continue from the last dot.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Text(
                "Choose Grid Size",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                listOf(3, 4, 5).forEach { level ->
                    FilterChip(
                        selected = boardSize == level,
                        onClick = {
                            if (boardSize != level) {
                                boardSize = level
                            }
                        },
                        label = { Text("${level}×${level}") },
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        "Connected",
                        style = MaterialTheme.typography.labelSmall
                    )
                    Text(
                        "${path.size}/$totalDots",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        "Attempts",
                        style = MaterialTheme.typography.labelSmall
                    )
                    Text(
                        attempts.toString(),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(5.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .padding(12.dp)
                        .pointerInput(boardSize, isCompleted) {
                            detectDragGestures(
                                onDragStart = { position ->
                                    if (!isCompleted) {
                                        val node = findNearestNode(
                                            position,
                                            size,
                                            boardSize
                                        )

                                        if (path.isEmpty()) {
                                            if (node == startNode) {
                                                path.add(startNode)
                                                isDrawing = true
                                                attempts++
                                                message =
                                                    "Keep connecting adjacent dots."
                                            } else {
                                                isDrawing = false
                                                message =
                                                    "Start from the green dot."
                                            }
                                        } else {
                                            val lastNode = path.last()

                                            if (node == lastNode) {
                                                isDrawing = true
                                                message =
                                                    "Continue from your last dot."
                                            } else {
                                                isDrawing = false
                                                message =
                                                    "Continue from the blue endpoint."
                                            }
                                        }
                                    }
                                },
                                onDrag = { change, _ ->
                                    if (isDrawing && !isCompleted) {
                                        val node = findNearestNode(
                                            change.position,
                                            size,
                                            boardSize
                                        )

                                        if (node != null && path.isNotEmpty()) {
                                            val previous = path.last()

                                            if (
                                                node != previous &&
                                                isAdjacent(
                                                    previous,
                                                    node,
                                                    boardSize
                                                ) &&
                                                node !in path
                                            ) {
                                                if (
                                                    node == finishNode &&
                                                    path.size != totalDots - 1
                                                ) {
                                                    message =
                                                        "Save the orange dot for last."
                                                } else {
                                                    path.add(node)

                                                    if (
                                                        path.size == totalDots &&
                                                        node == finishNode
                                                    ) {
                                                        isCompleted = true
                                                        isDrawing = false
                                                        message =
                                                            "Puzzle completed! 🎉"
                                                    } else {
                                                        message =
                                                            "Good! Keep going."
                                                    }
                                                }
                                            }
                                        }

                                        change.consume()
                                    }
                                },
                                onDragEnd = {
                                    isDrawing = false

                                    if (!isCompleted && path.isNotEmpty()) {
                                        message =
                                            "Continue by touching the last blue dot."
                                    }
                                },
                                onDragCancel = {
                                    isDrawing = false
                                }
                            )
                        }
                ) {
                    val spacing =
                        size.minDimension / (boardSize + 1).toFloat()
                    val margin = spacing

                    fun positionOf(index: Int): Offset {
                        val row = index / boardSize
                        val col = index % boardSize

                        return Offset(
                            x = margin + col * spacing,
                            y = margin + row * spacing
                        )
                    }

                    for (index in 0 until path.size - 1) {
                        drawLine(
                            color = oneLinePathColor,
                            start = positionOf(path[index]),
                            end = positionOf(path[index + 1]),
                            strokeWidth = spacing * 0.13f,
                            cap = StrokeCap.Round
                        )
                    }

                    for (index in 0 until totalDots) {
                        val center = positionOf(index)

                        val dotColor = when {
                            index == startNode -> oneLineStartColor
                            index == finishNode -> oneLineEndColor
                            index in path -> oneLinePathColor
                            else -> Color.Gray
                        }

                        drawCircle(
                            color = dotColor.copy(alpha = 0.18f),
                            radius = spacing * 0.27f,
                            center = center
                        )

                        drawCircle(
                            color = dotColor,
                            radius = spacing * 0.15f,
                            center = center
                        )

                        if (index in path) {
                            drawCircle(
                                color = Color.White,
                                radius = spacing * 0.055f,
                                center = center
                            )
                        }
                    }
                }
            }

            Text(
                message,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (isCompleted) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurface
                }
            )

            if (isCompleted) {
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
                            "LEVEL COMPLETED 🏆",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text("All $totalDots dots connected in one line!")
                    }
                }

                Button(
                    onClick = { resetGame() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Play Again")
                }
            } else {
                OutlinedButton(
                    onClick = { resetGame() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Reset Puzzle")
                }
            }

            Spacer(Modifier.height(2.dp))

            Text(
                "Green = Start   •   Orange = Finish   •   Blue = Your path",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun createSnakePath(boardSize: Int): List<Int> {
    val result = mutableListOf<Int>()

    for (row in 0 until boardSize) {
        if (row % 2 == 0) {
            for (col in 0 until boardSize) {
                result.add(row * boardSize + col)
            }
        } else {
            for (col in boardSize - 1 downTo 0) {
                result.add(row * boardSize + col)
            }
        }
    }

    return result
}

private fun isAdjacent(
    first: Int,
    second: Int,
    boardSize: Int
): Boolean {
    val firstRow = first / boardSize
    val firstCol = first % boardSize
    val secondRow = second / boardSize
    val secondCol = second % boardSize

    val rowDifference = kotlin.math.abs(firstRow - secondRow)
    val colDifference = kotlin.math.abs(firstCol - secondCol)

    return rowDifference + colDifference == 1
}

private fun findNearestNode(
    position: Offset,
    canvasSize: IntSize,
    boardSize: Int
): Int? {
    val spacing = minOf(
        canvasSize.width,
        canvasSize.height
    ).toFloat() / (boardSize + 1)

    val margin = spacing
    val maxDistance = spacing * 0.42f

    var nearestIndex: Int? = null
    var nearestDistance = Float.MAX_VALUE

    for (index in 0 until boardSize * boardSize) {
        val row = index / boardSize
        val col = index % boardSize

        val center = Offset(
            x = margin + col * spacing,
            y = margin + row * spacing
        )

        val distance = hypot(
            position.x - center.x,
            position.y - center.y
        )

        if (distance < nearestDistance) {
            nearestDistance = distance
            nearestIndex = index
        }
    }

    return if (nearestDistance <= maxDistance) {
        nearestIndex
    } else {
        null
    }
}
