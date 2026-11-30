
package com.commerzo.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.random.Random

private enum class LudoMode {
    COMPUTER, LOCAL
}

private enum class LudoPlayer {
    RED, BLUE
}

// Continuous clockwise perimeter track: 24 connected cells.
private val ludoTrack = buildList {
    for (col in 0..6) add(0 to col)
    for (row in 1..6) add(row to 6)
    for (col in 5 downTo 0) add(6 to col)
    for (row in 5 downTo 1) add(row to 0)
}

private val ludoSafeSquares = setOf(0, 6, 12, 18)

private fun ludoNextPosition(
    current: Int,
    dice: Int
): Int? {
    if (current == -1) {
        return if (dice == 6) 0 else null
    }

    val next = current + dice
    return if (next <= 24) next else null
}

@Composable
fun LudoStrategyScreen(
    onBack: () -> Unit
) {
    var mode by remember { mutableStateOf(LudoMode.COMPUTER) }
    var redTokens by remember { mutableStateOf(listOf(-1, -1)) }
    var blueTokens by remember { mutableStateOf(listOf(-1, -1)) }
    var turn by remember { mutableStateOf(LudoPlayer.RED) }
    var dice by remember { mutableIntStateOf(0) }
    var pendingRoll by remember { mutableIntStateOf(0) }
    var moves by remember { mutableIntStateOf(0) }
    var winner by remember { mutableStateOf<LudoPlayer?>(null) }
    var message by remember {
        mutableStateOf("Red: Roll the dice to begin.")
    }
    var computerThinking by remember { mutableStateOf(false) }

    val redFinished = redTokens.count { it == 24 }
    val blueFinished = blueTokens.count { it == 24 }

    fun resetGame(newMode: LudoMode = mode) {
        mode = newMode
        redTokens = listOf(-1, -1)
        blueTokens = listOf(-1, -1)
        turn = LudoPlayer.RED
        dice = 0
        pendingRoll = 0
        moves = 0
        winner = null
        computerThinking = false
        message = "Red: Roll the dice to begin."
    }

    fun finishMove(tokenIndex: Int) {
        if (winner != null || pendingRoll == 0) return

        val currentTokens =
            if (turn == LudoPlayer.RED) redTokens else blueTokens

        if (tokenIndex !in currentTokens.indices) return

        val current = currentTokens[tokenIndex]
        val next = ludoNextPosition(current, pendingRoll) ?: return

        val updated = currentTokens.toMutableList()
        updated[tokenIndex] = next

        if (turn == LudoPlayer.RED) {
            redTokens = updated
        } else {
            blueTokens = updated
        }

        var captured = false

        if (next in 0..23 && next !in ludoSafeSquares) {
            if (turn == LudoPlayer.RED) {
                val opponent = blueTokens.toMutableList()

                for (i in opponent.indices) {
                    if (opponent[i] == next) {
                        opponent[i] = -1
                        captured = true
                    }
                }

                blueTokens = opponent
            } else {
                val opponent = redTokens.toMutableList()

                for (i in opponent.indices) {
                    if (opponent[i] == next) {
                        opponent[i] = -1
                        captured = true
                    }
                }

                redTokens = opponent
            }
        }

        moves++
        pendingRoll = 0

        val finishedCount = updated.count { it == 24 }

        if (finishedCount == 2) {
            winner = turn
            message = "${turn.name} wins the match! 🏆"
            return
        }

        val extraTurn = dice == 6 || captured

        if (!extraTurn) {
            turn = if (turn == LudoPlayer.RED) {
                LudoPlayer.BLUE
            } else {
                LudoPlayer.RED
            }
        }

        message = when {
            captured -> "${turn.name}: Token captured! Extra turn."
            dice == 6 -> "${turn.name}: Six! Roll again."
            else -> "${turn.name}'s turn."
        }
    }

    fun rollDice() {
        if (
            winner != null ||
            pendingRoll != 0 ||
            computerThinking ||
            (mode == LudoMode.COMPUTER && turn == LudoPlayer.BLUE)
        ) return

        dice = Random.nextInt(1, 7)
        pendingRoll = dice

        val tokens =
            if (turn == LudoPlayer.RED) redTokens else blueTokens

        val legal = tokens.indices.filter {
            ludoNextPosition(tokens[it], dice) != null
        }

        if (legal.isEmpty()) {
            pendingRoll = 0

            if (dice != 6) {
                turn = if (turn == LudoPlayer.RED) {
                    LudoPlayer.BLUE
                } else {
                    LudoPlayer.RED
                }
            }

            message = "Rolled $dice. No valid move available."
        } else {
            message = "Rolled $dice. Select a token."
        }
    }

    // The AI completes its move synchronously after the roll.
    // No suspension occurs between setting pendingRoll and finishing the move.
    LaunchedEffect(turn, mode, winner, pendingRoll) {
        if (
            mode == LudoMode.COMPUTER &&
            turn == LudoPlayer.BLUE &&
            winner == null &&
            pendingRoll == 0
        ) {
            computerThinking = true
            message = "Computer is thinking..."

            delay(800)

            val computerDice = Random.nextInt(1, 7)
            dice = computerDice
            pendingRoll = computerDice

            val legal = blueTokens.indices.filter {
                ludoNextPosition(blueTokens[it], computerDice) != null
            }

            if (legal.isEmpty()) {
                pendingRoll = 0

                if (computerDice != 6) {
                    turn = LudoPlayer.RED
                }

                message = "Computer rolled $computerDice. No valid move."
            } else {
                val chosen = legal.maxByOrNull { index ->
                    val next = ludoNextPosition(
                        blueTokens[index],
                        computerDice
                    ) ?: -1

                    var score = next

                    if (next == 24) score += 100
                    if (
                        next in redTokens &&
                        next !in ludoSafeSquares
                    ) score += 50
                    if (
                        computerDice == 6 &&
                        blueTokens[index] == -1
                    ) score += 20
                    if (next in ludoSafeSquares) score += 5

                    score
                } ?: legal.first()

                delay(650)

                // Re-check the current state before moving.
                if (
                    winner == null &&
                    mode == LudoMode.COMPUTER &&
                    turn == LudoPlayer.BLUE &&
                    pendingRoll == computerDice
                ) {
                    finishMove(chosen)
                }
            }

            computerThinking = false
        }
    }

    val activeTokens =
        if (turn == LudoPlayer.RED) redTokens else blueTokens

    val legalTokens = if (pendingRoll > 0) {
        activeTokens.indices.filter {
            ludoNextPosition(activeTokens[it], pendingRoll) != null
        }
    } else {
        emptyList()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Ludo Strategy", fontWeight = FontWeight.Bold)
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
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(Modifier.padding(14.dp)) {
                    Text(
                        "STRATEGY BOARD",
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Plan moves, capture tokens and reach home."
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = mode == LudoMode.COMPUTER,
                    onClick = {
                        if (mode != LudoMode.COMPUTER) {
                            resetGame(LudoMode.COMPUTER)
                        }
                    },
                    label = { Text("Vs Computer") }
                )

                FilterChip(
                    selected = mode == LudoMode.LOCAL,
                    onClick = {
                        if (mode != LudoMode.LOCAL) {
                            resetGame(LudoMode.LOCAL)
                        }
                    },
                    label = { Text("Local 2 Player") }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                LudoStat("RED HOME", "$redFinished/2", Modifier.weight(1f))
                LudoStat("BLUE HOME", "$blueFinished/2", Modifier.weight(1f))
                LudoStat("MOVES", moves.toString(), Modifier.weight(1f))
            }

            LudoBoard(
                redTokens = redTokens,
                blueTokens = blueTokens,
                legalTokens = legalTokens,
                currentPlayer = turn,
                onTokenClick = { index ->
                    if (
                        !(mode == LudoMode.COMPUTER &&
                            turn == LudoPlayer.BLUE)
                    ) {
                        finishMove(index)
                    }
                }
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "DICE: ${if (dice == 0) "—" else dice}",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(message)
                }
            }

            if (winner != null) {
                Text(
                    "${winner!!.name} WINS! 🏆",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { resetGame() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("New Game")
                }

                Button(
                    onClick = { rollDice() },
                    enabled = winner == null &&
                        pendingRoll == 0 &&
                        !computerThinking &&
                        !(mode == LudoMode.COMPUTER &&
                            turn == LudoPlayer.BLUE),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (computerThinking) "Thinking..." else "Roll Dice")
                }
            }

            Text(
                "Six to leave base • Safe squares prevent captures • Exact roll to finish",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun LudoBoard(
    redTokens: List<Int>,
    blueTokens: List<Int>,
    legalTokens: List<Int>,
    currentPlayer: LudoPlayer,
    onTokenClick: (Int) -> Unit
) {
    val redColor = Color(0xFFD94343)
    val blueColor = Color(0xFF3478D4)
    val safeColor = Color(0xFFFFE8A3)
    val trackColor = MaterialTheme.colorScheme.surfaceVariant

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .background(
                MaterialTheme.colorScheme.surface,
                RoundedCornerShape(12.dp)
            )
            .padding(4.dp)
    ) {
        for (row in 0 until 7) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                for (col in 0 until 7) {
                    val trackIndex = ludoTrack.indexOf(row to col)
                    val redIndex = redTokens.indexOf(trackIndex)
                    val blueIndex = blueTokens.indexOf(trackIndex)

                    val isTrack = trackIndex >= 0
                    val isSafe = trackIndex in ludoSafeSquares

                    val cellColor = when {
                        isSafe -> safeColor
                        isTrack -> trackColor
                        row in 2..4 && col in 2..4 ->
                            MaterialTheme.colorScheme.primaryContainer
                        else -> MaterialTheme.colorScheme.surface
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxSize()
                            .padding(1.dp)
                            .background(
                                cellColor,
                                RoundedCornerShape(4.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        when {
                            redIndex >= 0 && blueIndex >= 0 -> {
                                Text("🔴🔵")
                            }

                            redIndex >= 0 -> {
                                Text(
                                    "🔴",
                                    modifier = Modifier.clickable(
                                        enabled = currentPlayer == LudoPlayer.RED &&
                                            redIndex in legalTokens
                                    ) {
                                        onTokenClick(redIndex)
                                    }
                                )
                            }

                            blueIndex >= 0 -> Text("🔵")
                            trackIndex == 0 -> Text("R", color = redColor)
                            trackIndex == 12 -> Text("B", color = blueColor)
                            row == 3 && col == 3 -> Text("🏁")
                            isSafe -> Text("★", color = Color(0xFF9B721A))
                        }
                    }
                }
            }
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Text("🔴 Red: ${redTokens.count { it == -1 }} in base")
        Text("🔵 Blue: ${blueTokens.count { it == -1 }} in base")
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        redTokens.forEachIndexed { index, _ ->
            OutlinedButton(
                onClick = { onTokenClick(index) },
                enabled = currentPlayer == LudoPlayer.RED &&
                    index in legalTokens,
                modifier = Modifier.weight(1f)
            ) {
                Text("Red ${index + 1}")
            }
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        blueTokens.forEachIndexed { index, _ ->
            OutlinedButton(
                onClick = { onTokenClick(index) },
                enabled = currentPlayer == LudoPlayer.BLUE &&
                    index in legalTokens,
                modifier = Modifier.weight(1f)
            ) {
                Text("Blue ${index + 1}")
            }
        }
    }
}

@Composable
private fun LudoStat(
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
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, style = MaterialTheme.typography.labelSmall)
            Text(value, fontWeight = FontWeight.Bold)
        }
    }
}
