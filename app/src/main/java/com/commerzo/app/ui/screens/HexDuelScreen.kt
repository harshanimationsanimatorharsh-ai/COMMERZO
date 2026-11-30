
package com.commerzo.app.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.random.Random
import java.util.PriorityQueue

private enum class HexMode {
    COMPUTER,
    LOCAL
}

private val hexRed = Color(0xFFE64B55)
private val hexBlue = Color(0xFF3979E8)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HexDuelScreen(onBack: () -> Unit) {
    var size by remember { mutableIntStateOf(5) }
    var mode by remember { mutableStateOf(HexMode.COMPUTER) }
    var difficulty by remember { mutableStateOf("MEDIUM") }

    var board by remember {
        mutableStateOf(List(25) { 0 })
    }

    var turn by remember { mutableIntStateOf(1) }
    var winner by remember { mutableIntStateOf(0) }
    var redWins by remember { mutableIntStateOf(0) }
    var blueWins by remember { mutableIntStateOf(0) }
    var draws by remember { mutableIntStateOf(0) }
    var thinking by remember { mutableStateOf(false) }

    // Explicit size parameter prevents reset from using the previous board size.
    fun reset(newSize: Int = size) {
        size = newSize
        board = List(newSize * newSize) { 0 }
        turn = 1
        winner = 0
        thinking = false
    }

    fun place(index: Int, player: Int) {
        if (
            winner != 0 ||
            index !in board.indices ||
            board[index] != 0
        ) return

        val updated = board.toMutableList()
        updated[index] = player
        board = updated

        val connected = hasHexConnection(updated, size, player)

        when {
            connected -> {
                winner = player
                if (player == 1) redWins++ else blueWins++
            }

            updated.none { it == 0 } -> {
                winner = 3
                draws++
            }

            else -> {
                turn = if (player == 1) 2 else 1
            }
        }
    }

    LaunchedEffect(board, turn, mode, winner, difficulty, size) {
        if (
            mode == HexMode.COMPUTER &&
            turn == 2 &&
            winner == 0
        ) {
            thinking = true
            delay(400)

            val move = chooseHexMove(board, size, difficulty)

            if (
                move != null &&
                move in board.indices &&
                board[move] == 0 &&
                winner == 0
            ) {
                place(move, 2)
            }

            thinking = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Hex Duel", fontWeight = FontWeight.Bold)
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp, vertical = 10.dp),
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
                Column(Modifier.padding(16.dp)) {
                    Text(
                        "CONNECT YOUR SIDES",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Red: Left → Right  |  Blue: Top → Bottom",
                        fontWeight = FontWeight.SemiBold
                    )
                    Text("Place stones strategically. No dice, no luck.")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf(5, 7, 9).forEach { boardSize ->
                    FilterChip(
                        selected = size == boardSize,
                        onClick = {
                            if (size != boardSize) {
                                reset(boardSize)
                            }
                        },
                        label = { Text("${boardSize}×${boardSize}") }
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterChip(
                    selected = mode == HexMode.COMPUTER,
                    onClick = {
                        if (mode != HexMode.COMPUTER) {
                            mode = HexMode.COMPUTER
                            reset()
                        }
                    },
                    label = { Text("Vs Computer") }
                )

                FilterChip(
                    selected = mode == HexMode.LOCAL,
                    onClick = {
                        if (mode != HexMode.LOCAL) {
                            mode = HexMode.LOCAL
                            reset()
                        }
                    },
                    label = { Text("2 Players") }
                )
            }

            if (mode == HexMode.COMPUTER) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    listOf("EASY", "MEDIUM", "HARD").forEach { level ->
                        FilterChip(
                            selected = difficulty == level,
                            onClick = {
                                if (difficulty != level) {
                                    difficulty = level
                                    reset()
                                }
                            },
                            label = {
                                Text(
                                    level.lowercase()
                                        .replaceFirstChar { it.uppercase() }
                                )
                            }
                        )
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        when {
                            winner == 1 -> "RED WINS! 🏆"
                            winner == 2 -> "BLUE WINS! 🏆"
                            winner == 3 -> "DRAW!"
                            thinking -> "Blue is thinking..."
                            turn == 1 -> "Red's turn"
                            else -> "Blue's turn"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (turn == 1) hexRed else hexBlue
                    )

                    Spacer(Modifier.height(8.dp))

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        repeat(size) { rowIndex ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                repeat(size) { columnIndex ->
                                    val index = rowIndex * size + columnIndex
                                    val stone = board.getOrElse(index) { 0 }

                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .aspectRatio(1f)
                                            .clickable(
                                                enabled = stone == 0 &&
                                                    winner == 0 &&
                                                    !thinking &&
                                                    !(
                                                        mode == HexMode.COMPUTER &&
                                                            turn == 2
                                                        )
                                            ) {
                                                place(index, turn)
                                            },
                                        shape = CircleShape,
                                        color = when (stone) {
                                            1 -> hexRed
                                            2 -> hexBlue
                                            else -> MaterialTheme.colorScheme.surfaceVariant
                                        },
                                        shadowElevation = if (stone == 0) 1.dp else 4.dp
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (stone != 0) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(9.dp)
                                                        .background(
                                                            Color.White.copy(alpha = 0.65f),
                                                            CircleShape
                                                        )
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(8.dp))

                    Text(
                        "Red connects left-to-right",
                        color = hexRed,
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text(
                        "Blue connects top-to-bottom",
                        color = hexBlue,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    HexScore("Red", redWins, hexRed)
                    HexScore(
                        if (mode == HexMode.COMPUTER) "CPU" else "Blue",
                        blueWins,
                        hexBlue
                    )
                    HexScore("Draw", draws, MaterialTheme.colorScheme.onSurface)
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Text(
                    "Moves: ${board.count { it != 0 }}",
                    modifier = Modifier.padding(12.dp),
                    fontWeight = FontWeight.SemiBold
                )
            }

            TextButton(onClick = { reset() }) {
                Text("Restart Match")
            }
        }
    }
}

@Composable
private fun HexScore(
    label: String,
    score: Int,
    color: Color
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            score.toString(),
            color = color,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Text(label, style = MaterialTheme.typography.labelSmall)
    }
}

private val hexDirections = listOf(
    -1 to 0,
    -1 to 1,
    0 to -1,
    0 to 1,
    1 to -1,
    1 to 0
)

private fun hexNeighbours(index: Int, size: Int): List<Int> {
    val row = index / size
    val col = index % size

    return hexDirections.mapNotNull { (dr, dc) ->
        val nextRow = row + dr
        val nextCol = col + dc

        if (
            nextRow in 0 until size &&
            nextCol in 0 until size
        ) {
            nextRow * size + nextCol
        } else {
            null
        }
    }
}

private fun hasHexConnection(
    board: List<Int>,
    size: Int,
    player: Int
): Boolean {
    val queue = ArrayDeque<Int>()
    val visited = mutableSetOf<Int>()

    if (player == 1) {
        for (row in 0 until size) {
            val index = row * size
            if (board[index] == player) {
                queue.add(index)
                visited.add(index)
            }
        }
    } else {
        for (col in 0 until size) {
            if (board[col] == player) {
                queue.add(col)
                visited.add(col)
            }
        }
    }

    while (queue.isNotEmpty()) {
        val current = queue.removeFirst()
        val row = current / size
        val col = current % size

        if (
            (player == 1 && col == size - 1) ||
            (player == 2 && row == size - 1)
        ) {
            return true
        }

        for (next in hexNeighbours(current, size)) {
            if (board[next] == player && visited.add(next)) {
                queue.add(next)
            }
        }
    }

    return false
}

private fun chooseHexMove(
    board: List<Int>,
    size: Int,
    difficulty: String
): Int? {
    val available = board.indices.filter { board[it] == 0 }
    if (available.isEmpty()) return null

    if (difficulty == "EASY") return available.random()

    if (difficulty == "MEDIUM" && Random.nextInt(100) < 28) {
        return available.random()
    }

    var bestMove = available.random()
    var bestScore = Int.MIN_VALUE

    for (move in available) {
        val candidate = board.toMutableList()
        candidate[move] = 2

        val blueDistance = hexPathCost(candidate, size, 2)
        val redDistance = hexPathCost(candidate, size, 1)

        val score = redDistance * 3 - blueDistance * 2

        if (score > bestScore) {
            bestScore = score
            bestMove = move
        }
    }

    return bestMove
}

private fun hexPathCost(
    board: List<Int>,
    size: Int,
    player: Int
): Int {
    val distances = IntArray(board.size) { Int.MAX_VALUE }
    val queue = PriorityQueue<Pair<Int, Int>>(
        compareBy { it.first }
    )

    if (player == 1) {
        for (row in 0 until size) {
            val index = row * size
            if (board[index] != 2) {
                val cost = if (board[index] == 1) 0 else 1
                distances[index] = cost
                queue.add(cost to index)
            }
        }
    } else {
        for (col in 0 until size) {
            if (board[col] != 1) {
                val cost = if (board[col] == 2) 0 else 1
                distances[col] = cost
                queue.add(cost to col)
            }
        }
    }

    while (queue.isNotEmpty()) {
        val (distance, current) = queue.poll()

        if (distance != distances[current]) continue

        val row = current / size
        val col = current % size

        if (
            (player == 1 && col == size - 1) ||
            (player == 2 && row == size - 1)
        ) {
            return distance
        }

        for (next in hexNeighbours(current, size)) {
            val opponent = if (player == 1) 2 else 1
            if (board[next] == opponent) continue

            val stepCost = if (board[next] == player) 0 else 1
            val newDistance = distance + stepCost

            if (newDistance < distances[next]) {
                distances[next] = newDistance
                queue.add(newDistance to next)
            }
        }
    }

    return size * size
}
