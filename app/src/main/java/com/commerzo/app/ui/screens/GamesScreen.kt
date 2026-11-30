
package com.commerzo.app.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.random.Random

private enum class MathOperation(
    val title: String,
    val symbol: String
) {
    ADDITION("Addition", "+"),
    SUBTRACTION("Subtraction", "−"),
    MULTIPLICATION("Multiplication", "×"),
    DIVISION("Division", "÷")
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
    OX_BATTLE,
    HEX_DUEL,
    ONE_LINE,
    SUDOKU,
    NUMBER_MERGE,
    MEMORY_MATCH,
    MAZE,
    CHESS,
    LUDO,
    QUIZ,
    PUZZLE,
    BRAIN
}

private const val ROUND_SIZE = 10

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamesScreen() {
    var activeGame by remember {
        mutableStateOf<GameDestination?>(null)
    }

    var selectedOperation by remember {
        mutableStateOf<MathOperation?>(null)
    }

    fun goHome() {
        activeGame = null
        selectedOperation = null
    }

    when (activeGame) {
        GameDestination.OX_BATTLE ->
            OXBattleScreen(onBack = { goHome() })

        GameDestination.HEX_DUEL ->
            HexDuelScreen(onBack = { goHome() })

        GameDestination.ONE_LINE ->
            OneLineConnectScreen(onBack = { goHome() })

        GameDestination.SUDOKU ->
            SudokuMasterScreen(onBack = { goHome() })

        GameDestination.NUMBER_MERGE ->
            NumberMergeScreen(onBack = { goHome() })

        GameDestination.MEMORY_MATCH ->
            MemoryMatchScreen(onBack = { goHome() })

        GameDestination.MAZE ->
            MazeMasterScreen(onBack = { goHome() })

        GameDestination.CHESS ->
            ChessMindScreen(onBack = { goHome() })

        GameDestination.LUDO ->
            LudoStrategyScreen(onBack = { goHome() })

        GameDestination.QUIZ ->
            QuizArenaScreen(onBack = { goHome() })

        GameDestination.PUZZLE ->
            PuzzleZoneScreen(onBack = { goHome() })

        GameDestination.BRAIN ->
            BrainGamesScreen(onBack = { goHome() })

        null -> {
            if (selectedOperation != null) {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(
                                    "Quick Math",
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            navigationIcon = {
                                TextButton(
                                    onClick = {
                                        selectedOperation = null
                                    }
                                ) {
                                    Text("Back")
                                }
                            }
                        )
                    }
                ) { padding ->
                    QuickMathGame(
                        operation = selectedOperation!!,
                        modifier = Modifier.padding(padding),
                        onExit = {
                            selectedOperation = null
                        }
                    )
                }
            } else {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(
                                    "COMMERZO Games 🎮",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        )
                    }
                ) { padding ->
                    GamesHome(
                        modifier = Modifier.padding(padding),
                        onMathClick = {
                            selectedOperation = MathOperation.ADDITION
                        },
                        onGameClick = {
                            activeGame = it
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun GamesHome(
    modifier: Modifier = Modifier,
    onMathClick: () -> Unit,
    onGameClick: (GameDestination) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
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
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    Text(
                        "COMMERZO GAME ZONE",
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.labelMedium
                    )

                    Text(
                        "Play. Learn. Improve. 🚀",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Text(
                        "Challenge your memory, logic, maths and strategy.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        item { GameSectionTitle("QUICK MATH") }

        item {
            GameMenuCard(
                title = "Quick Math Challenge",
                subtitle = "Addition, subtraction, multiplication and division",
                symbol = "∑",
                onClick = onMathClick
            )
        }

        item { GameSectionTitle("STRATEGY GAMES") }

        item {
            GameMenuCard(
                "O-X Battle",
                "Play against computer or another player",
                "⭕",
                onClick = { onGameClick(GameDestination.OX_BATTLE) }
            )
        }

        item {
            GameMenuCard(
                "Hex Duel",
                "Connect your sides with strategic moves",
                "⬡",
                onClick = { onGameClick(GameDestination.HEX_DUEL) }
            )
        }

        item {
            GameMenuCard(
                "Chess Mind",
                "Solve tactical chess puzzles",
                "♟",
                onClick = { onGameClick(GameDestination.CHESS) }
            )
        }

        item {
            GameMenuCard(
                "Ludo Strategy",
                "Race against computer or another player",
                "🎲",
                onClick = { onGameClick(GameDestination.LUDO) }
            )
        }

        item { GameSectionTitle("BRAIN & LOGIC GAMES") }

        item {
            GameMenuCard(
                "One Line Connect",
                "Connect every dot in one continuous path",
                "〰",
                onClick = { onGameClick(GameDestination.ONE_LINE) }
            )
        }

        item {
            GameMenuCard(
                "Sudoku Master",
                "Train your logic with number puzzles",
                "🔢",
                onClick = { onGameClick(GameDestination.SUDOKU) }
            )
        }

        item {
            GameMenuCard(
                "Number Merge 2048",
                "Merge matching tiles and reach 2048",
                "🔷",
                onClick = { onGameClick(GameDestination.NUMBER_MERGE) }
            )
        }

        item {
            GameMenuCard(
                "Memory Match",
                "Find matching pairs and train your memory",
                "🧠",
                onClick = { onGameClick(GameDestination.MEMORY_MATCH) }
            )
        }

        item {
            GameMenuCard(
                "Maze Master",
                "Find your way through the maze",
                "🌀",
                onClick = { onGameClick(GameDestination.MAZE) }
            )
        }

        item { GameSectionTitle("EXISTING GAME ZONE") }

        item {
            GameMenuCard(
                "Quiz Arena",
                "Educational quizzes and knowledge challenges",
                "❓",
                onClick = { onGameClick(GameDestination.QUIZ) }
            )
        }

        item {
            GameMenuCard(
                "Puzzle Zone",
                "Number patterns and logic challenges",
                "🧩",
                onClick = { onGameClick(GameDestination.PUZZLE) }
            )
        }

        item {
            GameMenuCard(
                "Brain Games",
                "Memory and concentration challenges",
                "🧠",
                onClick = { onGameClick(GameDestination.BRAIN) }
            )
        }

        item {
            Spacer(Modifier.height(12.dp))
            Text(
                "COMMERZO • Learn. Practice. Score.",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 14.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.labelSmall
            )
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
            .graphicsLayer {
                rotationX = 0.7f
            },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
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
                androidx.compose.foundation.layout.Box(
                    contentAlignment = Alignment.Center
                ) {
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
                Text(
                    title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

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

@Composable
private fun QuickMathGame(
    operation: MathOperation,
    modifier: Modifier = Modifier,
    onExit: () -> Unit
) {
    var currentOperation by remember(operation) {
        mutableStateOf(operation)
    }

    val seenQuestions = remember(operation) {
        mutableSetOf<String>()
    }

    var question by remember(operation) {
        mutableStateOf(generateQuestion(operation, seenQuestions))
    }

    var questionNumber by remember(operation) { mutableStateOf(1) }
    var score by remember(operation) { mutableStateOf(0) }
    var selectedAnswer by remember(operation) { mutableStateOf<Int?>(null) }
    var finished by remember(operation) { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "Choose operation",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MathOperation.entries.take(2).forEach {
                        OperationButton(
                            operation = it,
                            selected = currentOperation == it,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                currentOperation = it
                                seenQuestions.clear()
                                question = generateQuestion(it, seenQuestions)
                                questionNumber = 1
                                score = 0
                                selectedAnswer = null
                                finished = false
                            }
                        )
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MathOperation.entries.drop(2).forEach {
                        OperationButton(
                            operation = it,
                            selected = currentOperation == it,
                            modifier = Modifier.weight(1f),
                            onClick = {
                                currentOperation = it
                                seenQuestions.clear()
                                question = generateQuestion(it, seenQuestions)
                                questionNumber = 1
                                score = 0
                                selectedAnswer = null
                                finished = false
                            }
                        )
                    }
                }
            }
        }

        if (finished) {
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
                        Text("ROUND COMPLETED 🎉")

                        Spacer(Modifier.height(12.dp))

                        Text(
                            "$score / $ROUND_SIZE",
                            style = MaterialTheme.typography.displayMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Text("Your final score")

                        Spacer(Modifier.height(18.dp))

                        Button(
                            onClick = {
                                seenQuestions.clear()
                                question = generateQuestion(
                                    currentOperation,
                                    seenQuestions
                                )
                                questionNumber = 1
                                score = 0
                                selectedAnswer = null
                                finished = false
                            }
                        ) {
                            Text("Play Again")
                        }
                    }
                }
            }
        } else {
            item {
                Text(
                    "Question $questionNumber of $ROUND_SIZE",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Score: $score",
                    color = MaterialTheme.colorScheme.primary,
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
                        Text(
                            currentOperation.title.uppercase(),
                            style = MaterialTheme.typography.labelMedium
                        )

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

            item {
                Text(
                    "Select your answer",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    question.options.chunked(2).forEach { pair ->
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            pair.forEach { option ->
                                val isCorrect = option == question.answer

                                val containerColor = when {
                                    selectedAnswer == null ->
                                        MaterialTheme.colorScheme.surfaceVariant
                                    selectedAnswer == option && isCorrect ->
                                        MaterialTheme.colorScheme.primaryContainer
                                    selectedAnswer == option ->
                                        MaterialTheme.colorScheme.errorContainer
                                    else ->
                                        MaterialTheme.colorScheme.surfaceVariant
                                }

                                Button(
                                    onClick = {
                                        if (selectedAnswer == null) {
                                            selectedAnswer = option
                                            if (isCorrect) score++
                                        }
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(58.dp),
                                    enabled = selectedAnswer == null,
                                    shape = RoundedCornerShape(14.dp),
                                    colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                                        containerColor = containerColor,
                                        contentColor = MaterialTheme.colorScheme.onSurface
                                    )
                                ) {
                                    Text(
                                        option.toString(),
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold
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

            if (selectedAnswer != null) {
                item {
                    Text(
                        if (selectedAnswer == question.answer) {
                            "Correct answer! ✅"
                        } else {
                            "Correct answer: ${question.answer}"
                        },
                        fontWeight = FontWeight.Bold,
                        color = if (selectedAnswer == question.answer) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.error
                        }
                    )
                }

                item {
                    Button(
                        onClick = {
                            if (questionNumber == ROUND_SIZE) {
                                finished = true
                            } else {
                                questionNumber++
                                question = generateQuestion(
                                    currentOperation,
                                    seenQuestions
                                )
                                selectedAnswer = null
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (questionNumber == ROUND_SIZE) {
                                "See Result"
                            } else {
                                "Next Question"
                            }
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
                Text("Exit Game")
            }
        }
    }
}

@Composable
private fun OperationButton(
    operation: MathOperation,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    if (selected) {
        Button(
            onClick = onClick,
            modifier = modifier.height(52.dp)
        ) {
            Text("${operation.symbol} ${operation.title}")
        }
    } else {
        OutlinedButton(
            onClick = onClick,
            modifier = modifier.height(52.dp)
        ) {
            Text("${operation.symbol} ${operation.title}")
        }
    }
}

private fun generateQuestion(
    operation: MathOperation,
    seen: MutableSet<String>
): MathQuestion {
    repeat(1000) {
        val first: Int
        val second: Int
        val answer: Int

        when (operation) {
            MathOperation.ADDITION -> {
                first = Random.nextInt(1, 501)
                second = Random.nextInt(1, 501)
                answer = first + second
            }

            MathOperation.SUBTRACTION -> {
                first = Random.nextInt(10, 501)
                second = Random.nextInt(1, first + 1)
                answer = first - second
            }

            MathOperation.MULTIPLICATION -> {
                first = Random.nextInt(2, 21)
                second = Random.nextInt(2, 21)
                answer = first * second
            }

            MathOperation.DIVISION -> {
                second = Random.nextInt(2, 13)
                answer = Random.nextInt(2, 21)
                first = second * answer
            }
        }

        val key = "$first:${operation.name}:$second"
        if (!seen.add(key)) return@repeat

        val options = mutableSetOf(answer)

        while (options.size < 4) {
            val candidate = answer + Random.nextInt(-15, 16)
            if (candidate >= 0 && candidate != answer) {
                options.add(candidate)
            }
        }

        return MathQuestion(
            first,
            second,
            operation,
            answer,
            options.shuffled()
        )
    }

    val first = Random.nextInt(1, 501)
    val second = Random.nextInt(1, 501)
    val answer = first + second

    return MathQuestion(
        first,
        second,
        MathOperation.ADDITION,
        answer,
        listOf(answer, answer + 1, answer + 2, answer + 3).shuffled()
    )
}
