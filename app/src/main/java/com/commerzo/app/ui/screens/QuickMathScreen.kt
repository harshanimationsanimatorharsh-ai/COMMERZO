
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

private enum class QuickOperation(val title: String, val symbol: String) {
    ADDITION("Addition", "+"),
    SUBTRACTION("Subtraction", "−"),
    MULTIPLICATION("Multiplication", "×"),
    DIVISION("Division", "÷")
}

private enum class QuickDifficulty(
    val label: String,
    val time: Int,
    val range: Int
) {
    EASY("Easy", 30, 20),
    MEDIUM("Medium", 20, 100),
    HARD("Hard", 12, 500)
}

private data class QuickQuestion(
    val first: Int,
    val second: Int,
    val answer: Int,
    val options: List<Int>
)

private const val QUICK_MATH_QUESTIONS = 10

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickMathScreen(onExit: () -> Unit) {
    val engine = remember { GameSessionEngine() }
    GameSessionTicker(engine)

    var operation by remember { mutableStateOf(QuickOperation.ADDITION) }
    var difficulty by remember { mutableStateOf(QuickDifficulty.EASY) }
    var question by remember {
        mutableStateOf(generateQuickQuestion(operation, difficulty))
    }
    var selected by remember { mutableIntStateOf(-1) }
    var started by remember { mutableStateOf(false) }

    val answered = engine.phase == GamePhase.ANSWERED
    val paused = engine.isPaused
    val finished = engine.isFinished

    fun startRound() {
        selected = -1
        question = generateQuickQuestion(operation, difficulty)
        started = true

        engine.start(
            questionCount = QUICK_MATH_QUESTIONS,
            sessionOptions = GameSessionOptions(
                stopwatchEnabled = true,
                countdownSeconds = difficulty.time
            )
        )
    }

    fun nextQuestion() {
        val hasNext = engine.nextQuestion()

        if (hasNext) {
            selected = -1
            question = generateQuickQuestion(operation, difficulty)
        }
    }

    LaunchedEffect(engine.phase, engine.questionIndex, started) {
        if (started && answered && !finished) {
            selected = -1
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Quick Math ⚡", fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    TextButton(onClick = onExit) {
                        Text("Back")
                    }
                },
                actions = {
                    if (started && !finished && !answered) {
                        TextButton(
                            onClick = {
                                if (paused) engine.resume()
                                else engine.pause()
                            }
                        ) {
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
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (!started) {
                Text(
                    "QUICK MATH CHALLENGE",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold
                )

                Text("Choose an operation")

                QuickOperation.entries.chunked(2).forEach { group ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        group.forEach { item ->
                            FilterChip(
                                selected = operation == item,
                                onClick = {
                                    operation = item
                                    question = generateQuickQuestion(item, difficulty)
                                },
                                label = { Text("${item.symbol} ${item.title}") }
                            )
                        }
                    }
                }

                Text("Choose difficulty")

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    QuickDifficulty.entries.forEach { item ->
                        FilterChip(
                            selected = difficulty == item,
                            onClick = {
                                difficulty = item
                                question = generateQuickQuestion(operation, item)
                            },
                            label = { Text(item.label) }
                        )
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text("10 QUESTIONS", fontWeight = FontWeight.Bold)
                        Text("${difficulty.time} seconds per question")
                        Text("Correct, wrong and skipped tracking")
                        Text("Stopwatch and final accuracy")
                    }
                }

                Button(
                    onClick = { startRound() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Start Quick Math")
                }
            } else if (finished) {
                GameSessionResultCard(
                    summary = engine.summary("quick_math"),
                    title = "ROUND COMPLETED 🎉"
                )

                Button(
                    onClick = { startRound() },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Play Again")
                }

                OutlinedButton(
                    onClick = {
                        engine.reset()
                        started = false
                        selected = -1
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Change Settings")
                }
            } else if (paused) {
                Text(
                    "GAME PAUSED ⏸",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Button(onClick = { engine.resume() }) {
                    Text("Resume")
                }
            } else {
                Text(
                    "Question ${engine.questionIndex + 1} / $QUICK_MATH_QUESTIONS",
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Score: ${engine.score}  •  Wrong: ${engine.incorrect}  •  Skipped: ${engine.unattempted}"
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Time left")
                    GameSessionTimer(engine)
                }

                LinearProgressIndicator(
                    progress = {
                        (engine.remainingMillis ?: 0L) /
                            (difficulty.time * 1000f)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                )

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
                            .padding(vertical = 34.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(operation.title.uppercase())
                        Spacer(Modifier.height(12.dp))
                        Text(
                            "${question.first} ${operation.symbol} ${question.second}",
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text("= ?", style = MaterialTheme.typography.titleLarge)
                    }
                }

                if (!answered) {
                    Text("Select your answer", fontWeight = FontWeight.Bold)

                    question.options.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { option ->
                                Button(
                                    onClick = { selected = option },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(58.dp),
                                    enabled = selected == -1,
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Text(
                                        option.toString(),
                                        style = MaterialTheme.typography.titleLarge
                                    )
                                }
                            }
                            if (pair.size == 1) {
                                Spacer(Modifier.weight(1f))
                            }
                        }
                    }

                    Button(
                        onClick = {
                            engine.submitAnswer(selected == question.answer)
                        },
                        enabled = selected != -1,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Submit Answer")
                    }
                } else {
                    val timedOut = engine.unattempted >
                        (QUICK_MATH_QUESTIONS - engine.questionIndex - 1) +
                        (QUICK_MATH_QUESTIONS - engine.questionIndex - 1)

                    Text(
                        when {
                            engine.remainingMillis == 0L ->
                                "Time is up! Correct answer: ${question.answer}"
                            selected == question.answer ->
                                "Correct answer! ✅"
                            selected == -1 ->
                                "Time is up! Correct answer: ${question.answer}"
                            else ->
                                "Correct answer: ${question.answer}"
                        },
                        fontWeight = FontWeight.Bold,
                        color = if (selected == question.answer)
                            MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.error
                    )

                    Button(
                        onClick = { nextQuestion() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (engine.questionIndex == QUICK_MATH_QUESTIONS - 1)
                                "See Result"
                            else "Next Question"
                        )
                    }
                }

                Text("Total time: ${engine.elapsedMillis / 1000L}s")
            }

            Spacer(Modifier.weight(1f))

            OutlinedButton(
                onClick = onExit,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Exit Quick Math")
            }
        }
    }
}

private fun generateQuickQuestion(
    operation: QuickOperation,
    difficulty: QuickDifficulty
): QuickQuestion {
    val first: Int
    val second: Int
    val answer: Int

    when (operation) {
        QuickOperation.ADDITION -> {
            first = Random.nextInt(1, difficulty.range + 1)
            second = Random.nextInt(1, difficulty.range + 1)
            answer = first + second
        }

        QuickOperation.SUBTRACTION -> {
            first = Random.nextInt(2, difficulty.range + 1)
            second = Random.nextInt(1, first + 1)
            answer = first - second
        }

        QuickOperation.MULTIPLICATION -> {
            val limit = when (difficulty) {
                QuickDifficulty.EASY -> 10
                QuickDifficulty.MEDIUM -> 20
                QuickDifficulty.HARD -> 50
            }
            first = Random.nextInt(2, limit + 1)
            second = Random.nextInt(2, limit + 1)
            answer = first * second
        }

        QuickOperation.DIVISION -> {
            val limit = when (difficulty) {
                QuickDifficulty.EASY -> 10
                QuickDifficulty.MEDIUM -> 20
                QuickDifficulty.HARD -> 50
            }
            second = Random.nextInt(2, limit + 1)
            answer = Random.nextInt(2, limit + 1)
            first = second * answer
        }
    }

    val options = mutableSetOf(answer)
    val offset = maxOf(5, answer / 3)

    while (options.size < 4) {
        val candidate = answer + Random.nextInt(-offset, offset + 1)
        if (candidate >= 0) options.add(candidate)
    }

    return QuickQuestion(
        first = first,
        second = second,
        answer = answer,
        options = options.shuffled()
    )
}
