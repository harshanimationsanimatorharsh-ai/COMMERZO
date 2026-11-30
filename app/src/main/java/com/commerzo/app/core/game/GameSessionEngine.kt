
package com.commerzo.app.core.game

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.commerzo.app.data.model.GameSessionOptions
import com.commerzo.app.data.model.GameSessionSummary

enum class GamePhase {
    IDLE,
    RUNNING,
    PAUSED,
    ANSWERED,
    COMPLETED
}

@Stable
class GameSessionEngine {

    var phase by mutableStateOf(GamePhase.IDLE)
        private set

    var questionIndex by mutableStateOf(0)
        private set

    var totalQuestions by mutableStateOf(0)
        private set

    var score by mutableStateOf(0)
        private set

    var correct by mutableStateOf(0)
        private set

    var incorrect by mutableStateOf(0)
        private set

    var unattempted by mutableStateOf(0)
        private set

    var elapsedMillis by mutableStateOf(0L)
        private set

    var remainingMillis by mutableStateOf<Long?>(null)
        private set

    var options by mutableStateOf(GameSessionOptions())
        private set

    val isRunning: Boolean
        get() = phase == GamePhase.RUNNING

    val isPaused: Boolean
        get() = phase == GamePhase.PAUSED

    val isFinished: Boolean
        get() = phase == GamePhase.COMPLETED

    fun start(
        questionCount: Int,
        sessionOptions: GameSessionOptions = GameSessionOptions()
    ) {
        require(questionCount >= 0)
        require(
            sessionOptions.countdownSeconds == null ||
                sessionOptions.countdownSeconds > 0
        )
        require(sessionOptions.autoNextDelayMillis >= 0L)

        options = sessionOptions
        totalQuestions = questionCount
        questionIndex = 0
        score = 0
        correct = 0
        incorrect = 0
        unattempted = 0
        elapsedMillis = 0L

        remainingMillis = sessionOptions.countdownSeconds?.times(1000L)

        phase = if (questionCount == 0) {
            GamePhase.COMPLETED
        } else {
            GamePhase.RUNNING
        }
    }

    fun beginCountdown(seconds: Int): Boolean {
        if (phase != GamePhase.RUNNING || seconds <= 0) {
            return false
        }

        remainingMillis = seconds * 1000L
        return true
    }

    fun pause() {
        if (phase == GamePhase.RUNNING) {
            phase = GamePhase.PAUSED
        }
    }

    fun resume() {
        if (phase == GamePhase.PAUSED) {
            phase = GamePhase.RUNNING
        }
    }

    fun tick(deltaMillis: Long = 1000L) {
        if (phase != GamePhase.RUNNING || deltaMillis <= 0L) {
            return
        }

        if (options.stopwatchEnabled) {
            elapsedMillis += deltaMillis
        }

        val remaining = remainingMillis ?: return
        val updated = (remaining - deltaMillis).coerceAtLeast(0L)

        remainingMillis = updated

        if (updated == 0L) {
            skipCurrent()
        }
    }

    fun submitAnswer(isCorrect: Boolean): Boolean {
        if (phase != GamePhase.RUNNING) return false

        if (isCorrect) {
            correct++
            score++
        } else {
            incorrect++
        }

        phase = GamePhase.ANSWERED
        return true
    }

    fun skipCurrent(): Boolean {
        if (phase != GamePhase.RUNNING) return false

        unattempted++
        phase = GamePhase.ANSWERED
        return true
    }

    fun nextQuestion(): Boolean {
        if (phase != GamePhase.ANSWERED) return false

        if (questionIndex + 1 >= totalQuestions) {
            finish()
            return false
        }

        questionIndex++
        remainingMillis = options.countdownSeconds?.times(1000L)
        phase = GamePhase.RUNNING

        return true
    }

    fun finish() {
        if (
            phase == GamePhase.IDLE ||
            phase == GamePhase.COMPLETED
        ) return

        phase = GamePhase.COMPLETED
    }

    fun summary(gameId: String): GameSessionSummary {
        return GameSessionSummary(
            gameId = gameId,
            score = score,
            maxScore = totalQuestions,
            correct = correct,
            incorrect = incorrect,
            unattempted = unattempted,
            elapsedMillis = elapsedMillis
        )
    }

    fun reset() {
        phase = GamePhase.IDLE
        questionIndex = 0
        totalQuestions = 0
        score = 0
        correct = 0
        incorrect = 0
        unattempted = 0
        elapsedMillis = 0L
        remainingMillis = null
        options = GameSessionOptions()
    }
}
