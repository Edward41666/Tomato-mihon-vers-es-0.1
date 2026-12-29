package eu.kanade.tachiyomi.ui.player.controls

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import eu.kanade.tachiyomi.ui.player.PlayerViewModel

/**
 * Cancelable countdown shown when the episode reaches the end with autoplay on.
 * The next episode only starts after the countdown reaches zero.
 */
@Composable
fun NextEpisodeCountdown(
    viewModel: PlayerViewModel,
    modifier: Modifier = Modifier,
) {
    val secondsLeft by viewModel.nextEpisodeCountdown.collectAsState()
    val countdown = secondsLeft ?: return

    Box(
        modifier = modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 96.dp),
        contentAlignment = Alignment.BottomEnd,
    ) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.Black.copy(alpha = 0.75f),
            contentColor = Color.White,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 16.dp, end = 4.dp, top = 2.dp, bottom = 2.dp),
            ) {
                Text(
                    text = "Próximo episódio em ${countdown}s",
                    style = MaterialTheme.typography.bodyLarge,
                )
                Spacer(Modifier.width(8.dp))
                TextButton(onClick = viewModel::cancelNextEpisodeCountdown) {
                    Text(text = "Cancelar", color = Color.White)
                }
            }
        }
    }
}
