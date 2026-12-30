// Modificado para o Umi (Edward41666), 2026. Baseado no Animetail (Apache-2.0).
package eu.kanade.tachiyomi.data.torrent.service

import android.content.Context

// O servidor de torrent embutido (TorrServer, GPL-3.0) foi removido do Umi.
@Suppress("UNUSED_PARAMETER", "RedundantSuspendModifier")
object TorrentServerService {
    suspend fun start(context: Context) = Unit

    fun stop(context: Context) = Unit

    suspend fun wait(context: Context, timeout: Int = -1): Boolean = false
}
