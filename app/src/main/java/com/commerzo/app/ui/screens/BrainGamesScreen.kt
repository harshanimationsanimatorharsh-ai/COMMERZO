
package com.commerzo.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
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
    var difficulty by remember { mutableStateOf(BrainDifficulty.EASY) }

    var round by remember { mutableIntStateOf(1) }
    var score by remember { mutableIntStateOf(0) }
    var wrong by remember { mutableIntStateOf(0) }
    var skipped by remember { mutableIntStateOf(0) }

    var sequence by remember { mutableStateOf("") }
    var entered by remember { mutableStateOf("") }

    var started by remember { mutableStateOf(false) }
    var showing by remember { mutableStateOf(false) }
    var answered by remember { mutableStateOf(false) }
    var paused by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }

    var secondsLeft by remember { mutableIntStateOf(20) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }
    var message by remember { mutableStateOf("") }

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
        answered = false
        paused = false
        secondsLeft = difficulty.answerTime
        message = ""
    }

    fun restartGame() {
        round = 1
        score = 0
        wrong = 0
        skipped = 0
        elapsedSeconds = 0
        started = true
        finished = false
        startRound()
    }

    LaunchedEffect(round, showing, started, paused, finished) {
        if (started && showing && !paused && !finished) {
            delay(difficulty.memorizeTime)
            showing = false
        }
    }

    LaunchedEffect(round, showing, paused, answered, finished, started) {
        if (!started || showing || paused || answered || finished) {
            return@LaunchedEffect
        }

        while (secondsLeft > 0 && !paused && !answered && !finished) {
            delay(1000)
            secondsLeft--
        }

        if (secondsLeft == 0 && !answered && !paused && !finished) {
            skipped++
            answered = true
            message = "Time up! Correct sequence: $sequence"
        }
    }

    LaunchedEffect(started, paused, finished) {
        while (started && !paused && !finished) {
            delay(1000)
            elapsedSeconds++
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
                        TextButton(onClick = { paused = !paused }) {
                            Text(if (paused) "Resume" else "Pause")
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
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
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
                            "CHALLENGE COMPLETED 🎉",
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "$score / $BRAIN_ROUNDS",
                            style = MaterialTheme.typography.displayMedium,
                            fontWeight = FontWeight.ExtraBold
                        )

                        Text("Correct: $score")
                        Text("Wrong: $wrong")
                        Text("Skipped: $skipped")
                        Text("Time taken: ${elapsedSeconds}s")

                        Text(
                            "Accuracy: ${score * 100 / BRAIN_ROUNDS}%",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Button(
                    onClick = { restartGame() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Play Again")
                }

                OutlinedButton(
                    onClick = {
                        started = false
                        finished = false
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

                        Button(onClick = { paused = false }) {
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

                Text("Score: $score  •  Time: ${elapsedSeconds}s")

                LinearProgressIndicator(
                    progress = {
                        if (showing) 1f
                        else secondsLeft / difficulty.answerTime.toFloat()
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
                            else "Time left: ${secondsLeft}s"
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
                                answered = true

                                if (entered == sequence) {
                                    score++
                                    message = "Perfect memory! ✅"
                                } else {
                                    wrong++
                                    message = "Incorrect. Correct sequence: $sequence"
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
                                finished = true
                            } else {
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
