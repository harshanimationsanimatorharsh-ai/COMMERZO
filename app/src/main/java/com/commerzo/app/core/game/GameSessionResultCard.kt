
package com.commerzo.app.core.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.commerzo.app.data.model.GameSessionSummary

@Composable
fun GameSessionResultCard(
    summary: GameSessionSummary,
    title: String = "GAME COMPLETED 🎉"
) {
    val minutes = summary.elapsedMillis / 60000L
    val seconds = (summary.elapsedMillis / 1000L) % 60L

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
                .padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                "${summary.score} / ${summary.maxScore}",
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.ExtraBold
            )

            Text("Correct: ${summary.correct}")
            Text("Wrong: ${summary.incorrect}")
            Text("Unattempted: ${summary.unattempted}")

            Spacer(Modifier.height(4.dp))

            Text(
                "Accuracy: ${summary.accuracyPercent}%",
                fontWeight = FontWeight.Bold
            )

            LinearProgressIndicator(
                progress = { summary.accuracyPercent / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
            )

            Row(modifier = Modifier.fillMaxWidth()) {
                Text("Total time")
                Spacer(Modifier.weight(1f))
                Text(
                    "%02d:%02d".format(minutes, seconds),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
