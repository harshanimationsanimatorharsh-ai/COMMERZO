
package com.commerzo.app.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.random.Random

private enum class MathOperation(val title: String, val symbol: String) {
    ADDITION("Addition", "+"),
    SUBTRACTION("Subtraction", "−"),
    MULTIPLICATION("Multiplication", "×"),
    DIVISION("Division", "÷")
}

private enum class MathDifficulty(
    val label: String,
    val time: Int,
    val range: Int
) {
    EASY("Easy", 30, 20),
    MEDIUM("Medium", 20, 100),
    HARD("Hard", 12, 500)
}

private data class MathQuestion(
    val first: Int,
    val second: Int,
    val operation: MathOperation,
    val answer: Int,
    val options: List<Int>
) {
    val expression: String
        get() = "$first ${operation.symbol} $second"
}

private enum class GameDestination {
    OX_BATTLE, HEX_DUEL, ONE_LINE, SUDOKU,
    NUMBER_MERGE, MEMORY_MATCH, MAZE, CHESS,
    LUDO, QUIZ, PUZZLE, BRAIN
}

private const val MATH_ROUND_SIZE = 10

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamesScreen() {
    var activeGame by remember { mutableStateOf<GameDestination?>(null) }
    var selectedOperation by remember { mutableStateOf<MathOperation?>(null) }

    when (activeGame) {
        GameDestination.OX_BATTLE -> OXBattleScreen { activeGame = null }
        GameDestination.HEX_DUEL -> HexDuelScreen { activeGame = null }
        GameDestination.ONE_LINE -> OneLineConnectScreen { activeGame = null }
        GameDestination.SUDOKU -> SudokuMasterScreen { activeGame = null }
        GameDestination.NUMBER_MERGE -> NumberMergeScreen { activeGame = null }
        GameDestination.MEMORY_MATCH -> MemoryMatchScreen { activeGame = null }
        GameDestination.MAZE -> MazeMasterScreen { activeGame = null }
        GameDestination.CHESS -> ChessMindScreen { activeGame = null }
        GameDestination.LUDO -> LudoStrategyScreen { activeGame = null }
        GameDestination.QUIZ -> QuizArenaScreen { activeGame = null }
        GameDestination.PUZZLE -> PuzzleZoneScreen { activeGame = null }
        GameDestination.BRAIN -> BrainGamesScreen { activeGame = null }

        null -> {
            if (selectedOperation != null) {
                QuickMathGame(
                    initialOperation = selectedOperation!!,
                    onExit = { selectedOperation = null }
                )
            } else {
                GamesHome(
                    onMathClick = {
                        selectedOperation = MathOperation.ADDITION
                    },
                    onGameClick = { activeGame = it }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GamesHome(
    onMathClick: () -> Unit,
    onGameClick: (GameDestination) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("COMMERZO Games 🎮", fontWeight = FontWeight.Bold)
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    elevation = CardDefaults.cardElevation(7.dp)
                ) {
                    Column(
                        Modifier.padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Text(
                            "COMMERZO GAME ZONE",
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Play. Learn. Improve. 🚀",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text("Challenge your memory, logic, maths and strategy.")
                    }
                }
            }

            item { GameSectionTitle("QUICK MATH") }
            item {
                GameMenuCard(
                    "Quick Math Challenge",
                    "Addition, subtraction, multiplication and division",
                    "∑",
                    onMathClick
                )
            }

            item { GameSectionTitle("STRATEGY GAMES") }
            item {
                GameMenuCard("O-X Battle", "Computer or local player", "⭕") {
                    onGameClick(GameDestination.OX_BATTLE)
                }
            }
            item {
                GameMenuCard("Hex Duel", "Connect your sides strategically", "⬡") {
                    onGameClick(GameDestination.HEX_DUEL)
                }
            }
            item {
                GameMenuCard("Chess Mind", "Solve tactical chess puzzles", "♟") {
                    onGameClick(GameDestination.CHESS)
                }
            }
            item {
                GameMenuCard("Ludo Strategy", "Race against computer or player", "🎲") {
                    onGameClick(GameDestination.LUDO)
                }
            }

            item { GameSectionTitle("BRAIN & LOGIC GAMES") }
            item {
                GameMenuCard("One Line Connect", "Connect every dot in one path", "〰") {
                    onGameClick(GameDestination.ONE_LINE)
                }
            }
            item {
                GameMenuCard("Sudoku Master", "Train your number logic", "🔢") {
                    onGameClick(GameDestination.SUDOKU)
                }
            }
            item {
                GameMenuCard("Number Merge 2048", "Merge matching tiles", "🔷") {
                    onGameClick(GameDestination.NUMBER_MERGE)
                }
            }
            item {
                GameMenuCard("Memory Match", "Find matching pairs", "🧠") {
                    onGameClick(GameDestination.MEMORY_MATCH)
                }
            }
            item {
                GameMenuCard("Maze Master", "Find your way through the maze", "🌀") {
                    onGameClick(GameDestination.MAZE)
                }
            }

            item { GameSectionTitle("EXISTING GAME ZONE") }
            item {
                GameMenuCard("Quiz Arena", "Educational quizzes", "❓") {
                    onGameClick(GameDestination.QUIZ)
                }
            }
            item {
                GameMenuCard("Puzzle Zone", "Number patterns and logic", "🧩") {
                    onGameClick(GameDestination.PUZZLE)
                }
            }
            item {
                GameMenuCard("Brain Games", "Memory and concentration", "🧠") {
                    onGameClick(GameDestination.BRAIN)
                }
            }

            item {
                Text(
                    "COMMERZO • Learn. Practice. Score.",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp),
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun GameSectionTitle(title: String) {
    Text(
        title,
        modifier = Modifier.padding(top = 10.dp, bottom = 2.dp),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.ExtraBold,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
private fun GameMenuCard(
    title: String,
    subtitle: String,
    symbol: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .graphicsLayer { rotationX = 0.5f },
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp,
            pressedElevation = 2.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            Surface(
                modifier = Modifier.size(58.dp),
                shape = RoundedCornerShape(17.dp),
                color = MaterialTheme.colorScheme.secondaryContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        symbol,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                "›",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun QuickMathGame(
    initialOperation: MathOperation,
    onExit: () -> Unit
) {
    var operation by remember(initialOperation) {
        mutableStateOf(initialOperation)
    }
    var difficulty by remember { mutableStateOf(MathDifficulty.EASY) }

    var question by remember {
        mutableStateOf(generateMathQuestion(operation, difficulty))
    }

    var questionNumber by remember { mutableIntStateOf(1) }
    var score by remember { mutableIntStateOf(0) }
    var wrong by remember { mutableIntStateOf(0) }
    var skipped by remember { mutableIntStateOf(0) }

    var selected by remember { mutableIntStateOf(-1) }
    var submitted by remember { mutableStateOf(false) }
    var started by remember { mutableStateOf(false) }
    var paused by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }

    var secondsLeft by remember { mutableIntStateOf(20) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }

    fun startRound() {
        questionNumber = 1
        score = 0
        wrong = 0
        skipped = 0
        elapsedSeconds = 0
        selected = -1
        submitted = false
        paused = false
        finished = false
        started = true
        secondsLeft = difficulty.time
        question = generateMathQuestion(operation, difficulty)
    }

    fun nextQuestion() {
        if (questionNumber == MATH_ROUND_SIZE) {
            finished = true
        } else {
            questionNumber++
            selected = -1
            submitted = false
            secondsLeft = difficulty.time
            question = generateMathQuestion(operation, difficulty)
        }
    }

    LaunchedEffect(started, paused, finished) {
        while (started && !paused && !finished) {
            delay(1000)
            elapsedSeconds++
        }
    }

    LaunchedEffect(questionNumber, started, paused, submitted, finished) {
        if (!started || paused || submitted || finished) {
            return@LaunchedEffect
        }

        while (secondsLeft > 0 && !paused && !submitted && !finished) {
            delay(1000)
            secondsLeft--
        }

        if (secondsLeft == 0 && !submitted && !paused && !finished) {
            skipped++
            submitted = true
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
                    if (started && !finished) {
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
            if (!started) {
                item {
                    Text(
                        "Choose Operation",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        MathOperation.entries.chunked(2).forEach { group ->
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                group.forEach { item ->
                                    FilterChip(
                                        selected = operation == item,
                                        onClick = {
                                            operation = item
                                            question = generateMathQuestion(item, difficulty)
                                        },
                                        label = {
                                            Text("${item.symbol} ${item.title}")
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Text("Choose Difficulty", fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        MathDifficulty.entries.forEach { item ->
                            FilterChip(
                                selected = difficulty == item,
                                onClick = {
                                    difficulty = item
                                    question = generateMathQuestion(operation, item)
                                },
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
                            Text("10 QUESTIONS", fontWeight = FontWeight.Bold)
                            Text("${difficulty.time} seconds per question")
                            Text("Correct, wrong and skipped tracking")
                            Text("Stopwatch and final accuracy")
                        }
                    }
                }

                item {
                    Button(
                        onClick = { startRound() },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Start Quick Math")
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
                            Text("ROUND COMPLETED 🎉", fontWeight = FontWeight.Bold)
                            Text(
                                "$score / $MATH_ROUND_SIZE",
                                style = MaterialTheme.typography.displayMedium,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text("Correct: $score")
                            Text("Wrong: $wrong")
                            Text("Skipped: $skipped")
                            Text("Total time: ${elapsedSeconds}s")
                            Text(
                                "Average: ${elapsedSeconds / MATH_ROUND_SIZE}s per question"
                            )
                            Text(
                                "Accuracy: ${score * 100 / MATH_ROUND_SIZE}%",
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
                            started = false
                            finished = false
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Change Settings")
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
                                .padding(26.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "GAME PAUSED ⏸",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text("Your progress is saved.")
                            Button(onClick = { paused = false }) {
                                Text("Resume")
                            }
                        }
                    }
                }
            } else {
                item {
                    Text(
                        "Question $questionNumber / $MATH_ROUND_SIZE",
                        fontWeight = FontWeight.Bold
                    )
                    Text("Score: $score  •  Wrong: $wrong  •  Skipped: $skipped")
                    Text("Total time: ${elapsedSeconds}s")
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
                                question.expression,
                                style = MaterialTheme.typography.displaySmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text("= ?", style = MaterialTheme.typography.titleLarge)
                        }
                    }
                }

                if (!submitted) {
                    item {
                        Text("Select your answer", fontWeight = FontWeight.Bold)
                    }

                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            question.options.chunked(2).forEach { pair ->
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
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
                        }
                    }

                    item {
                        Button(
                            onClick = {
                                if (selected == question.answer) score++
                                else wrong++
                                submitted = true
                            },
                            enabled = selected != -1,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Submit Answer")
                        }
                    }
                } else {
                    item {
                        Text(
                            when {
                                selected == -1 -> "Time is up! ⏰"
                                selected == question.answer -> "Correct answer! ✅"
                                else -> "Correct answer: ${question.answer}"
                            },
                            fontWeight = FontWeight.Bold,
                            color = if (selected == question.answer)
                                MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.error
                        )
                    }

                    item {
                        Button(
                            onClick = { nextQuestion() },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                if (questionNumber == MATH_ROUND_SIZE)
                                    "See Result"
                                else "Next Question"
                            )
                        }
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = onExit,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Exit Quick Math")
                }
            }
        }
    }
}

private fun generateMathQuestion(
    operation: MathOperation,
    difficulty: MathDifficulty
): MathQuestion {
    val first: Int
    val second: Int
    val answer: Int

    when (operation) {
        MathOperation.ADDITION -> {
            first = Random.nextInt(1, difficulty.range + 1)
            second = Random.nextInt(1, difficulty.range + 1)
            answer = first + second
        }

        MathOperation.SUBTRACTION -> {
            first = Random.nextInt(2, difficulty.range + 1)
            second = Random.nextInt(1, first + 1)
            answer = first - second
        }

        MathOperation.MULTIPLICATION -> {
            val limit = when (difficulty) {
                MathDifficulty.EASY -> 10
                MathDifficulty.MEDIUM -> 20
                MathDifficulty.HARD -> 50
            }
            first = Random.nextInt(2, limit + 1)
            second = Random.nextInt(2, limit + 1)
            answer = first * second
        }

        MathOperation.DIVISION -> {
            val limit = when (difficulty) {
                MathDifficulty.EASY -> 10
                MathDifficulty.MEDIUM -> 20
                MathDifficulty.HARD -> 50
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
        if (candidate >= 0 && candidate != answer) {
            options.add(candidate)
        }
    }

    return MathQuestion(
        first = first,
        second = second,
        operation = operation,
        answer = answer,
        options = options.shuffled()
    )
}
