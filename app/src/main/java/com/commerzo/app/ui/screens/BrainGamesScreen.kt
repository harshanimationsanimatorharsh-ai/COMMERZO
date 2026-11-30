
package com.commerzo.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.commerzo.app.core.game.GamePhase
import com.commerzo.app.core.game.GameSessionEngine
import com.commerzo.app.core.game.GameSessionOptions
import com.commerzo.app.core.game.GameSessionResultCard
import com.commerzo.app.core.game.GameSessionTicker
import com.commerzo.app.core.game.GameSessionTimer
import kotlinx.coroutines.delay
import kotlin.random.Random

private enum class BrainDifficulty(
    val label: String,
    val startLength: Int,
    val memorizeTime: Long,
    val answerTime: Int
) {
    EASY("Easy", 3, 3500L, 25),
    MEDIUM("Medium", 4, 2500L, 20),
    HARD("Hard", 6, 1800L, 15)
}

private const val BRAIN_ROUNDS = 10

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrainGamesScreen(onBack: () -> Unit) {
    val engine = remember { GameSessionEngine() }
    GameSessionTicker(engine)

    var difficulty by remember { mutableStateOf(BrainDifficulty.EASY) }
    var round by remember { mutableIntStateOf(1) }

    var sequence by remember { mutableStateOf("") }
    var entered by remember { mutableStateOf("") }

    var started by remember { mutableStateOf(false) }
    var showing by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    val answered = engine.phase == GamePhase.ANSWERED
    val finished = engine.isFinished
    val paused = engine.isPaused

    fun startRound() {
        sequence = buildString {
            val length = (difficulty.startLength + (round - 1) / 2)
                .coerceAtMost(9)
            repeat(length) {
                append(Random.nextInt(0, 10))
            }
        }

        entered = ""
        showing = true
        message = ""
    }

    fun restartGame() {
        round = 1
        started = true
        engine.start(
            questionCount = BRAIN_ROUNDS,
            sessionOptions = GameSessionOptions(
                stopwatchEnabled = true,
                countdownSeconds = difficulty.answerTime
            )
        )
        startRound()
    }

    LaunchedEffect(round, showing, started, paused, finished) {
        if (started && showing && !paused && !finished) {
            delay(difficulty.memorizeTime)
            showing = false
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Brain Games 🧠", fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                },
                actions = {
                    if (started && !finished) {
                        if (paused) {
                            TextButton(onClick = { engine.resume() }) {
                                Text("Resume")
                            }
                        } else if (!answered) {
                            TextButton(onClick = { engine.pause() }) {
                                Text("Pause")
                            }
                        }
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (!started) {
                Text(
                    "MEMORY CHALLENGE",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold
                )

                Text("Memorize the number sequence and repeat it correctly.")

                BrainDifficulty.entries.forEach { item ->
                    FilterChip(
                        selected = difficulty == item,
                        onClick = { difficulty = item },
                        label = { Text(item.label) }
                    )
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text("10 ROUNDS", fontWeight = FontWeight.Bold)
                        Text("Sequence gets longer as you progress.")
                        Text("Each answer has a countdown.")
                        Text("Pause and resume whenever needed.")
                    }
                }

                Button(
                    onClick = { restartGame() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Start Brain Challenge")
                }
            } else if (finished) {
                itemResult@ run {
                    GameSessionResultCard(
                        summary = engine.summary("brain_games"),
                        title = "CHALLENGE COMPLETED 🎉"
                    )
                }

                Button(
                    onClick = { restartGame() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Play Again")
                }

                OutlinedButton(
                    onClick = {
                        engine.reset()
                        started = false
                        showing = false
                        entered = ""
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Change Difficulty")
                }
            } else if (paused) {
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
                            "GAME PAUSED ⏸",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text("Your round progress is saved.")

                        Button(onClick = { engine.resume() }) {
                            Text("Resume")
                        }
                    }
                }
            } else {
                Text(
                    "Round $round of $BRAIN_ROUNDS",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Text("Score: ${engine.score}")

                if (!showing) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Answer time")
                        GameSessionTimer(engine)
                    }
                } else {
                    Text("Total time: ${engine.elapsedMillis / 1000L}s")
                }

                LinearProgressIndicator(
                    progress = {
                        if (showing) 1f
                        else (engine.remainingMillis ?: 0L) /
                            (difficulty.answerTime * 1000f)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                )

                Text(
                    if (showing) "MEMORIZE THE SEQUENCE"
                    else "REPEAT THE SEQUENCE",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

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
                            .padding(26.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            if (showing) sequence else "●  ●  ●  ●",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.ExtraBold
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            if (showing) "Remember the exact order."
                            else "Time left: ${
                                (engine.remainingMillis ?: 0L) / 1000L
                            }s"
                        )
                    }
                }

                Text(
                    "Your answer: ${if (entered.isEmpty()) "—" else entered}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                if (!showing && !answered) {
                    (0..9).toList().chunked(3).forEach { rowDigits ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowDigits.forEach { digit ->
                                OutlinedButton(
                                    onClick = {
                                        if (entered.length < sequence.length) {
                                            entered += digit.toString()
                                        }
                                    },
                                    modifier = Modifier.weight(1f),
                                    enabled = entered.length < sequence.length
                                ) {
                                    Text(
                                        digit.toString(),
                                        style = MaterialTheme.typography.titleLarge
                                    )
                                }
                            }

                            repeat(3 - rowDigits.size) {
                                Spacer(Modifier.weight(1f))
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                entered = entered.dropLast(1)
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Delete")
                        }

                        Button(
                            onClick = {
                                val correct = entered == sequence
                                engine.submitAnswer(correct)
                                message = if (correct) {
                                    "Perfect memory! ✅"
                                } else {
                                    "Incorrect. Correct sequence: $sequence"
                                }
                            },
                            enabled = entered.length == sequence.length,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Submit")
                        }
                    }
                }

                if (answered) {
                    Text(
                        message,
                        fontWeight = FontWeight.Bold,
                        color = if (entered == sequence)
                            MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.error
                    )

                    Button(
                        onClick = {
                            if (round == BRAIN_ROUNDS) {
                                engine.nextQuestion()
                            } else {
                                engine.nextQuestion()
                                round++
                                startRound()
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (round == BRAIN_ROUNDS)
                                "See Final Result"
                            else "Next Round"
                        )
                    }
                }
            }

            Spacer(Modifier.weight(1f))

            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Exit Brain Games")
            }
        }
    }
}
