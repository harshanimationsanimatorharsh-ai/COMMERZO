package com.commerzo.app.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.commerzo.app.data.model.GameDifficulty
import com.commerzo.app.data.model.GameSessionMode
import kotlinx.coroutines.delay
import kotlin.random.Random

private enum class OXGameState {
    PLAYING,
    X_WON,
    O_WON,
    DRAW
}

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun OXBattleScreen(
    onBack: () -> Unit
) {
    var mode by remember {
        mutableStateOf(GameSessionMode.PLAYER_VS_COMPUTER)
    }

    var difficulty by remember {
        mutableStateOf(GameDifficulty.MEDIUM)
    }

    val board = remember {
        mutableStateListOf<String?>().apply {
            repeat(9) { add(null) }
        }
    }

    var turn by remember { mutableStateOf("X") }
    var result by remember { mutableStateOf<OXGameState?>(null) }

    var playerWins by remember { mutableIntStateOf(0) }
    var computerWins by remember { mutableIntStateOf(0) }
    var draws by remember { mutableIntStateOf(0) }

    var moveCount by remember { mutableIntStateOf(0) }

    fun resetGame() {
        for (index in 0 until 9) {
            board[index] = null
        }

        turn = "X"
        result = null
        moveCount = 0
    }

    fun updateResult() {
        val winner = getOXWinner(board.toList())

        result = when {
            winner == "X" -> OXGameState.X_WON
            winner == "O" -> OXGameState.O_WON
            board.none { it == null } -> OXGameState.DRAW
            else -> null
        }

        if (result != null) {
            when (result) {
                OXGameState.X_WON -> playerWins++
                OXGameState.O_WON -> {
                    if (mode == GameSessionMode.LOCAL_TWO_PLAYER) {
                        computerWins++
                    } else {
                        computerWins++
                    }
                }
                OXGameState.DRAW -> draws++
                else -> Unit
            }
        }
    }

    fun makeMove(index: Int) {
        if (
            board[index] != null ||
            result != null ||
            (mode == GameSessionMode.PLAYER_VS_COMPUTER && turn != "X")
        ) {
            return
        }

        board[index] = turn
        moveCount++

        updateResult()

        if (result == null) {
            turn = if (turn == "X") "O" else "X"
        }
    }

    LaunchedEffect(
        mode,
        turn,
        result,
        board.toList()
    ) {
        if (
            mode == GameSessionMode.PLAYER_VS_COMPUTER &&
            turn == "O" &&
            result == null
        ) {
            delay(450)

            val move = chooseComputerMove(
                board = board.toList(),
                difficulty = difficulty
            )

            if (move != null && board[move] == null && result == null) {
                board[move] = "O"
                moveCount++

                updateResult()

                if (result == null) {
                    turn = "X"
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "O-X Battle",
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
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .animateContentSize(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        "THINK. PLAN. WIN.",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(5.dp))

                    Text(
                        "Challenge your strategy.",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "Three marks in a row wins the match.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Text(
                "Game Mode",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = mode == GameSessionMode.PLAYER_VS_COMPUTER,
                    onClick = {
                        mode = GameSessionMode.PLAYER_VS_COMPUTER
                        resetGame()
                        resetGame()
playerWins = 0
computerWins = 0
draws = 0
                    },
                    label = { Text("Vs Computer") }
                )

                FilterChip(
                    selected = mode == GameSessionMode.LOCAL_TWO_PLAYER,
                    onClick = {
                        mode = GameSessionMode.LOCAL_TWO_PLAYER
                        resetGame()
                        resetGame()
playerWins = 0
computerWins = 0
draws = 0
                    },
                    label = { Text("2 Players") }
                )
            }

            if (mode == GameSessionMode.PLAYER_VS_COMPUTER) {
                Text(
                    "Computer Difficulty",
                    fontWeight = FontWeight.Bold
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    GameDifficulty.entries.forEach { level ->
                        FilterChip(
                            selected = difficulty == level,
                            onClick = {
                                difficulty = level
                                resetGame()
                            },
                            label = {
                                Text(
                                    level.name.lowercase()
                                        .replaceFirstChar { it.uppercase() }
                                )
                            }
                        )
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(5.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        when {
                            result != null -> "MATCH FINISHED"
                            mode == GameSessionMode.PLAYER_VS_COMPUTER &&
                                turn == "O" -> "Computer is thinking..."
                            else -> "Player $turn's turn"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(12.dp))

                    repeat(3) { row ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(9.dp)
                        ) {
                            repeat(3) { column ->
                                val index = row * 3 + column
                                val mark = board[index]

                                val scale by animateFloatAsState(
                                    targetValue = if (mark == null) 1f else 1.06f,
                                    animationSpec = spring(),
                                    label = "tileScale"
                                )

                                Card(
                                    onClick = {
                                        makeMove(index)
                                    },
                                    enabled = mark == null &&
                                        result == null &&
                                        !(mode == GameSessionMode.PLAYER_VS_COMPUTER &&
                                            turn == "O"),
                                    modifier = Modifier
                                        .size(88.dp)
                                        .graphicsLayer {
                                            scaleX = scale
                                            scaleY = scale
                                        },
                                    shape = RoundedCornerShape(17.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = when (mark) {
                                            "X" -> MaterialTheme.colorScheme.primaryContainer
                                            "O" -> MaterialTheme.colorScheme.secondaryContainer
                                            else -> MaterialTheme.colorScheme.surfaceVariant
                                        }
                                    ),
                                    elevation = CardDefaults.cardElevation(
                                        defaultElevation = if (mark == null) 3.dp else 7.dp
                                    )
                                ) {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = mark ?: "",
                                            style = MaterialTheme.typography.displaySmall,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = if (mark == "X") {
                                                MaterialTheme.colorScheme.primary
                                            } else {
                                                MaterialTheme.colorScheme.secondary
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        if (row != 2) {
                            Spacer(Modifier.height(9.dp))
                        }
                    }
                }
            }

            AnimatedVisibility(visible = result != null) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            when (result) {
                                OXGameState.X_WON ->
                                    if (mode == GameSessionMode.LOCAL_TWO_PLAYER) {
                                        "Player X Wins! 🏆"
                                    } else {
                                        "You Win! 🏆"
                                    }

                                OXGameState.O_WON ->
                                    if (mode == GameSessionMode.LOCAL_TWO_PLAYER) {
                                        "Player O Wins! 🏆"
                                    } else {
                                        "Computer Wins!"
                                    }

                                OXGameState.DRAW -> "It's a Draw!"
                                else -> ""
                            },
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(8.dp))

                        Text("Moves played: $moveCount")

                        Button(
                            onClick = { resetGame() },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Play Again")
                        }
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(15.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    ScoreItem("X Wins", playerWins)
                    ScoreItem(
                        if (mode == GameSessionMode.LOCAL_TWO_PLAYER) {
                            "O Wins"
                        } else {
                            "CPU Wins"
                        },
                        computerWins
                    )
                    ScoreItem("Draws", draws)
                }
            }

            OutlinedButton(
                onClick = { resetGame() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Restart Match")
            }
        }
    }
}

@Composable
private fun ScoreItem(
    title: String,
    score: Int
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            score.toString(),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            title,
            style = MaterialTheme.typography.labelSmall
        )
    }
}

private val winningLines = listOf(
    listOf(0, 1, 2),
    listOf(3, 4, 5),
    listOf(6, 7, 8),
    listOf(0, 3, 6),
    listOf(1, 4, 7),
    listOf(2, 5, 8),
    listOf(0, 4, 8),
    listOf(2, 4, 6)
)

private fun getOXWinner(board: List<String?>): String? {
    for (line in winningLines) {
        val first = board[line[0]]

        if (
            first != null &&
            first == board[line[1]] &&
            first == board[line[2]]
        ) {
            return first
        }
    }

    return null
}

private fun chooseComputerMove(
    board: List<String?>,
    difficulty: GameDifficulty
): Int? {
    val available = board.indices.filter { board[it] == null }

    if (available.isEmpty()) return null

    if (difficulty == GameDifficulty.EASY) {
        return available.random()
    }

    if (
        difficulty == GameDifficulty.MEDIUM &&
        Random.nextInt(100) < 35
    ) {
        return available.random()
    }

    val mutableBoard = board.toMutableList()

    var bestScore = Int.MIN_VALUE
    var bestMove: Int? = null

    for (index in available) {
        mutableBoard[index] = "O"

        val score = minimax(
            board = mutableBoard,
            isMaximizing = false,
            depth = 0
        )

        mutableBoard[index] = null

        if (score > bestScore) {
            bestScore = score
            bestMove = index
        }
    }

    return bestMove ?: available.random()
}

private fun minimax(
    board: MutableList<String?>,
    isMaximizing: Boolean,
    depth: Int
): Int {
    when (getOXWinner(board)) {
        "O" -> return 10 - depth
        "X" -> return depth - 10
    }

    val available = board.indices.filter { board[it] == null }

    if (available.isEmpty()) return 0

    if (isMaximizing) {
        var best = Int.MIN_VALUE

        for (index in available) {
            board[index] = "O"

            best = maxOf(
                best,
                minimax(board, false, depth + 1)
            )

            board[index] = null
        }

        return best
    }

    var best = Int.MAX_VALUE

    for (index in available) {
        board[index] = "X"

        best = minOf(
            best,
            minimax(board, true, depth + 1)
        )

        board[index] = null
    }

    return best
}
