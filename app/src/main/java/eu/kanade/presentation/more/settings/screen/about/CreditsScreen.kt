package eu.kanade.presentation.more.settings.screen.about

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import eu.kanade.presentation.components.AppBar
import eu.kanade.presentation.more.settings.widget.TextPreferenceWidget
import mihon.core.navigation.LocalNavigator
import mihon.core.navigation.OpenSourceLicensesRoute
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.components.ScrollbarLazyColumn
import tachiyomi.presentation.core.components.material.Scaffold
import tachiyomi.presentation.core.i18n.stringResource

private const val UMI_REPO = "https://github.com/Edward41666/Tomato-mihon-vers-es-0.1"

private data class CreditEntry(
    val name: String,
    val meta: String,
    val usage: String,
    val url: String,
)

@Composable
fun CreditsScreen() {
    val navigator = LocalNavigator.current
    val uriHandler = LocalUriHandler.current
    val open: (String) -> Unit = { uriHandler.openUri(it) }

    val upstream = listOf(
        CreditEntry(
            name = "Animetail",
            meta = "Animetailapp · Apache-2.0",
            usage = stringResource(MR.strings.credits_animetail_use),
            url = "https://github.com/Animetailapp/Animetail",
        ),
        CreditEntry(
            name = "Mihon",
            meta = "mihonapp · Apache-2.0",
            usage = stringResource(MR.strings.credits_mihon_use),
            url = "https://github.com/mihonapp/mihon",
        ),
        CreditEntry(
            name = "Tachiyomi",
            meta = "tachiyomiorg · Apache-2.0",
            usage = stringResource(MR.strings.credits_tachiyomi_use),
            url = "https://github.com/tachiyomiorg/tachiyomi",
        ),
        CreditEntry(
            name = "Aniyomi",
            meta = "aniyomiorg · Apache-2.0",
            usage = stringResource(MR.strings.credits_aniyomi_use),
            url = "https://github.com/aniyomiorg/aniyomi",
        ),
    )

    val player = listOf(
        CreditEntry(
            name = "mpvKt",
            meta = "Abdallah Mehiz · Apache-2.0",
            usage = stringResource(MR.strings.credits_mpvkt_use),
            url = "https://github.com/abdallahmehiz/mpvKt",
        ),
        CreditEntry(
            name = "mpv / libmpv",
            meta = "mpv contributors · GPL-2.0+ / LGPL-2.1+",
            usage = stringResource(MR.strings.credits_mpv_use),
            url = "https://github.com/mpv-player/mpv",
        ),
        CreditEntry(
            name = "mpv-android",
            meta = "Ilya Zhuravlev, sfan5 · MIT",
            usage = stringResource(MR.strings.credits_mpv_android_use),
            url = "https://github.com/mpv-android/mpv-android",
        ),
        CreditEntry(
            name = "FFmpeg Kit Next",
            meta = "AngelKrak, Taner Sener · LGPL-3.0",
            usage = stringResource(MR.strings.credits_ffmpeg_use),
            url = "https://github.com/AngelKrak/ffmpeg-kit-next",
        ),
        CreditEntry(
            name = "AniSkip API",
            meta = "aniskip · MIT",
            usage = stringResource(MR.strings.credits_aniskip_use),
            url = "https://github.com/aniskip/aniskip-api",
        ),
    )

    val adapted = listOf(
        CreditEntry(
            name = "Saikou",
            meta = "saikou-app · GPL-3.0",
            usage = stringResource(MR.strings.credits_saikou_use),
            url = "https://github.com/saikou-app/saikou",
        ),
        CreditEntry(
            name = "Animiru",
            meta = "Quickdev · used with permission",
            usage = stringResource(MR.strings.credits_animiru_use),
            url = "https://github.com/Animiru/Animiru",
        ),
        CreditEntry(
            name = "KizzyRPC",
            meta = "dead8309 · Apache-2.0",
            usage = stringResource(MR.strings.credits_kizzyrpc_use),
            url = "https://github.com/dead8309/KizzyRPC",
        ),
        CreditEntry(
            name = "komf",
            meta = "Snd-R · MIT",
            usage = stringResource(MR.strings.credits_komf_use),
            url = "https://github.com/Snd-R/komf",
        ),
        CreditEntry(
            name = "tokyonight.nvim",
            meta = "folke · Apache-2.0",
            usage = stringResource(MR.strings.credits_tokyonight_use),
            url = "https://github.com/folke/tokyonight.nvim",
        ),
        CreditEntry(
            name = "Highlight",
            meta = "Irineu333 (NeoUtils) · MIT",
            usage = stringResource(MR.strings.credits_highlight_use),
            url = "https://github.com/Irineu333/Highlight",
        ),
        CreditEntry(
            name = "compose-code-editor",
            meta = "Qawaz / wiqis · MIT",
            usage = stringResource(MR.strings.credits_codeeditor_use),
            url = "https://github.com/wiqis/compose-code-editor",
        ),
    )

    val native = listOf(
        CreditEntry(
            name = "Discord Social SDK",
            meta = "Discord Inc. · proprietary",
            usage = stringResource(MR.strings.credits_discord_sdk_use),
            url = "https://discord.com/developers/docs/social-sdk",
        ),
        CreditEntry(
            name = "TorrServer",
            meta = "YouROK; Secozzi; Diegopyl1209 · GPL-3.0",
            usage = stringResource(MR.strings.credits_torrserver_use),
            url = "https://github.com/YouROK/TorrServer",
        ),
    )

    val documents = listOf(
        CreditEntry(
            name = "CREDITS.md",
            meta = stringResource(MR.strings.credits_doc_credits),
            usage = "",
            url = "$UMI_REPO/blob/main/CREDITS.md",
        ),
        CreditEntry(
            name = "THIRD_PARTY_LICENSES.md",
            meta = stringResource(MR.strings.credits_doc_third_party),
            usage = "",
            url = "$UMI_REPO/blob/main/THIRD_PARTY_LICENSES.md",
        ),
        CreditEntry(
            name = "NOTICE",
            meta = stringResource(MR.strings.credits_doc_notice),
            usage = "",
            url = "$UMI_REPO/blob/main/NOTICE",
        ),
        CreditEntry(
            name = "LICENSE",
            meta = stringResource(MR.strings.credits_doc_license),
            usage = "",
            url = "$UMI_REPO/blob/main/LICENSE",
        ),
    )

    val sectionUpstream = stringResource(MR.strings.credits_section_upstream)
    val sectionPlayer = stringResource(MR.strings.credits_section_player)
    val sectionCode = stringResource(MR.strings.credits_section_code)
    val sectionNative = stringResource(MR.strings.credits_section_native)
    val sectionDocs = stringResource(MR.strings.credits_section_docs)

    Scaffold(
        topBar = { scrollBehavior ->
            AppBar(
                title = stringResource(MR.strings.credits_and_licenses),
                navigateUp = navigator::pop,
                scrollBehavior = scrollBehavior,
            )
        },
    ) { contentPadding ->
        ScrollbarLazyColumn(contentPadding = contentPadding) {
            item(key = "credits_intro") {
                Text(
                    text = stringResource(MR.strings.credits_intro),
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            creditSection(
                title = sectionUpstream,
                entries = upstream,
                onOpen = open,
            )
            creditSection(
                title = sectionPlayer,
                entries = player,
                onOpen = open,
            )
            creditSection(
                title = sectionCode,
                entries = adapted,
                onOpen = open,
            )
            creditSection(
                title = sectionNative,
                entries = native,
                onOpen = open,
            )
            item(key = "credits_libraries") {
                TextPreferenceWidget(
                    title = stringResource(MR.strings.licenses),
                    subtitle = stringResource(MR.strings.credits_libraries_use),
                    onPreferenceClick = { navigator.push(OpenSourceLicensesRoute) },
                )
            }
            creditSection(
                title = sectionDocs,
                entries = documents,
                onOpen = open,
            )
        }
    }
}

private fun LazyListScope.creditSection(
    title: String,
    entries: List<CreditEntry>,
    onOpen: (String) -> Unit,
) {
    item(key = "credits_section_$title") {
        Text(
            text = title,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 4.dp),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary,
        )
    }
    items(
        items = entries,
        key = { entry -> "${entry.name}|${entry.url}" },
    ) { entry ->
        TextPreferenceWidget(
            title = entry.name,
            subtitle = if (entry.usage.isBlank()) entry.meta else "${entry.meta}\n${entry.usage}",
            onPreferenceClick = { onOpen(entry.url) },
        )
    }
}
