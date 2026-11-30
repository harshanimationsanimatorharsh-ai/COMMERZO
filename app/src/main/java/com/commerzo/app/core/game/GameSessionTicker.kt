
package com.commerzo.app.core.game

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay

@Composable
fun GameSessionTicker(
    engine: GameSessionEngine,
    intervalMillis: Long = 1000L
) {
    require(intervalMillis > 0L)

    LaunchedEffect(engine, engine.phase, engine.options) {
        val needsTicks =
            engine.options.stopwatchEnabled ||
            engine.options.countdownSeconds != null

        while (engine.isRunning && needsTicks) {
            delay(intervalMillis)
            engine.tick(intervalMillis)
        }
    }
}
