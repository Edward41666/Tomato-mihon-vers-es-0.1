package tachiyomi.domain.items.episode.heatmap.repository

interface WatchHeatmapRepository {
    /** Counts per band (index 0..99) for [episodeId], padded to 100 entries. */
    suspend fun getBands(episodeId: Long): IntArray

    /** Adds one watch to every band in [bands]. */
    suspend fun incrementBands(episodeId: Long, bands: Collection<Int>)

    /** Records a seek inside the episode. [source] is "button", "gesture" or "double_tap". */
    suspend fun recordJump(episodeId: Long, fromMs: Long, toMs: Long, source: String)

    /** Records a stretch played faster than normal speed. */
    suspend fun recordSpeedPeriod(episodeId: Long, startMs: Long, endMs: Long, speed: Float)

    /** Removes all heatmap data of [episodeId]. */
    suspend fun clear(episodeId: Long)
}
