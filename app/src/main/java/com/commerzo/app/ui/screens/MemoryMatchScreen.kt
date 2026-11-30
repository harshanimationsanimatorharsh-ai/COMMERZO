
package com.commerzo.app.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private enum class MemoryDifficulty(
    val rows: Int,
    val columns: Int
) {
    BEGINNER(4, 4),
    ADVANCED(4, 5)
}

private val memorySymbols = listOf(
    "🍎", "🚀", "🐼", "⚽", "🎧",
    "🌈", "🦋", "🍕", "🌟", "🎮"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemoryMatchScreen(onBack: () -> Unit) {
    var difficulty by remember {
        mutableStateOf(MemoryDifficulty.BEGINNER)
    }

    var deck by remember {
        mutableStateOf(createMemoryDeck(MemoryDifficulty.BEGINNER))
    }

    val flipped = remember { mutableStateListOf<Int>() }
    val matched = remember { mutableStateListOf<Int>() }

    var moves by remember { mutableIntStateOf(0) }
    var seconds by remember { mutableIntStateOf(0) }
    var paused by remember { mutableStateOf(false) }
    var checking by remember { mutableStateOf(false) }
    var completed by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    var mismatchJob by remember { mutableStateOf<Job?>(null) }

    val totalPairs = difficulty.rows * difficulty.columns / 2
    val matchCount = matched.size / 2

    fun restartGame(newDifficulty: MemoryDifficulty = difficulty) {
        mismatchJob?.cancel()
        mismatchJob = null

        difficulty = newDifficulty
        deck = createMemoryDeck(newDifficulty)
        flipped.clear()
        matched.clear()
        moves = 0
        seconds = 0
        paused = false
        checking = false
        completed = false
    }

    fun flipCard(index: Int) {
        if (
            paused ||
            completed ||
            checking ||
            index in matched ||
            index in flipped ||
            flipped.size >= 2
        ) return

        flipped.add(index)

        if (flipped.size == 2) {
            moves++

            val first = flipped[0]
            val second = flipped[1]

            if (deck[first] == deck[second]) {
                matched.add(first)
                matched.add(second)
                flipped.clear()

                if (matched.size == deck.size) {
                    completed = true
                }
            } else {
                checking = true

                mismatchJob?.cancel()
                mismatchJob = scope.launch {
                    delay(850)

                    flipped.clear()
                    checking = false
                    mismatchJob = null
                }
            }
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
                    Text("Memory Match", fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                },
                actions = {
                    TextButton(
                        onClick = { paused = !paused },
                        enabled = !completed && !checking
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        "TRAIN YOUR MEMORY",
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text(
                        "Find all matching pairs.",
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        "Remember the symbols and match them with fewer moves.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                MemoryDifficulty.entries.forEach { level ->
                    FilterChip(
                        selected = difficulty == level,
                        onClick = { restartGame(level) },
                        enabled = !checking,
                        label = {
                            Text(
                                if (level == MemoryDifficulty.BEGINNER) {
                                    "Beginner 4×4"
                                } else {
                                    "Advanced 4×5"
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
                MemoryStat("PAIRS", "$matchCount/$totalPairs", Modifier.weight(1f))
                MemoryStat("MOVES", moves.toString(), Modifier.weight(1f))
                MemoryStat("TIME", formatMemoryTime(seconds), Modifier.weight(1f))
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                if (paused) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(30.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                "GAME PAUSED",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Button(onClick = { paused = false }) {
                                Text("Resume Game")
                            }
                        }
                    }
                } else {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(difficulty.columns),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        userScrollEnabled = false
                    ) {
                        itemsIndexed(
                            items = deck,
                            key = { index, _ -> index }
                        ) { index, symbol ->
                            val isFaceUp =
                                index in flipped || index in matched

                            MemoryCard(
                                symbol = symbol,
                                faceUp = isFaceUp,
                                matched = index in matched,
                                enabled = !checking && !paused && !completed,
                                onClick = { flipCard(index) }
                            )
                        }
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
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            "MEMORY MASTER! 🏆",
                            fontWeight = FontWeight.ExtraBold,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text("All $totalPairs pairs found!")
                        Text("$moves moves • ${formatMemoryTime(seconds)}")
                    }
                }

                Button(
                    onClick = { restartGame() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Play Again")
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { restartGame() },
                        modifier = Modifier.weight(1f),
                        enabled = true
                    ) {
                        Text("Restart")
                    }

                    Button(
                        onClick = { paused = !paused },
                        modifier = Modifier.weight(1f),
                        enabled = !checking
                    ) {
                        Text(if (paused) "Resume" else "Pause")
                    }
                }
            }
        }
    }
}

@Composable
private fun MemoryCard(
    symbol: String,
    faceUp: Boolean,
    matched: Boolean,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val rotation by animateFloatAsState(
        targetValue = if (faceUp) 180f else 0f,
        animationSpec = tween(durationMillis = 320),
        label = "memoryCardFlip"
    )

    val background = when {
        matched -> Color(0xFFD7F2DF)
        faceUp -> MaterialTheme.colorScheme.primaryContainer
        else -> MaterialTheme.colorScheme.secondaryContainer
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.92f)
            .animateContentSize()
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density
            }
            .clickable(
                enabled = enabled && !faceUp,
                onClick = onClick
            ),
        shape = RoundedCornerShape(15.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (faceUp) 2.dp else 6.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = background
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(background),
            contentAlignment = Alignment.Center
        ) {
            // Keep the symbol from appearing mirrored on the back side.
            Box(
                modifier = Modifier.graphicsLayer {
                    rotationY = if (rotation > 90f) 180f else 0f
                },
                contentAlignment = Alignment.Center
            ) {
                AnimatedContent(
                    targetState = faceUp,
                    transitionSpec = {
                        fadeIn(tween(130)) togetherWith fadeOut(tween(130))
                    },
                    label = "memoryCardContent"
                ) { revealed ->
                    if (revealed) {
                        Text(
                            symbol,
                            style = MaterialTheme.typography.headlineMedium
                        )
                    } else {
                        Text(
                            "✦",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.ExtraBold,
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MemoryStat(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, style = MaterialTheme.typography.labelSmall)
            Text(
                value,
                fontWeight = FontWeight.ExtraBold,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

private fun createMemoryDeck(
    difficulty: MemoryDifficulty
): List<String> {
    val pairs = difficulty.rows * difficulty.columns / 2

    return memorySymbols
        .take(pairs)
        .flatMap { listOf(it, it) }
        .shuffled()
}

private fun formatMemoryTime(seconds: Int): String {
    return "%02d:%02d".format(seconds / 60, seconds % 60)
}
