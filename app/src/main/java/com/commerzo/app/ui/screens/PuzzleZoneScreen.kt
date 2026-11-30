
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
import kotlinx.coroutines.delay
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
    var difficulty by remember { mutableStateOf(PuzzleDifficulty.MEDIUM) }
    var questions by remember { mutableStateOf(emptyList<PuzzleQuestion>()) }

    var index by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var wrong by remember { mutableIntStateOf(0) }
    var unattempted by remember { mutableIntStateOf(0) }

    var selected by remember { mutableIntStateOf(-1) }
    var submitted by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var paused by remember { mutableStateOf(false) }

    var secondsLeft by remember { mutableIntStateOf(20) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }

    val current = questions.getOrNull(index)

    fun startRound() {
        questions = createPuzzleRound(difficulty)
        index = 0
        score = 0
        wrong = 0
        unattempted = 0
        selected = -1
        submitted = false
        finished = false
        paused = false
        secondsLeft = difficulty.time
        elapsedSeconds = 0
    }

    fun nextPuzzle() {
        if (index >= questions.lastIndex) {
            finished = true
        } else {
            index++
            selected = -1
            submitted = false
            secondsLeft = difficulty.time
        }
    }

    LaunchedEffect(questions.isNotEmpty(), paused, finished) {
        while (questions.isNotEmpty() && !paused && !finished) {
            delay(1000)
            elapsedSeconds++
        }
    }

    LaunchedEffect(index, submitted, paused, finished, questions.size) {
        if (questions.isEmpty() || submitted || paused || finished) {
            return@LaunchedEffect
        }

        while (secondsLeft > 0 && !submitted && !paused && !finished) {
            delay(1000)
            secondsLeft--
        }

        if (secondsLeft == 0 && !submitted && !paused && !finished) {
            unattempted++
            submitted = true
        }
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
                        TextButton(onClick = { paused = !paused }) {
                            Text(if (paused) "Resume" else "Pause")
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

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(Modifier.padding(18.dp)) {
                            Text("PUZZLE CHALLENGE", fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text("${difficulty.count} puzzles per round")
                            Text("${difficulty.time} seconds per puzzle")
                            Text("Track correct, wrong and skipped answers")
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
                            Text("PUZZLE COMPLETED 🎉", fontWeight = FontWeight.Bold)

                            Spacer(Modifier.height(12.dp))

                            Text(
                                "$score / ${questions.size}",
                                style = MaterialTheme.typography.displayMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Text("Correct answers: $score")
                            Text("Wrong answers: $wrong")
                            Text("Unattempted: $unattempted")
                            Text("Time taken: ${elapsedSeconds}s")
                            Text(
                                "Accuracy: ${
                                    if (questions.isEmpty()) 0
                                    else score * 100 / questions.size
                                }%",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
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
                            questions = emptyList()
                            finished = false
                            paused = false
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
                            Button(onClick = { paused = false }) {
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
                    Text("Score: $score")
                    Text("Time taken: ${elapsedSeconds}s")
                }

                item {
                    LinearProgressIndicator(
                        progress = {
                            secondsLeft / difficulty.time.toFloat()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                    )
                    Text(
                        "Time left: ${secondsLeft}s",
                        color = if (secondsLeft <= 5)
                            MaterialTheme.colorScheme.error
                        else MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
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
                                    if (selected == current.answer) score++
                                    else wrong++
                                    submitted = true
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
                                selected == -1 -> "Time up! No answer submitted."
                                selected == current.answer -> "Correct answer! ✅"
                                else -> "Correct answer: ${current.answer}"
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
