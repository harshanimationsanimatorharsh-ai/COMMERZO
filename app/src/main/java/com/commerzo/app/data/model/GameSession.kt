package com.commerzo.app.data.model

enum class GameSessionMode {
    PLAYER_VS_COMPUTER,
    LOCAL_TWO_PLAYER
}

enum class GameDifficulty {
    EASY,
    MEDIUM,
    HARD
}

data class GameSessionOptions(
    val stopwatchEnabled: Boolean = true,
    val countdownSeconds: Int? = null,
    val autoNextDelayMillis: Long = 0L
)

data class GameSessionSummary(
    val gameId: String,
    val score: Int,
    val maxScore: Int,
    val correct: Int = 0,
    val incorrect: Int = 0,
    val unattempted: Int = 0,
    val elapsedMillis: Long = 0L
) {
    val accuracyPercent: Int
        get() = if (maxScore <= 0) {
            0
        } else {
            (correct * 100) / maxScore
        }
}
