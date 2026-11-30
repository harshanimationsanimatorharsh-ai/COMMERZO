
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

private enum class GameDestination {
    OX_BATTLE, HEX_DUEL, ONE_LINE, SUDOKU,
    NUMBER_MERGE, MEMORY_MATCH, MAZE, CHESS,
    LUDO, QUIZ, PUZZLE, BRAIN
}

@Composable
fun GamesScreen() {
    var activeGame by remember { mutableStateOf<GameDestination?>(null) }
    var quickMathOpen by remember { mutableStateOf(false) }

    when {
        quickMathOpen -> {
            QuickMathScreen(onExit = { quickMathOpen = false })
        }

        else -> when (activeGame) {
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

            null -> GamesHome(
                onMathClick = { quickMathOpen = true },
                onGameClick = { activeGame = it }
            )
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
