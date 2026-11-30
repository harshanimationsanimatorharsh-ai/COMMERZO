
package com.commerzo.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextAlign
import com.commerzo.app.data.model.Question
import com.commerzo.app.data.model.QuestionDifficulty
import com.commerzo.app.data.repository.QuestionRepository
import kotlinx.coroutines.delay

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

    var difficulty by remember { mutableStateOf(QuizDifficulty.ALL) }
    var questions by remember { mutableStateOf<List<Question>>(emptyList()) }
    var options by remember { mutableStateOf<List<QuizOption>>(emptyList()) }

    var questionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var wrong by remember { mutableIntStateOf(0) }
    var unattempted by remember { mutableIntStateOf(0) }

    var selectedOption by remember { mutableIntStateOf(-1) }
    var submitted by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var paused by remember { mutableStateOf(false) }

    var secondsLeft by remember { mutableIntStateOf(QUIZ_QUESTION_TIME) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }

    val current = questions.getOrNull(questionIndex)

    fun startRound() {
        val pool = when (difficulty) {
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
        }

        questions = pool.distinctBy { it.id }.shuffled().take(10)
        questionIndex = 0
        score = 0
        wrong = 0
        unattempted = 0
        selectedOption = -1
        submitted = false
        finished = false
        paused = false
        secondsLeft = QUIZ_QUESTION_TIME
        elapsedSeconds = 0

        options = questions.firstOrNull()?.let { prepareQuizOptions(it) }
            ?: emptyList()
    }

    fun nextQuestion() {
        if (questionIndex >= questions.lastIndex) {
            finished = true
        } else {
            questionIndex++
            selectedOption = -1
            submitted = false
            secondsLeft = QUIZ_QUESTION_TIME
            options = prepareQuizOptions(questions[questionIndex])
        }
    }

    LaunchedEffect(questions.isNotEmpty(), paused, finished) {
        while (questions.isNotEmpty() && !paused && !finished) {
            delay(1000)
            elapsedSeconds++
        }
    }

    LaunchedEffect(questionIndex, submitted, paused, finished, questions.size) {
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
                    Text("Quiz Arena 🧠", fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                },
                actions = {
                    if (questions.isNotEmpty() && !finished) {
                        TextButton(
                            onClick = { paused = !paused }
                        ) {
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
                            Text("• Final accuracy and performance report")
                        }
                    }
                }

                item {
                    Button(
                        onClick = { startRound() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Start Quiz")
                    }
                }

                if (allQuestions.isEmpty()) {
                    item {
                        Text(
                            "Question bank is currently unavailable.",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            } else if (finished) {
                item {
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
                                "QUIZ COMPLETED 🎉",
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(Modifier.height(14.dp))

                            Text(
                                "$score / ${questions.size}",
                                style = MaterialTheme.typography.displayMedium,
                                fontWeight = FontWeight.ExtraBold
                            )

                            Text("Correct answers")

                            Spacer(Modifier.height(12.dp))

                            Text("Wrong: $wrong")
                            Text("Unattempted: $unattempted")
                            Text("Time taken: ${elapsedSeconds}s")

                            val accuracy = if (questions.isEmpty()) 0
                            else score * 100 / questions.size

                            Text(
                                "Accuracy: $accuracy%",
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
                                "GAME PAUSED ⏸",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(12.dp))
                            Text("Your progress is saved for this round.")
                            Spacer(Modifier.height(18.dp))
                            Button(onClick = { paused = false }) {
                                Text("Resume Quiz")
                            }
                        }
                    }
                }
            } else if (current != null) {
                item {
                    Text(
                        "Question ${questionIndex + 1} of ${questions.size}",
                        fontWeight = FontWeight.Bold
                    )
                    Text("Score: $score")
                    Text("Time taken: ${elapsedSeconds}s")
                }

                item {
                    LinearProgressIndicator(
                        progress = { secondsLeft / QUIZ_QUESTION_TIME.toFloat() },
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
                            if (!submitted) selectedOption = index
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !submitted,
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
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

                if (!submitted) {
                    item {
                        Button(
                            onClick = {
                                if (selectedOption >= 0) {
                                    if (options[selectedOption].isCorrect) {
                                        score++
                                    } else {
                                        wrong++
                                    }
                                    submitted = true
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
                                selectedOption == -1 ->
                                    "Time up! No answer submitted."
                                correctIndex == selectedOption ->
                                    "Correct answer! ✅"
                                else ->
                                    "Correct answer: ${options[correctIndex].text}"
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
                                if (questionIndex == questions.lastIndex)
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
