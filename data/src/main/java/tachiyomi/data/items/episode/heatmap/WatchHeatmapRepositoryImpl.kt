package tachiyomi.data.items.episode.heatmap

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import tachiyomi.data.handlers.anime.AnimeDatabaseHandler
import tachiyomi.domain.items.episode.heatmap.WatchHeatmapMath
import tachiyomi.domain.items.episode.heatmap.repository.WatchHeatmapRepository

@Inject
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class WatchHeatmapRepositoryImpl(
    private val handler: AnimeDatabaseHandler,
) : WatchHeatmapRepository {

    override suspend fun getBands(episodeId: Long): IntArray {
        val rows = handler.awaitList { watch_heatmapQueries.getBandCounts(episodeId) }
        val counts = IntArray(WatchHeatmapMath.BAND_COUNT)
        for (row in rows) {
            val band = row.band.toInt()
            if (band in 0 until WatchHeatmapMath.BAND_COUNT) {
                counts[band] = row.times.toInt().coerceAtLeast(0)
            }
        }
        return counts
    }

    override suspend fun incrementBands(episodeId: Long, bands: Collection<Int>) {
        if (bands.isEmpty()) return
        handler.await(inTransaction = true) {
            for (band in bands) {
                if (band in 0 until WatchHeatmapMath.BAND_COUNT) {
                    watch_heatmapQueries.incrementBand(episodeId = episodeId, band = band.toLong())
                }
            }
        }
    }

    override suspend fun recordJump(episodeId: Long, fromMs: Long, toMs: Long, source: String) {
        handler.await {
            watch_heatmapQueries.insertJump(
                episodeId = episodeId,
                fromMs = fromMs,
                toMs = toMs,
                source = source,
                createdAt = System.currentTimeMillis(),
            )
        }
    }

    override suspend fun recordSpeedPeriod(episodeId: Long, startMs: Long, endMs: Long, speed: Float) {
        handler.await {
            watch_heatmapQueries.insertSpeedPeriod(
                episodeId = episodeId,
                startMs = startMs,
                endMs = endMs,
                speed = speed.toDouble(),
                createdAt = System.currentTimeMillis(),
            )
        }
    }

    override suspend fun clear(episodeId: Long) {
        handler.await(inTransaction = true) {
            watch_heatmapQueries.deleteBandsByEpisodeId(episodeId)
            watch_heatmapQueries.deleteJumpsByEpisodeId(episodeId)
            watch_heatmapQueries.deleteSpeedPeriodsByEpisodeId(episodeId)
        }
    }
}
