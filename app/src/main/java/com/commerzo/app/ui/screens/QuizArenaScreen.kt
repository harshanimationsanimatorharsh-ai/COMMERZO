
package com.commerzo.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.commerzo.app.core.game.GamePhase
import com.commerzo.app.core.game.GameSessionEngine
import com.commerzo.app.core.game.GameSessionResultCard
import com.commerzo.app.core.game.GameSessionTicker
import com.commerzo.app.core.game.GameSessionTimer
import com.commerzo.app.data.model.GameSessionOptions
import com.commerzo.app.data.model.Question
import com.commerzo.app.data.model.QuestionDifficulty
import com.commerzo.app.data.repository.QuestionRepository

private enum class QuizDifficulty(val label: String) {
    ALL("All"),
    EASY("Easy"),
    MEDIUM("Medium"),
    HARD("Hard")
}

private data class QuizOption(
    val text: String,
    val isCorrect: Boolean
)

private const val QUIZ_QUESTION_TIME = 20

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizArenaScreen(onBack: () -> Unit) {
    val repository = remember { QuestionRepository() }
    val allQuestions = remember { repository.getAllQuestions() }
    val engine = remember { GameSessionEngine() }

    GameSessionTicker(engine)

    var difficulty by remember { mutableStateOf(QuizDifficulty.ALL) }
    var questions by remember { mutableStateOf<List<Question>>(emptyList()) }
    var options by remember { mutableStateOf<List<QuizOption>>(emptyList()) }
    var selectedOption by remember { mutableIntStateOf(-1) }

    val current = questions.getOrNull(engine.questionIndex)
    val answered = engine.phase == GamePhase.ANSWERED
    val finished = engine.isFinished
    val paused = engine.isPaused

    val selectedPool = when (difficulty) {
        QuizDifficulty.ALL -> allQuestions
        QuizDifficulty.EASY -> allQuestions.filter {
            it.difficulty == QuestionDifficulty.EASY
        }
        QuizDifficulty.MEDIUM -> allQuestions.filter {
            it.difficulty == QuestionDifficulty.MEDIUM
        }
        QuizDifficulty.HARD -> allQuestions.filter {
            it.difficulty == QuestionDifficulty.HARD
        }
    }.distinctBy { it.id }

    fun startRound() {
        val selectedQuestions = selectedPool.shuffled().take(10)
        if (selectedQuestions.isEmpty()) return

        questions = selectedQuestions
        options = prepareQuizOptions(selectedQuestions.first())
        selectedOption = -1

        engine.start(
            questionCount = selectedQuestions.size,
            sessionOptions = GameSessionOptions(
                stopwatchEnabled = true,
                countdownSeconds = QUIZ_QUESTION_TIME
            )
        )
    }

    fun nextQuestion() {
        selectedOption = -1

        val hasNext = engine.nextQuestion()

        if (hasNext) {
            options = prepareQuizOptions(
                questions[engine.questionIndex]
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Quiz Arena 🧠", fontWeight = FontWeight.Bold)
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
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        QuizDifficulty.entries.forEach { item ->
                            FilterChip(
                                selected = difficulty == item,
                                onClick = { difficulty = item },
                                label = { Text(item.label) }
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
                            Text("QUIZ RULES", fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(8.dp))
                            Text("• Up to 10 questions per round")
                            Text("• 20 seconds per question")
                            Text("• Pause and resume anytime")
                            Text("• Final performance report")
                        }
                    }
                }

                item {
                    if (selectedPool.isEmpty()) {
                        Text(
                            if (allQuestions.isEmpty()) {
                                "Question bank is currently unavailable."
                            } else {
                                "No questions available for this difficulty."
                            },
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    Button(
                        onClick = { startRound() },
                        enabled = selectedPool.isNotEmpty(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Start Quiz")
                    }
                }
            } else if (finished) {
                item {
                    GameSessionResultCard(
                        summary = engine.summary("quiz_arena")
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
                            options = emptyList()
                            selectedOption = -1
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
                                "GAME PAUSED ⏸",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(12.dp))
                            Text("Your progress is saved for this round.")
                            Spacer(Modifier.height(18.dp))
                            Button(onClick = { engine.resume() }) {
                                Text("Resume Quiz")
                            }
                        }
                    }
                }
            } else if (current != null) {
                item {
                    Text(
                        "Question ${engine.questionIndex + 1} of ${questions.size}",
                        fontWeight = FontWeight.Bold
                    )
                    Text("Score: ${engine.score}")
                    Text("Time taken: ${engine.elapsedMillis / 1000L}s")
                }

                item {
                    val remaining = engine.remainingMillis ?: 0L

                    LinearProgressIndicator(
                        progress = {
                            remaining / (QUIZ_QUESTION_TIME * 1000f)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Time left",
                            fontWeight = FontWeight.Bold
                        )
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
                        Column(Modifier.padding(22.dp)) {
                            Text(
                                current.subjectId.replaceFirstChar {
                                    it.uppercase()
                                },
                                color = MaterialTheme.colorScheme.primary,
                                style = MaterialTheme.typography.labelMedium
                            )

                            Spacer(Modifier.height(12.dp))

                            Text(
                                current.question,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                items(options.size) { index ->
                    val option = options[index]
                    val isSelected = selectedOption == index

                    OutlinedButton(
                        onClick = {
                            if (!answered) selectedOption = index
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !answered,
                        shape = RoundedCornerShape(14.dp),
                        colors = androidx.compose.material3.ButtonDefaults
                            .outlinedButtonColors(
                                containerColor = if (isSelected)
                                    MaterialTheme.colorScheme.secondaryContainer
                                else MaterialTheme.colorScheme.surface
                            )
                    ) {
                        Text(
                            "${'A' + index}. ${option.text}",
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp),
                            textAlign = TextAlign.Start
                        )
                    }
                }

                if (!answered) {
                    item {
                        Button(
                            onClick = {
                                if (selectedOption >= 0 &&
                                    selectedOption < options.size
                                ) {
                                    engine.submitAnswer(
                                        options[selectedOption].isCorrect
                                    )
                                }
                            },
                            enabled = selectedOption >= 0,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Submit Answer")
                        }
                    }
                } else {
                    item {
                        val correctIndex = options.indexOfFirst {
                            it.isCorrect
                        }

                        Text(
                            when {
                                engine.unattempted > 0 &&
                                    selectedOption == -1 ->
                                    "Time up! No answer submitted."

                                correctIndex == selectedOption ->
                                    "Correct answer! ✅"

                                else ->
                                    "Correct answer: ${options.getOrNull(correctIndex)?.text.orEmpty()}"
                            },
                            fontWeight = FontWeight.Bold,
                            color = if (
                                selectedOption >= 0 &&
                                correctIndex == selectedOption
                            ) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.error
                        )

                        Spacer(Modifier.height(8.dp))
                        Text(current.explanation)
                    }

                    item {
                        Button(
                            onClick = { nextQuestion() },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                if (engine.questionIndex == questions.lastIndex)
                                    "Finish Quiz"
                                else "Next Question"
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
                    Text("Exit Quiz")
                }
            }
        }
    }
}

private fun prepareQuizOptions(
    question: Question
): List<QuizOption> {
    return question.options.mapIndexed { index, text ->
        QuizOption(
            text = text,
            isCorrect = index == question.correctAnswer
        )
    }.shuffled()
}
