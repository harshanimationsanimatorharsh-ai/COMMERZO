
package com.commerzo.app.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private data class ChessPiece(
    val symbol: String,
    val white: Boolean
)

private data class ChessPuzzle(
    val title: String,
    val description: String,
    val pieces: Map<Int, ChessPiece>,
    val from: Int,
    val to: Int,
    val hint: String,
    val explanation: String
)

private val chessPuzzles = listOf(
    ChessPuzzle(
        title = "The Hanging Queen",
        description = "White to move. Find the winning capture.",
        pieces = mapOf(
            56 to ChessPiece("♖", true),
            7 to ChessPiece("♚", false),
            0 to ChessPiece("♛", false),
            63 to ChessPiece("♔", true)
        ),
        from = 56,
        to = 0,
        hint = "Look at the open first file. Your rook has a clear path.",
        explanation = "The rook travels up the a-file and captures the queen."
    ),
    ChessPuzzle(
        title = "Knight Capture",
        description = "Find the knight move that captures the queen.",
        pieces = mapOf(
            42 to ChessPiece("♘", true),
            27 to ChessPiece("♛", false),
            7 to ChessPiece("♚", false),
            63 to ChessPiece("♔", true)
        ),
        from = 42,
        to = 27,
        hint = "A knight moves in an L-shape. Check the square near the centre.",
        explanation = "The knight jumps to d5 and captures the queen."
    ),
    ChessPuzzle(
        title = "Bishop's Diagonal",
        description = "White to move. Find the diagonal capture.",
        pieces = mapOf(
            58 to ChessPiece("♗", true),
            23 to ChessPiece("♜", false),
            7 to ChessPiece("♚", false),
            63 to ChessPiece("♔", true)
        ),
        from = 58,
        to = 23,
        hint = "The bishop moves diagonally. Follow the clear diagonal.",
        explanation = "The bishop moves along the diagonal and captures the rook."
    )
)

@Composable
fun ChessMindScreen(
    onBack: () -> Unit
) {
    var puzzleIndex by remember { mutableIntStateOf(0) }
    var selectedSquare by remember { mutableIntStateOf(-1) }
    var solved by remember { mutableStateOf(false) }
    var hintVisible by remember { mutableStateOf(false) }
    var wrongMoves by remember { mutableIntStateOf(0) }
    var seconds by remember { mutableIntStateOf(0) }
    var paused by remember { mutableStateOf(false) }
    var feedback by remember { mutableStateOf("Select a white piece.") }

    val puzzle = chessPuzzles[puzzleIndex]

    LaunchedEffect(paused, solved, puzzleIndex) {
        while (!paused && !solved) {
            delay(1000)
            seconds++
        }
    }

    fun resetPuzzle() {
        selectedSquare = -1
        solved = false
        hintVisible = false
        wrongMoves = 0
        seconds = 0
        paused = false
        feedback = "Select a white piece."
    }

    fun selectSquare(index: Int) {
        if (paused || solved) return

        val piece = puzzle.pieces[index]

        if (selectedSquare == -1) {
            if (piece?.white == true) {
                selectedSquare = index
                feedback = "Now select the destination square."
            } else {
                feedback = "Select one of the white pieces."
            }
            return
        }

        if (index == selectedSquare) {
            selectedSquare = -1
            feedback = "Selection cleared."
            return
        }

        if (piece?.white == true) {
            selectedSquare = index
            feedback = "Piece changed. Select its destination."
            return
        }

        if (
            selectedSquare == puzzle.from &&
            index == puzzle.to
        ) {
            solved = true
            selectedSquare = -1
            feedback = "Excellent! Puzzle solved."
        } else {
            wrongMoves++
            selectedSquare = -1
            feedback = "Not the winning move. Try again!"
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Chess Mind", fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                },
                actions = {
                    TextButton(
                        onClick = { paused = !paused },
                        enabled = !solved
                    ) {
                        Text(if (paused) "Resume" else "Pause")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        "TACTICAL CHALLENGE",
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Puzzle ${puzzleIndex + 1} of ${chessPuzzles.size}",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text(
                        puzzle.title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(puzzle.description)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ChessStat("TIME", formatChessTime(seconds), Modifier.weight(1f))
                ChessStat("WRONG", wrongMoves.toString(), Modifier.weight(1f))
                ChessStat(
                    "STATUS",
                    if (solved) "Solved" else "Playing",
                    Modifier.weight(1f)
                )
            }

            if (paused) {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "GAME PAUSED",
                            style = MaterialTheme.typography.headlineSmall
                        )
                        Button(onClick = { paused = false }) {
                            Text("Resume")
                        }
                    }
                }
            } else {
                ChessBoard(
                    pieces = puzzle.pieces,
                    selectedSquare = selectedSquare,
                    solved = solved,
                    onSquareClick = ::selectSquare
                )
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (solved) {
                        MaterialTheme.colorScheme.primaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant
                    }
                )
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        feedback,
                        fontWeight = FontWeight.SemiBold
                    )

                    if (hintVisible) {
                        Text(
                            "Hint: ${puzzle.hint}",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    if (solved) {
                        Text(
                            puzzle.explanation,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            if (!solved) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { hintVisible = true },
                        modifier = Modifier.weight(1f),
                        enabled = !paused
                    ) {
                        Text("Hint")
                    }

                    OutlinedButton(
                        onClick = { resetPuzzle() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Retry")
                    }
                }
            } else {
                Button(
                    onClick = {
                        if (puzzleIndex < chessPuzzles.lastIndex) {
                            puzzleIndex++
                            resetPuzzle()
                        } else {
                            puzzleIndex = 0
                            resetPuzzle()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        if (puzzleIndex == chessPuzzles.lastIndex) {
                            "Play Again"
                        } else {
                            "Next Puzzle"
                        }
                    )
                }
            }

            Text(
                "White pieces move. Select a piece, then its destination.",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun ChessBoard(
    pieces: Map<Int, ChessPiece>,
    selectedSquare: Int,
    solved: Boolean,
    onSquareClick: (Int) -> Unit
) {
    val lightSquare = Color(0xFFE8DCC5)
    val darkSquare = Color(0xFF77966D)
    val selectedColor = Color(0xFFF4D35E)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .padding(2.dp)
    ) {
        for (row in 0 until 8) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                for (col in 0 until 8) {
                    val index = row * 8 + col
                    val piece = pieces[index]
                    val isSelected = index == selectedSquare

                    val baseColor = if ((row + col) % 2 == 0) {
                        lightSquare
                    } else {
                        darkSquare
                    }

                    val animatedColor by animateColorAsState(
                        targetValue = if (isSelected) selectedColor else baseColor,
                        animationSpec = tween(180),
                        label = "chessSquare"
                    )

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxSize()
                            .background(animatedColor)
                            .clickable(
                                enabled = !solved,
                                onClick = { onSquareClick(index) }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (piece != null) {
                            Text(
                                text = piece.symbol,
                                fontSize = 30.sp,
                                color = if (piece.white) {
                                    Color(0xFFFAFAFA)
                                } else {
                                    Color(0xFF202020)
                                },
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ChessStat(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(9.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, style = MaterialTheme.typography.labelSmall)
            Text(
                value,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleSmall
            )
        }
    }
}

private fun formatChessTime(seconds: Int): String {
    return "%02d:%02d".format(seconds / 60, seconds % 60)
}
