package tachiyomi.domain.items.episode.heatmap

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class WatchHeatmapMathTest {

    @Test
    fun `zero duration has no band`() {
        assertNull(WatchHeatmapMath.bandFor(0L, 0L))
        assertNull(WatchHeatmapMath.bandFor(1000L, 0L))
        assertEquals(emptyList<Int>(), WatchHeatmapMath.bandsPlayed(0L, 1000L, 0L))
    }

    @Test
    fun `negative and beyond-the-end positions are rejected`() {
        assertNull(WatchHeatmapMath.bandFor(-1L, 100_000L))
        assertNull(WatchHeatmapMath.bandFor(100_001L, 100_000L))
    }

    @Test
    fun `bands spread evenly over the episode`() {
        assertEquals(0, WatchHeatmapMath.bandFor(0L, 100_000L))
        assertEquals(49, WatchHeatmapMath.bandFor(49_000L, 100_000L))
        assertEquals(99, WatchHeatmapMath.bandFor(99_999L, 100_000L))
        // Exactly at the end belongs to the last band, never to band 100.
        assertEquals(99, WatchHeatmapMath.bandFor(100_000L, 100_000L))
    }

    @Test
    fun `different durations scale independently`() {
        assertEquals(50, WatchHeatmapMath.bandFor(12 * 60_000L, 24 * 60_000L))
        assertEquals(50, WatchHeatmapMath.bandFor(6 * 60_000L, 12 * 60_000L))
        assertEquals(25, WatchHeatmapMath.bandFor(6 * 60_000L, 24 * 60_000L))
    }

    @Test
    fun `continuous playback returns the bands crossed`() {
        assertEquals(listOf(0, 1, 2), WatchHeatmapMath.bandsPlayed(0L, 2500L, 100_000L))
    }

    @Test
    fun `a seek is not watched time`() {
        assertEquals(emptyList<Int>(), WatchHeatmapMath.bandsPlayed(10_000L, 60_000L, 100_000L))
        assertEquals(emptyList<Int>(), WatchHeatmapMath.bandsPlayed(60_000L, 10_000L, 100_000L))
    }

    @Test
    fun `normalize pads and bar heights scale to the busiest band`() {
        val normalized = WatchHeatmapMath.normalize(intArrayOf(1, 2, 0))
        assertEquals(100, normalized.size)
        assertEquals(0, normalized[99])

        val heights = WatchHeatmapMath.barHeights(intArrayOf(1, 2, 0))
        assertEquals(0.5f, heights[0])
        assertEquals(1f, heights[1])
        assertEquals(0f, heights[2])
        assertEquals(100, heights.size)
    }

    @Test
    fun `average handles empty and filled arrays`() {
        assertEquals(0f, WatchHeatmapMath.average(IntArray(0)))
        assertEquals(1.5f, WatchHeatmapMath.average(intArrayOf(1, 2)))
    }
}
