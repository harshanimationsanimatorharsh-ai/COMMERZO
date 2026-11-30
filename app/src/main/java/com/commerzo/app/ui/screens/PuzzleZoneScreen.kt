
package com.commerzo.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.commerzo.app.core.game.GamePhase
import com.commerzo.app.core.game.GameSessionEngine
import com.commerzo.app.data.model.GameSessionOptions
import com.commerzo.app.core.game.GameSessionResultCard
import com.commerzo.app.core.game.GameSessionTicker
import com.commerzo.app.core.game.GameSessionTimer
import kotlin.random.Random

private data class PuzzleQuestion(
    val sequence: String,
    val answer: Int,
    val options: List<Int>,
    val explanation: String
)

private enum class PuzzleDifficulty(
    val label: String,
    val time: Int,
    val count: Int
) {
    EASY("Easy", 30, 8),
    MEDIUM("Medium", 20, 10),
    HARD("Hard", 12, 12)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PuzzleZoneScreen(onBack: () -> Unit) {
    val engine = remember { GameSessionEngine() }
    GameSessionTicker(engine)

    var difficulty by remember { mutableStateOf(PuzzleDifficulty.MEDIUM) }
    var questions by remember { mutableStateOf(emptyList<PuzzleQuestion>()) }
    var selected by remember { mutableIntStateOf(-1) }

    val index = engine.questionIndex
    val current = questions.getOrNull(index)
    val submitted = engine.phase == GamePhase.ANSWERED
    val finished = engine.isFinished
    val paused = engine.isPaused

    fun startRound() {
        val round = createPuzzleRound(difficulty)
        if (round.isEmpty()) return

        questions = round
        selected = -1

        engine.start(
            questionCount = round.size,
            sessionOptions = GameSessionOptions(
                stopwatchEnabled = true,
                countdownSeconds = difficulty.time
            )
        )
    }

    fun nextPuzzle() {
        selected = -1
        engine.nextQuestion()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Puzzle Zone 🧩", fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                },
                actions = {
                    if (questions.isNotEmpty() && !finished) {
                        if (paused) {
                            TextButton(onClick = { engine.resume() }) {
                                Text("Resume")
                            }
                        } else if (engine.phase == GamePhase.RUNNING) {
                            TextButton(onClick = { engine.pause() }) {
                                Text("Pause")
                            }
                        }
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (questions.isEmpty() && !finished) {
                item {
                    Text(
                        "Choose Difficulty",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                item {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        PuzzleDifficulty.entries.forEach { item ->
                            FilterChip(
                                selected = difficulty == item,
                                onClick = { difficulty = item },
                                label = {
                                    Text("${item.label} • ${item.time}s")
                                }
                            )
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(Modifier.padding(18.dp)) {
                            Text(
                                "PUZZLE CHALLENGE",
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(8.dp))
                            Text("${difficulty.count} puzzles per round")
                            Text("${difficulty.time} seconds per puzzle")
                            Text("Correct, wrong and skipped tracking")
                        }
                    }
                }

                item {
                    Button(
                        onClick = { startRound() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Start Puzzle Challenge")
                    }
                }
            } else if (finished) {
                item {
                    GameSessionResultCard(
                        summary = engine.summary("puzzle_zone"),
                        title = "PUZZLE COMPLETED 🎉"
                    )
                }

                item {
                    Button(
                        onClick = { startRound() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Play Again")
                    }
                }

                item {
                    OutlinedButton(
                        onClick = {
                            engine.reset()
                            questions = emptyList()
                            selected = -1
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Change Difficulty")
                    }
                }
            } else if (paused) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "PUZZLE PAUSED ⏸",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(12.dp))
                            Text("Your current progress is saved.")
                            Spacer(Modifier.height(16.dp))
                            Button(onClick = { engine.resume() }) {
                                Text("Resume")
                            }
                        }
                    }
                }
            } else if (current != null) {
                item {
                    Text(
                        "Puzzle ${index + 1} of ${questions.size}",
                        fontWeight = FontWeight.Bold
                    )
                    Text("Score: ${engine.score}")
                    Text("Time taken: ${engine.elapsedMillis / 1000L}s")
                }

                item {
                    val remaining = engine.remainingMillis ?: 0L

                    LinearProgressIndicator(
                        progress = {
                            remaining / (difficulty.time * 1000f)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Time left", fontWeight = FontWeight.Bold)
                        GameSessionTimer(engine)
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "FIND THE MISSING NUMBER",
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(20.dp))
                            Text(
                                current.sequence,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(10.dp))
                            Text("What comes next?")
                        }
                    }
                }

                item {
                    Text(
                        "Choose your answer",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(current.options) { option ->
                    OutlinedButton(
                        onClick = {
                            if (!submitted) selected = option
                        },
                        enabled = !submitted,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = if (selected == option)
                                MaterialTheme.colorScheme.secondaryContainer
                            else MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Text(
                            option.toString(),
                            fontWeight = if (selected == option)
                                FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }

                if (!submitted) {
                    item {
                        Button(
                            onClick = {
                                if (selected >= 0) {
                                    engine.submitAnswer(
                                        selected == current.answer
                                    )
                                }
                            },
                            enabled = selected >= 0,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Submit Answer")
                        }
                    }
                } else {
                    item {
                        Text(
                            when {
                                selected == -1 ->
                                    "Time up! No answer submitted."
                                selected == current.answer ->
                                    "Correct answer! ✅"
                                else ->
                                    "Correct answer: ${current.answer}"
                            },
                            fontWeight = FontWeight.Bold,
                            color = if (selected == current.answer)
                                MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.error
                        )
                        Text(current.explanation)
                    }

                    item {
                        Button(
                            onClick = { nextPuzzle() },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                if (index == questions.lastIndex)
                                    "See Result"
                                else "Next Puzzle"
                            )
                        }
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Exit Puzzle Zone")
                }
            }
        }
    }
}

private fun createPuzzleRound(
    difficulty: PuzzleDifficulty
): List<PuzzleQuestion> {
    val result = mutableListOf<PuzzleQuestion>()
    val used = mutableSetOf<String>()

    while (result.size < difficulty.count) {
        val type = Random.nextInt(4)
        val start = when (difficulty) {
            PuzzleDifficulty.EASY -> Random.nextInt(2, 8)
            PuzzleDifficulty.MEDIUM -> Random.nextInt(3, 15)
            PuzzleDifficulty.HARD -> Random.nextInt(5, 20)
        }

        val values: List<Int>
        val explanation: String

        when (type) {
            0 -> {
                val step = Random.nextInt(2, 10)
                values = (0..4).map { start + it * step }
                explanation = "Each number increases by $step."
            }

            1 -> {
                val base = Random.nextInt(2, 9)
                values = (1..5).map { base * it }
                explanation = "Each number is a multiple of $base."
            }

            2 -> {
                val base = Random.nextInt(2, 8)
                values = (1..5).map {
                    (base + it - 1) * (base + it - 1)
                }
                explanation = "These are consecutive square numbers."
            }

            else -> {
                val a = Random.nextInt(2, 9)
                val b = Random.nextInt(3, 10)
                values = listOf(a, b, a + b, a + 2 * b, 2 * a + 3 * b)
                explanation = "Each new number is the sum of the previous two."
            }
        }

        val key = values.joinToString(",")
        if (!used.add(key)) continue

        val answer = values.last()
        val options = mutableSetOf(answer)

        while (options.size < 4) {
            val candidate = answer + Random.nextInt(-12, 13)
            if (candidate > 0) options.add(candidate)
        }

        result.add(
            PuzzleQuestion(
                sequence = values.dropLast(1).joinToString("   ") + "   ?",
                answer = answer,
                options = options.shuffled(),
                explanation = explanation
            )
        )
    }

    return result.shuffled()
}
