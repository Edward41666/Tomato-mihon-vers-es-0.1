package eu.kanade.tachiyomi.data.connections.discord

import android.content.Context

// Rich Presence foi removido do Umi. Estas funções não fazem nada e existem
// apenas para os pontos de chamada continuarem compilando.

const val RICH_PRESENCE_TAG = "discord_rpc"

enum class DiscordScreen { APP, LIBRARY, UPDATES, HISTORY, BROWSE, MORE, WEBVIEW, VIDEO, MANGA }

data class PlayerData(
    val incognitoMode: Boolean = false,
    val animeId: Long? = null,
    val animeTitle: String? = null,
    val episodeNumber: String? = null,
    val episodeProgress: Pair<Int, Int>? = null,
    val thumbnailUrl: String? = null,
    val startTimestamp: Long? = null,
    val endTimestamp: Long? = null,
)

data class ReaderData(
    val incognitoMode: Boolean = false,
    val mangaId: Long? = null,
    val mangaTitle: String? = null,
    val chapterProgress: Pair<Int, Int> = Pair(0, 0),
    val chapterNumber: String? = null,
    val thumbnailUrl: String? = null,
)

object DiscordRpcManager {
    fun init(context: Context) = Unit
}

@Suppress("UNUSED_PARAMETER", "RedundantSuspendModifier")
object DiscordRPCService {
    var lastUsedScreen = DiscordScreen.APP

    fun start(context: Context) = Unit

    fun stop(context: Context, delay: Long = 0L) = Unit

    suspend fun setScreen(context: Context, discordScreen: DiscordScreen) = Unit

    suspend fun setAnimeScreen(context: Context, discordScreen: DiscordScreen, playerData: PlayerData = PlayerData()) = Unit

    suspend fun setMangaScreen(context: Context, discordScreen: DiscordScreen, readerData: ReaderData = ReaderData()) = Unit

    suspend fun setPlayerActivity(context: Context, playerData: PlayerData = PlayerData()) = Unit

    suspend fun setReaderActivity(context: Context, readerData: ReaderData = ReaderData()) = Unit
}
