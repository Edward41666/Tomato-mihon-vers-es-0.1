# Umi — Credits

**Umi is an independent, unofficial project.** It is not affiliated with, endorsed by, or
sponsored by Animetail, Aniyomi, Mihon, Tachiyomi, their contributors, or any content provider.
Umi is a community fork of Animetail, distributed under the Apache License 2.0
(see [LICENSE](./LICENSE)).

- Umi repository: <https://github.com/Edward41666/Tomato-mihon-vers-es-0.1>
- Fork base: Animetail commit `004ea9f01e5d90d5547f53f423325bf068d3ca6c`
  (<https://github.com/Animetailapp/Animetail>)
- Audit date: 2026-12-29

This file only records attribution and license facts verified against the source tree and the
official repositories. It does not replace legal advice. Open questions are listed in
[Known open issues](#known-open-issues).

## 1. Upstream projects

| Project | Organization / authors (official record) | License | Official repository | Used in Umi for |
|---|---|---|---|---|
| **Animetail** | Animetailapp (organization); © 2024 The Animetail Open Source Project | Apache-2.0 | <https://github.com/Animetailapp/Animetail> | Direct fork base: application structure, extension system, manga reader, anime pages and player layer. |
| **Aniyomi** | aniyomiorg (organization); © 2024 Aniyomi Open Source Project | Apache-2.0 | <https://github.com/aniyomiorg/aniyomi> (repository archived) | Anime sources, anime player and anime library model, inherited through Animetail. |
| **Mihon** | mihonapp (organization); © 2024 Mihon Open Source Project | Apache-2.0 | <https://github.com/mihonapp/mihon> | Manga reader core, library, tracking, backups and extension infrastructure, inherited through Animetail. |
| **Tachiyomi** | tachiyomiorg (organization); © 2015 Javier Tomás | Apache-2.0 | <https://github.com/tachiyomiorg/tachiyomi> (original repository unreachable as of 2026-12-29, HTTP 404) | Original Android manga reader that Mihon and Aniyomi descend from; source lineage visible in the `eu.kanade.tachiyomi` package names. |

Copyright notices preserved from the upstream Animetail README (`README.md`):

```text
Copyright © 2015 Javier Tomás
Copyright © 2024 Mihon Open Source Project
Copyright © 2024 Aniyomi Open Source Project
Copyright © 2024 The Animetail Open Source Project
```

GitHub contributor pages for the upstream projects:

- Animetail contributors: <https://github.com/Animetailapp/Animetail/graphs/contributors>
- Mihon contributors: <https://github.com/mihonapp/mihon/graphs/contributors>
- Aniyomi contributors: <https://github.com/aniyomiorg/aniyomi/graphs/contributors>
- Tachiyomi contributors: <https://github.com/tachiyomiorg/tachiyomi/graphs/contributors> (repository currently unreachable)

Additional copyright notices found in source files:

| Notice | Where |
|---|---|
| `Copyright 2024 Abdallah Mehiz` | 41 player source files under `app/src/main/java/` (player UI, `PlayerActivity.kt`, `PlayerViewModel.kt`, `GestureHandler.kt`, components, panels, sheets), each also referencing <https://github.com/abdallahmehiz/mpvKt> |
| `Copyright 2024 Mihon Open Source Project` / `Copyright 2015-2024 Javier Tomás` / `Copyright (c) 2024 Zachary Wander` | `app/src/main/java/mihon/app/shizuku/ShellInterface.kt` |
| `Copyright 2021 The Android Open Source Project` | `presentation-core/src/main/java/tachiyomi/presentation/core/util/Elevation.kt` |

## 2. Code adapted from other projects

| Project | Author / organization | License | Repository | Where used in Umi |
|---|---|---|---|---|
| **mpvKt** | © 2024 Abdallah Mehiz | Apache-2.0 | <https://github.com/abdallahmehiz/mpvKt> | Player UI components and player logic in 41 files under `app/src/main/java/eu/kanade/...` (see notices above). |
| **AniSkip API** (`aniskip-api`) | © 2021 Lexes Jan Mantiquilla (aniskip) | MIT | <https://github.com/aniskip/aniskip-api> · service at <https://api.aniskip.com> | Opening/ending skip-time requests in `app/src/main/java/eu/kanade/tachiyomi/ui/player/utils/AniSkipApi.kt`. |
| **Saikou** | saikou-app (organization) | GPL-3.0 (per project metadata; repository disabled after a DMCA takedown, HTTP 451) | <https://github.com/saikou-app/saikou> | `AniSkipApi.kt` carries the comment `credits: https://github.com/saikou-app/saikou/.../AniSkip.kt`; `DiscordRPCModels.kt` references Saikou for refactored code. See [Known open issues](#known-open-issues). |
| **Animiru** | Quickdev / Animiru | No license file declared in the repository (`Animiru/Animiru`, default branch `master-uwu`) | <https://github.com/Animiru/Animiru> | Discord integration files (`Discord.kt`, `DiscordRPCModels.kt`, `DiscordRPCService.kt`) state "Taken from Animiru. Thank you Quickdev for permission!". |
| **KizzyRPC** | dead8309 | Apache-2.0 | <https://github.com/dead8309/KizzyRPC> | Original Discord Rich Presence model library referenced by `DiscordRPCModels.kt`. |
| **komf** | Snd-R | MIT | <https://github.com/Snd-R/komf> | Bangumi DTOs in `app/src/main/java/eu/kanade/tachiyomi/data/track/bangumi/dto/Infobox.kt`, derived from `komf` commit `4c260a3`. |
| **tokyonight.nvim** | folke | Apache-2.0 | <https://github.com/folke/tokyonight.nvim> | Tokyo Night color scheme in `app/src/main/java/eu/kanade/presentation/theme/colorscheme/TokyoNightColorScheme.kt`. |
| **Highlight** | NeoUtils / Irineu333 | MIT | <https://github.com/Irineu333/Highlight> (formerly `NeoUtils/Highlight`) | Syntax highlighting in `app/src/main/java/eu/kanade/presentation/more/settings/screen/player/editor/codeeditor/Highlight.kt`. |
| **compose-code-editor** | Qawaz / wiqis | MIT | <https://github.com/wiqis/compose-code-editor> (formerly `Qawaz/compose-code-editor`) | Code editor and some highlight rules in `app/src/main/java/eu/kanade/presentation/more/settings/screen/player/editor/codeeditor/SyntaxHighlight.kt`. |

## 3. Bundled, native and non-Maven components

| Component | Author / organization | License | Source | Where used in Umi |
|---|---|---|---|---|
| **mpv / libmpv** | mpv contributors | GPL-2.0-or-later as a whole; libmpv is LGPL-2.1-or-later when built without GPL-only parts | <https://github.com/mpv-player/mpv> | Playback engine reached through mpv-android-lib. |
| **mpv-android** (`io.github.angelkrak:mpv-android-lib:0.2.1`) | © 2016 Ilya Zhuravlev, sfan5; fork by AngelKrak | MIT (upstream LICENSE; fork POM declares MIT) | <https://github.com/mpv-android/mpv-android> · <https://github.com/AngelKrak/mpv-android> | Android wrapper and JNI bindings for libmpv used by the anime player. |
| **FFmpeg Kit Next** (`io.github.angelkrak:ffmpeg-kit-next:9.1.3`) | AngelKrak, Taner Sener | LGPL-3.0 (repository LICENSE) | <https://github.com/AngelKrak/ffmpeg-kit-next> | Media processing helpers shipped with the player; bundles FFmpeg 9.1. |
| **FFmpeg** | FFmpeg contributors | LGPL-2.1-or-later / GPL-2.0-or-later (build-dependent) | <https://ffmpeg.org> | Codecs and demuxers inside FFmpeg Kit Next. |
| **TorrServer** (`io.github.secozzi:torrserver:0.1.1`, `com.github.Diegopyl1209:torrentserver-aniyomi:c18f58e51b`) | YouROK (TorrServer); wrapper by Secozzi; fork by Diegopyl1209 | GPL-3.0 (upstream and Secozzi repository LICENSE; no license metadata in the Maven POM or in the Diegopyl1209 fork) | <https://github.com/YouROK/TorrServer> · <https://gitlab.com/Secozzi/torrserver> · <https://github.com/Diegopyl1209/torrentserver-aniyomi> | Local torrent streaming server used by the torrent player. |
| **Discord Social SDK** ("Partner SDK") | © Discord Inc. | Proprietary — not open source; use and redistribution governed by Discord's Developer Terms and Social SDK terms | <https://discord.com/developers/docs/social-sdk> | `app/libs/discord_partner_sdk.aar`, `app/src/main/jniLibs/arm64-v8a/libdiscord_partner_sdk.so`, generated headers `app/src/main/cpp/include/cdiscord.h` and `discordpp.h`; wraps Discord Rich Presence / login. |
| **WebRTC** (`libs/libwebrtc.jar`) | WebRTC project authors | BSD-3-Clause | <https://webrtc.googlesource.com/src> | Bundled inside `discord_partner_sdk.aar`; used by the Discord SDK. |
| **QuickJS** | © Fabrice Bellard and Charlie Gordon | MIT | <https://bellard.org/quickjs/> | Bundled inside `com.github.zhanghai.quickjs-java:quickjs-android` (wrapper Apache-2.0, CashApp quickjs-java). |
| **xmlutil** | pdvrieze / xmlutil contributors | Apache-2.0 | <https://github.com/pdvrieze/xmlutil> | XML serialization (listed in the generated library list). |
| **junrar** (`com.github.junrar:junrar:7.5.5`) | Alexander L. Roshal (UnRAR); junrar contributors | UnRAR License — free to handle RAR archives; **may not** be used to develop a RAR-compatible archiver | <https://github.com/junrar/junrar> | RAR archive extraction in the reader. |
| **Lua** | © Lua.org, PUC-Rio | MIT | <https://www.lua.org> | Not bundled by Umi; `app/src/main/cpp/custom_button_lua.cpp` only resolves Lua symbols exported by libmpv (`luaL_newstate`, `luaL_loadbufferx`, `lua_tolstring`, `lua_close`) through `dlsym`. |
| **Android SDK / Google Play services** | © Google | Android Software Development Kit License (proprietary; `ASDKL`) | <https://developer.android.com/studio/terms> | `play-services-base`, `-basement`, `-cast`, `-cast-framework`, `-flags`, `-tasks` (Cast and Google services integrations). |

## 4. Third-party libraries (Maven / Android)

The app resolves 325 libraries, listed with versions, developers and licenses in
[THIRD_PARTY_LICENSES.md](./THIRD_PARTY_LICENSES.md). The same list is generated inside the APK by
the AboutLibraries plugin and shown in the app under **Settings → About → Open source licenses**.

## 5. Known open issues

Recorded during the 2026-12-29 audit; no source code was changed to resolve them. They need review
before distributing builds outside personal use.

1. **Saikou (GPL-3.0) reference in Apache-2.0 code.** `AniSkipApi.kt` credits Saikou as the origin
   of the AniSkip client code, and `DiscordRPCModels.kt` points to Saikou for refactored code.
   Saikou was published under GPL-3.0 and its repository is now disabled (DMCA, HTTP 451), so the
   exact license text and the amount of code taken could not be re-verified from the original
   repository. Code derived from a GPL-3.0 work inside an Apache-2.0 project can carry copyleft
   obligations. Legal review or an independent rewrite of those two files is recommended.
2. **No license declared by two sources.** `Animiru/Animiru` has no license file; the Discord
   files state the code was used with the author's permission. The Diegopyl1209 TorrServer fork
   declares no license (upstream TorrServer is GPL-3.0). The Secozzi TorrServer GitLab repository
   has a GPL-3.0 `LICENSE` file, but its Maven POM declares no license.
3. **Proprietary binaries.** `discord_partner_sdk.aar`, `libdiscord_partner_sdk.so` and the
   Discord headers are proprietary Discord SDK files, not open source; redistribution is subject to
   Discord's terms. `libdiscord_partner_sdk.so` is bundled twice (inside the AAR and in
   `app/src/main/jniLibs/arm64-v8a/`).
4. **Copyleft components in the APK.** libmpv/mpv (GPL-2.0+/LGPL-2.1+), FFmpeg Kit Next /
   FFmpeg (LGPL-3.0 / LGPL-2.1+ / GPL-2.0+) and TorrServer (GPL-3.0) are shipped inside the
   application. Their respective licenses apply to those components; written offers / source
   availability obligations should be checked before public binary distribution.
5. **UnRAR restriction.** `junrar` is under the UnRAR License, which forbids using the code to
   develop a RAR-compatible archiver. Umi only extracts RAR archives.
6. **Dead upstream link.** The original Tachiyomi repository returns HTTP 404 (project
   discontinued); the copyright notice is preserved here and in the upstream README.
7. **License metadata gaps in the generated list.** AboutLibraries reported no license for
   `com.github.chrisbanes:PhotoView`, `com.github.tachiyomiorg:DirectionalViewPager` and
   `com.github.Diegopyl1209:torrentserver-aniyomi`. The first two are Apache-2.0 per their
   repositories; the third is documented as GPL-3.0 (upstream) in this file. Four license names
   were stored as hashes by AboutLibraries and were mapped by hand in THIRD_PARTY_LICENSES.md:
   `ffmpeg-kit-next` → LGPL-3.0, `torrserver` → GPL-3.0, `re2j` → BSD-3-Clause, `junrar` → UnRAR.
