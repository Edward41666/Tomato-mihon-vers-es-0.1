// Modificado para o Umi (Edward41666), 2026. Baseado no Animetail (Apache-2.0).
package eu.kanade.tachiyomi.ui.player.utils

import eu.kanade.tachiyomi.animesource.model.ChapterType
import eu.kanade.tachiyomi.animesource.model.TimeStamp
import eu.kanade.tachiyomi.network.GET
import eu.kanade.tachiyomi.network.POST
import eu.kanade.tachiyomi.network.jsonMime
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.double
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.longOrNull
import kotlinx.serialization.json.put
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

/** Cliente dos serviços AniSkip (https://api.aniskip.com) e AniList. */
class AniSkipApi(private val json: Json) {
    private val client = OkHttpClient()

    private enum class Segment(val id: String, val label: String, val type: ChapterType) {
        OPENING("op", "Opening", ChapterType.Opening),
        ENDING("ed", "Ending", ChapterType.Ending),
        RECAP("recap", "Recap", ChapterType.Recap),
        MIXED_OPENING("mixed-op", "Mixed-op", ChapterType.MixedOp),
        MIXED_ENDING("mixed-ed", "Ending", ChapterType.Ending),
    }

    fun getResult(malId: Int, episodeNumber: Int, episodeLength: Long): List<TimeStamp>? {
        val url = "https://api.aniskip.com/v2/skip-times/$malId/$episodeNumber".toHttpUrl()
            .newBuilder()
            .apply { Segment.entries.forEach { addQueryParameter("types[]", it.id) } }
            .addQueryParameter("episodeLength", episodeLength.toString())
            .build()

        return runCatching {
            val root = fetch(GET(url.toString()))
            if (!root.getValue("found").jsonPrimitive.boolean) return null
            root.getValue("results").jsonArray.mapNotNull { element ->
                val item = element.jsonObject
                val id = item.getValue("skipType").jsonPrimitive.content
                val segment = Segment.entries.firstOrNull { it.id == id } ?: return@mapNotNull null
                val interval = item.getValue("interval").jsonObject
                TimeStamp(
                    start = interval.getValue("startTime").jsonPrimitive.double,
                    end = interval.getValue("endTime").jsonPrimitive.double,
                    name = segment.label,
                    type = segment.type,
                )
            }
        }.getOrNull()
    }

    /** Converte um ID do AniList no ID do MyAnimeList; 0 quando não há. */
    fun getMalIdFromAL(id: Long): Long = runCatching {
        val body = buildJsonObject { put("query", "query { Media(id: $id) { idMal } }") }
            .toString()
            .toRequestBody(jsonMime)
        fetch(POST("https://graphql.anilist.co", body = body))
            .getValue("data").jsonObject
            .getValue("Media").jsonObject
            .getValue("idMal").jsonPrimitive.longOrNull
    }.getOrNull() ?: 0L

    private fun fetch(request: Request) = client.newCall(request).execute().use { response ->
        json.parseToJsonElement(response.body.string()).jsonObject
    }
}
