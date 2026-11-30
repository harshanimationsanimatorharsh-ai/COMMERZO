
package com.commerzo.app.core.game

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.commerzo.app.core.game.GameSessionEngine

@Composable
fun GameSessionTimer(
    engine: GameSessionEngine,
    modifier: Modifier = Modifier
) {
    val totalSeconds = (engine.remainingMillis ?: engine.elapsedMillis) / 1000L
    val minutes = totalSeconds / 60L
    val seconds = totalSeconds % 60L

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50.dp),
        color = MaterialTheme.colorScheme.secondaryContainer
    ) {
        Text(
            text = "%02d:%02d".format(minutes, seconds),
            modifier = Modifier.then(Modifier),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}
