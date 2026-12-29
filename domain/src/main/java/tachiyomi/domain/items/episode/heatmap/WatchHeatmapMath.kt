package tachiyomi.domain.items.episode.heatmap

/**
 * Pure math for the local watch heatmap. An episode is split into [BAND_COUNT] equal bands;
 * everything here is side-effect free so it can be unit tested without Android or the database.
 */
object WatchHeatmapMath {
    const val BAND_COUNT = 100

    /** Band for [positionMs] inside an episode of [durationMs], or null when it cannot be placed. */
    fun bandFor(positionMs: Long, durationMs: Long): Int? {
        if (durationMs <= 0L || positionMs < 0L || positionMs > durationMs) return null
        return ((positionMs * BAND_COUNT) / durationMs).toInt().coerceIn(0, BAND_COUNT - 1)
    }

    /**
     * Bands actually covered by continuous playback from [fromMs] to [toMs]. Long gaps are seeks,
     * not watching, so they return nothing.
     */
    fun bandsPlayed(fromMs: Long, toMs: Long, durationMs: Long, maxStepMs: Long = 5_000L): List<Int> {
        if (durationMs <= 0L) return emptyList()
        val delta = toMs - fromMs
        if (delta <= 0L || delta > maxStepMs) return emptyList()
        val first = bandFor(fromMs.coerceAtLeast(0L), durationMs) ?: return emptyList()
        val last = bandFor(toMs.coerceAtMost(durationMs), durationMs) ?: return emptyList()
        return (first..last).toList()
    }

    /** Fixed-size count array for the 100 bands, tolerating an empty or shorter stored array. */
    fun normalize(counts: IntArray): IntArray {
        val out = IntArray(BAND_COUNT)
        counts.copyInto(out, endIndex = minOf(counts.size, BAND_COUNT))
        return out
    }

    /** Bar heights (0f..1f) for drawing the graph, one per band. */
    fun barHeights(counts: IntArray): FloatArray {
        val normalized = normalize(counts)
        val max = normalized.maxOrNull()?.coerceAtLeast(1) ?: 1
        return FloatArray(BAND_COUNT) { normalized[it].toFloat() / max.toFloat() }
    }

    /** Mean number of watches per band, useful for summaries and tests. */
    fun average(counts: IntArray): Float {
        if (counts.isEmpty()) return 0f
        return counts.sum().toFloat() / counts.size.toFloat()
    }
}
