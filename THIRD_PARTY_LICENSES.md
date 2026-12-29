# Umi — Third-Party Licenses

This file lists the third-party components included in Umi 0.1.0 and the license terms that apply.
Umi itself is distributed under the Apache License 2.0 (see [LICENSE](./LICENSE)); attribution for
upstream projects and adapted code is in [CREDITS.md](./CREDITS.md).

- Audit date: 2026-12-29
- Fork base: Animetail commit `004ea9f01e5d90d5547f53f423325bf068d3ca6c`
- Library metadata source: `app/build/generated/aboutLibraries/debug/res/raw/aboutlibraries.json`
  (AboutLibraries 15.3.0, 325 resolved libraries). The same metadata is bundled in the APK and
  shown in the app under **Settings → About → Open source licenses**.

## 1. Bundled and non-Maven components

These components are not fully described by the Maven metadata above and were verified manually
against their upstream repositories and the files in this tree.

| Component | License | Source | Notes |
|---|---|---|---|
| mpv / libmpv | GPL-2.0-or-later (mpv as a whole); LGPL-2.1-or-later for libmpv built without GPL-only parts | https://github.com/mpv-player/mpv | Playback engine, reached through mpv-android-lib. |
| mpv-android / `io.github.angelkrak:mpv-android-lib:0.2.1` | MIT (Copyright (c) 2016 Ilya Zhuravlev, sfan5) | https://github.com/mpv-android/mpv-android · https://github.com/AngelKrak/mpv-android | Android wrapper and JNI bindings for libmpv. |
| FFmpeg Kit Next / `io.github.angelkrak:ffmpeg-kit-next:9.1.3` | LGPL-3.0 | https://github.com/AngelKrak/ffmpeg-kit-next | Bundles FFmpeg 9.1. FFmpeg itself is LGPL-2.1-or-later / GPL-2.0-or-later depending on build: https://ffmpeg.org |
| TorrServer / `io.github.secozzi:torrserver:0.1.1` | GPL-3.0 | https://github.com/YouROK/TorrServer · https://gitlab.com/Secozzi/torrserver | The Secozzi repository contains a GPL-3.0 LICENSE file; the Maven POM declares no license. |
| `com.github.Diegopyl1209:torrentserver-aniyomi:c18f58e51b` | GPL-3.0 (upstream TorrServer; fork declares no license) | https://github.com/Diegopyl1209/torrentserver-aniyomi | Fork of YouROK/TorrServer with an Android build. |
| Discord Social SDK ("Partner SDK") | Proprietary (not open source) | https://discord.com/developers/docs/social-sdk | `app/libs/discord_partner_sdk.aar`, `app/src/main/jniLibs/arm64-v8a/libdiscord_partner_sdk.so`, `app/src/main/cpp/include/cdiscord.h`, `discordpp.h`. Redistribution governed by Discord's Developer Terms and Social SDK terms. |
| WebRTC (`libs/libwebrtc.jar`) | BSD-3-Clause | https://webrtc.googlesource.com/src | Bundled inside `discord_partner_sdk.aar`. |
| QuickJS | MIT (Copyright (c) Fabrice Bellard and Charlie Gordon) | https://bellard.org/quickjs/ | Bundled inside `com.github.zhanghai.quickjs-java:quickjs-android` (wrapper Apache-2.0). |
| Lua | MIT (Copyright (c) Lua.org, PUC-Rio) | https://www.lua.org | Not bundled by Umi; `app/src/main/cpp/custom_button_lua.cpp` calls Lua symbols exported by libmpv via `dlsym`. |
| Android SDK / Google Play services (`ASDKL`) | Android Software Development Kit License (proprietary) | https://developer.android.com/studio/terms | Six `com.google.android.gms:*` artifacts listed below. |

## 2. Maven / Android libraries

## 2. Libraries by license

| License | Libraries |
|---|---|
| Apache-2.0 | 281 |
| MIT | 25 |
| Android SDK License (ASDKL) | 6 |
| BSD-3-Clause | 5 |
| BSD-2-Clause | 4 |
| GPL-3.0 | 2 |
| LGPL-3.0 | 1 |
| UnRAR License | 1 |

### Android SDK License (ASDKL) (6)

- **play-services-base** — `com.google.android.gms:play-services-base:18.5.0`
- **play-services-basement** — `com.google.android.gms:play-services-basement:18.4.0`
- **play-services-cast** — `com.google.android.gms:play-services-cast:22.0.0`
- **play-services-cast-framework** — `com.google.android.gms:play-services-cast-framework:22.0.0`
- **play-services-flags** — `com.google.android.gms:play-services-flags:18.1.0`
- **play-services-tasks** — `com.google.android.gms:play-services-tasks:18.2.0`

### Apache-2.0 (281)

- **Activity** — `androidx.activity:activity:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/activity#1.13.0
- **Activity Compose** — `androidx.activity:activity-compose:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/activity#1.13.0
- **Activity Kotlin Extensions** — `androidx.activity:activity-ktx:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/activity#1.13.0
- **Annotation** — `androidx.annotation:annotation:1.11.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/annotation#1.11.0
- **Experimental annotation** — `androidx.annotation:annotation-experimental:1.5.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/annotation#1.5.1
- **AppCompat** — `androidx.appcompat:appcompat:1.8.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/appcompat#1.8.0
- **AppCompat Resources** — `androidx.appcompat:appcompat-resources:1.8.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/appcompat#1.8.0
- **Android Arch-Common** — `androidx.arch.core:core-common:2.2.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/arch-core#2.2.0
- **Android Arch-Runtime** — `androidx.arch.core:core-runtime:2.2.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/arch-core#2.2.0
- **AndroidX Autofill** — `androidx.autofill:autofill:1.0.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx
- **Biometric** — `androidx.biometric:biometric:1.2.0-alpha05` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/biometric#1.2.0-alpha05
- **Biometric Kotlin Extensions** — `androidx.biometric:biometric-ktx:1.2.0-alpha05` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/biometric#1.2.0-alpha05
- **Browser** — `androidx.browser:browser:1.10.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/browser#1.10.0
- **Support CardView v7** — `androidx.cardview:cardview:1.0.0` — The Android Open Source Project — http://developer.android.com/tools/extras/support-library.html
- **collections** — `androidx.collection:collection:1.6.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/collection#1.6.0
- **Collections Kotlin Extensions** — `androidx.collection:collection-ktx:1.6.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/collection#1.6.0
- **Compose Animation** — `androidx.compose.animation:animation:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-animation#1.13.0
- **Compose Animation Core** — `androidx.compose.animation:animation-core:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-animation#1.13.0
- **Compose Animation Graphics** — `androidx.compose.animation:animation-graphics:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-animation#1.13.0
- **Compose Foundation** — `androidx.compose.foundation:foundation:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-foundation#1.13.0
- **Compose Layouts** — `androidx.compose.foundation:foundation-layout:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-foundation#1.13.0
- **Material Adaptive** — `androidx.compose.material3.adaptive:adaptive:1.3.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-material3-adaptive#1.3.0
- **Compose Material3 Components** — `androidx.compose.material3:material3:1.5.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-material3#1.5.0
- **Material Adaptive Navigation Suite** — `androidx.compose.material3:material3-adaptive-navigation-suite:1.5.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-material3#1.5.0
- **Compose Material3 Ripple** — `androidx.compose.material3:material3-ripple:1.5.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-material3#1.5.0
- **Compose Material Components** — `androidx.compose.material:material:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-material#1.13.0
- **Compose Material Icons Core** — `androidx.compose.material:material-icons-core:1.7.8` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-material#1.7.8
- **Compose Material Icons Extended** — `androidx.compose.material:material-icons-extended:1.7.8` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-material#1.7.8
- **Compose Material Ripple** — `androidx.compose.material:material-ripple:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-material#1.13.0
- **Compose Runtime** — `androidx.compose.runtime:runtime:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-runtime#1.13.0
- **Compose Runtime Annotation** — `androidx.compose.runtime:runtime-annotation:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-runtime#1.13.0
- **Compose Runtime Retain** — `androidx.compose.runtime:runtime-retain:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-runtime#1.13.0
- **Compose Saveable** — `androidx.compose.runtime:runtime-saveable:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-runtime#1.13.0
- **Compose UI** — `androidx.compose.ui:ui:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-ui#1.13.0
- **Compose Geometry** — `androidx.compose.ui:ui-geometry:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-ui#1.13.0
- **Compose Graphics** — `androidx.compose.ui:ui-graphics:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-ui#1.13.0
- **Compose UI Text** — `androidx.compose.ui:ui-text:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-ui#1.13.0
- **Compose Tooling** — `androidx.compose.ui:ui-tooling:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-ui#1.13.0
- **Compose Tooling Data** — `androidx.compose.ui:ui-tooling-data:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-ui#1.13.0
- **Compose UI Preview Tooling** — `androidx.compose.ui:ui-tooling-preview:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-ui#1.13.0
- **Compose Unit** — `androidx.compose.ui:ui-unit:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-ui#1.13.0
- **Compose Util** — `androidx.compose.ui:ui-util:1.13.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/compose-ui#1.13.0
- **Jetpack Compose Libraries BOM** — `androidx.compose:compose-bom:2026.11.01` — https://developer.android.com/jetpack
- **AndroidX Futures** — `androidx.concurrent:concurrent-futures:1.1.0` — The Android Open Source Project — https://developer.android.com/topic/libraries/architecture/index.html
- **AndroidX Futures Kotlin Extensions** — `androidx.concurrent:concurrent-futures-ktx:1.1.0` — The Android Open Source Project — https://developer.android.com/topic/libraries/architecture/index.html
- **ConstraintLayout** — `androidx.constraintlayout:constraintlayout:2.2.2` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/constraintlayout#2.2.2
- **ConstraintLayout Compose** — `androidx.constraintlayout:constraintlayout-compose:1.1.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/constraintlayout#1.1.0
- **ConstraintLayout Core** — `androidx.constraintlayout:constraintlayout-core:1.1.2` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/constraintlayout#1.1.2
- **Support Coordinator Layout** — `androidx.coordinatorlayout:coordinatorlayout:1.1.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx
- **Core** — `androidx.core:core:1.19.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/core#1.19.1
- **Core Kotlin Extensions** — `androidx.core:core-ktx:1.19.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/core#1.19.1
- **RemoteViews** — `androidx.core:core-remoteviews:1.1.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/core#1.1.0
- **SplashScreen** — `androidx.core:core-splashscreen:1.2.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/core#1.2.0
- **androidx.core:core-viewtree** — `androidx.core:core-viewtree:1.0.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/core#1.0.0
- **Support Cursor Adapter** — `androidx.cursoradapter:cursoradapter:1.0.0` — The Android Open Source Project — http://developer.android.com/tools/extras/support-library.html
- **Custom View** — `androidx.customview:customview:1.2.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/customview#1.2.0
- **androidx.customview:poolingcontainer** — `androidx.customview:customview-poolingcontainer:1.0.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/customview#1.0.0
- **androidx.databinding:viewbinding** — `androidx.databinding:viewbinding:9.5.2`
- **Android DataStore** — `androidx.datastore:datastore:1.0.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/datastore#1.0.0
- **Android DataStore Core** — `androidx.datastore:datastore-core:1.0.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/datastore#1.0.0
- **Android Preferences DataStore** — `androidx.datastore:datastore-preferences:1.0.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/datastore#1.0.0
- **Android Preferences DataStore Core** — `androidx.datastore:datastore-preferences-core:1.0.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/datastore#1.0.0
- **Support Document File** — `androidx.documentfile:documentfile:1.0.0` — The Android Open Source Project — http://developer.android.com/tools/extras/support-library.html
- **Support Drawer Layout** — `androidx.drawerlayout:drawerlayout:1.1.1` — The Android Open Source Project — https://developer.android.com/jetpack/androidx
- **DynamicAnimation** — `androidx.dynamicanimation:dynamicanimation:1.1.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/dynamicanimation#1.1.0
- **Emoji2** — `androidx.emoji2:emoji2:1.7.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/emoji2#1.7.0
- **Emoji2 Views Helper** — `androidx.emoji2:emoji2-views-helper:1.7.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/emoji2#1.7.0
- **ExifInterface** — `androidx.exifinterface:exifinterface:1.4.2` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/exifinterface#1.4.2
- **Support fragment** — `androidx.fragment:fragment:1.5.4` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/fragment#1.5.4
- **Fragment Kotlin Extensions** — `androidx.fragment:fragment-ktx:1.3.6` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/fragment#1.3.6
- **Glance** — `androidx.glance:glance:1.2.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/glance#1.2.0
- **Glance For App Widgets** — `androidx.glance:glance-appwidget:1.2.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/glance#1.2.0
- **Glance AppWidget Protos** — `androidx.glance:glance-appwidget-proto:1.2.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/glance#1.2.0
- **Android Graphics Path** — `androidx.graphics:graphics-path:1.1.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/graphics#1.1.0
- **Graphics Shapes** — `androidx.graphics:graphics-shapes:1.1.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/graphics#1.1.0
- **Support Interpolators** — `androidx.interpolator:interpolator:1.0.0` — The Android Open Source Project — http://developer.android.com/tools/extras/support-library.html
- **Support core utils** — `androidx.legacy:legacy-support-core-utils:1.0.0` — The Android Open Source Project — http://developer.android.com/tools/extras/support-library.html
- **Lifecycle-Common** — `androidx.lifecycle:lifecycle-common:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle-Common for Java 8** — `androidx.lifecycle:lifecycle-common-java8:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle LiveData** — `androidx.lifecycle:lifecycle-livedata:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle LiveData Core** — `androidx.lifecycle:lifecycle-livedata-core:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **LiveData Core Kotlin Extensions** — `androidx.lifecycle:lifecycle-livedata-core-ktx:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **LiveData Kotlin Extensions** — `androidx.lifecycle:lifecycle-livedata-ktx:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle Process** — `androidx.lifecycle:lifecycle-process:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle Runtime** — `androidx.lifecycle:lifecycle-runtime:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle Runtime Compose** — `androidx.lifecycle:lifecycle-runtime-compose:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle Kotlin Extensions** — `androidx.lifecycle:lifecycle-runtime-ktx:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle Service** — `androidx.lifecycle:lifecycle-service:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle ViewModel** — `androidx.lifecycle:lifecycle-viewmodel:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle ViewModel Compose** — `androidx.lifecycle:lifecycle-viewmodel-compose:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle ViewModel Kotlin Extensions** — `androidx.lifecycle:lifecycle-viewmodel-ktx:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Androidx Lifecycle Navigation3 ViewModel** — `androidx.lifecycle:lifecycle-viewmodel-navigation3:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Lifecycle ViewModel with SavedState** — `androidx.lifecycle:lifecycle-viewmodel-savedstate:2.11.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/lifecycle#2.11.1
- **Support loader** — `androidx.loader:loader:1.0.0` — The Android Open Source Project — http://developer.android.com/tools/extras/support-library.html
- **Support Local Broadcast Manager** — `androidx.localbroadcastmanager:localbroadcastmanager:1.0.0` — The Android Open Source Project — http://developer.android.com/tools/extras/support-library.html
- **Media** — `androidx.media:media:1.7.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/media#1.7.0
- **MediaRouter** — `androidx.mediarouter:mediarouter:1.7.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/mediarouter#1.7.0
- **Androidx Navigation 3 Runtime** — `androidx.navigation3:navigation3-runtime:1.2.2` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/navigation3#1.2.2
- **Androidx Navigation 3 UI** — `androidx.navigation3:navigation3-ui:1.2.2` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/navigation3#1.2.2
- **Navigation Event** — `androidx.navigationevent:navigationevent:1.2.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/navigationevent#1.2.0
- **NavigationEvent Compose** — `androidx.navigationevent:navigationevent-compose:1.2.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/navigationevent#1.2.0
- **Paging-Common** — `androidx.paging:paging-common:3.5.2` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/paging#3.5.2
- **Paging-Common Kotlin Extensions** — `androidx.paging:paging-common-ktx:3.5.2` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/paging#3.5.2
- **Paging-Compose** — `androidx.paging:paging-compose:3.5.2` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/paging#3.5.2
- **Paging-Runtime** — `androidx.paging:paging-runtime:3.5.2` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/paging#3.5.2
- **Support Palette v7** — `androidx.palette:palette:1.0.0` — The Android Open Source Project — http://developer.android.com/tools/extras/support-library.html
- **Palette Kotlin Extensions** — `androidx.palette:palette-ktx:1.0.0` — The Android Open Source Project — http://developer.android.com/tools/extras/support-library.html
- **AndroidX Preference** — `androidx.preference:preference:1.2.1` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/preference#1.2.1
- **Android Preferences KTX** — `androidx.preference:preference-ktx:1.2.1` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/preference#1.2.1
- **Support Print** — `androidx.print:print:1.0.0` — The Android Open Source Project — http://developer.android.com/tools/extras/support-library.html
- **Profile Installer** — `androidx.profileinstaller:profileinstaller:1.4.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/profileinstaller#1.4.1
- **RecyclerView** — `androidx.recyclerview:recyclerview:1.4.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/recyclerview#1.4.0
- **Android Resource Inspection - Annotations** — `androidx.resourceinspection:resourceinspection-annotation:1.0.1` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/resourceinspection#1.0.1
- **Room-Common** — `androidx.room:room-common:2.7.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/room#2.7.0
- **Room-Runtime** — `androidx.room:room-runtime:2.7.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/room#2.7.0
- **Saved State** — `androidx.savedstate:savedstate:1.5.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/savedstate#1.5.0
- **Saved State Compose** — `androidx.savedstate:savedstate-compose:1.5.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/savedstate#1.5.0
- **SavedState Kotlin Extensions** — `androidx.savedstate:savedstate-ktx:1.5.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/savedstate#1.5.0
- **Support Sliding Pane Layout** — `androidx.slidingpanelayout:slidingpanelayout:1.2.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/slidingpanelayout#1.2.0
- **SQLite** — `androidx.sqlite:sqlite:2.7.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/sqlite#2.7.1
- **SQLite Bundled Integration** — `androidx.sqlite:sqlite-bundled:2.7.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/sqlite#2.7.1
- **SQLite Framework Integration** — `androidx.sqlite:sqlite-framework:2.7.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/sqlite#2.7.1
- **Startup Runtime** — `androidx.startup:startup-runtime:1.2.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/startup#1.2.0
- **Android Tracing** — `androidx.tracing:tracing:1.2.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/tracing#1.2.0
- **Android Tracing Runtime Kotlin Extensions** — `androidx.tracing:tracing-ktx:1.2.0` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/tracing#1.2.0
- **Transition** — `androidx.transition:transition:1.5.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/transition#1.5.0
- **VectorDrawable** — `androidx.vectordrawable:vectordrawable:1.2.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/vectordrawable#1.2.0
- **AnimatedVectorDrawable** — `androidx.vectordrawable:vectordrawable-animated:1.2.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/vectordrawable#1.2.0
- **VersionedParcelable** — `androidx.versionedparcelable:versionedparcelable:1.1.1` — The Android Open Source Project — http://developer.android.com/tools/extras/support-library.html
- **ViewPager2** — `androidx.viewpager2:viewpager2:1.1.0-beta02` — The Android Open Source Project — https://developer.android.com/jetpack/androidx/releases/viewpager2#1.1.0-beta02
- **ViewPager** — `androidx.viewpager:viewpager:1.1.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/viewpager#1.1.0
- **WebGPU** — `androidx.webgpu:webgpu:1.0.0-alpha06` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/webgpu#1.0.0-alpha06
- **Webkit** — `androidx.webkit:webkit:1.18.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/webkit#1.18.0
- **WindowManager** — `androidx.window:window:1.5.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/window#1.5.1
- **WindowManager Core** — `androidx.window:window-core:1.5.1` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/window#1.5.1
- **WorkManager Runtime** — `androidx.work:work-runtime:2.12.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/work#2.12.0
- **WorkManager Kotlin Extensions** — `androidx.work:work-runtime-ktx:2.12.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/work#2.12.0
- **SQLDelight AndroidX Paging3 Multiplatform Extension** — `app.cash.sqldelight:androidx-paging3-extensions:2.4.1` — Square, Inc. — https://github.com/sqldelight/sqldelight/
- **SQLDelight Async Driver Extensions** — `app.cash.sqldelight:async-extensions:2.4.1` — Square, Inc. — https://github.com/sqldelight/sqldelight/
- **SQLDelight Coroutines Extensions** — `app.cash.sqldelight:coroutines-extensions:2.4.1` — Square, Inc. — https://github.com/sqldelight/sqldelight/
- **SQLDelight Multiplatform Runtime (Experimental)** — `app.cash.sqldelight:runtime:2.4.1` — Square, Inc. — https://github.com/sqldelight/sqldelight/
- **GridLayout for Compose** — `com.cheonjaeung.compose.grid:grid:2.9.0` — Jaeung Cheon — https://github.com/cheonjaeung/gridlayout-compose
- **Jackson-core** — `com.fasterxml.jackson.core:jackson-core:2.9.6` — Paul Brown, Christopher Currie, Tatu Saloranta (FasterXML) — https://github.com/FasterXML/jackson-core
- **com.github.chrisbanes:PhotoView** — `com.github.chrisbanes:PhotoView:2.3.0`
- **Natural order comparator for Java** — `com.github.gpanther:java-nat-sort:natural-comparator-1.1` — Grey Panther — https://github.com/gpanther/java-nat-sort
- **UniFile** — `com.github.mihon:unifile:08f224c8f9` (Mihon Open Source Project) — https://github.com/mihon/unifile
- **mihonapp/subsampling-scale-image-view** — `com.github.mihonapp:subsampling-scale-image-view:72a0537151` — Mihon Open Source Project — https://github.com/mihonapp/subsampling-scale-image-view
- **colorpicker-compose** — `com.github.skydoves:colorpicker-compose:1.0.7` — Jaewoong Eum — https://github.com/skydoves/colorpicker-compose/
- **tachiyomiorg/DirectionalViewPager** — `com.github.tachiyomiorg:DirectionalViewPager:1.0.0` — Tachiyomi — https://github.com/tachiyomiorg/DirectionalViewPager
- **QuickJS for Android** — `com.github.zhanghai.quickjs-java:quickjs-android:547f5b1597` — CashApp — https://github.com/cashapp/quickjs-java/
- **Accompanist Drawable Painter library** — `com.google.accompanist:accompanist-drawablepainter:0.37.3` — Google — https://github.com/google/accompanist/
- **transport-api** — `com.google.android.datatransport:transport-api:3.0.0`
- **transport-backend-cct** — `com.google.android.datatransport:transport-backend-cct:3.1.3`
- **transport-runtime** — `com.google.android.datatransport:transport-runtime:3.1.3`
- **Material Components for Android** — `com.google.android.material:material:1.14.0` — The Android Open Source Project — https://github.com/material-components/material-components-android
- **Google APIs Client Library for Java** — `com.google.api-client:google-api-client:1.25.0` (Google) — https://github.com/google/google-api-java-client/google-api-client
- **Drive API v3-rev197-1.25.0** — `com.google.apis:google-api-services-drive:v3-rev197-1.25.0` (Google) — http://nexus.sonatype.org/oss-repository-hosting.html/google-api-services-drive
- **FindBugs-jsr305** — `com.google.code.findbugs:jsr305:3.0.2` — http://findbugs.sourceforge.net/
- **Gson** — `com.google.code.gson:gson:2.9.0` — https://github.com/google/gson/gson
- **error-prone annotations** — `com.google.errorprone:error_prone_annotations:2.18.0` — Eddie Aftandilian (Google LLC) — https://errorprone.info/error_prone_annotations
- **firebase-encoders** — `com.google.firebase:firebase-encoders:17.0.0`
- **firebase-encoders-json** — `com.google.firebase:firebase-encoders-json:18.0.0`
- **firebase-encoders-proto** — `com.google.firebase:firebase-encoders-proto:16.0.0`
- **Guava InternalFutureFailureAccess and InternalFutures** — `com.google.guava:failureaccess:1.0.1` — Kevin Bourrillion — https://github.com/google/guava/failureaccess
- **Guava: Google Core Libraries for Java** — `com.google.guava:guava:32.0.0-jre` — Kevin Bourrillion — https://github.com/google/guava
- **Guava ListenableFuture only** — `com.google.guava:listenablefuture:9999.0-empty-to-avoid-conflict-with-guava` — Kevin Bourrillion — https://github.com/google/guava/listenablefuture
- **Google HTTP Client Library for Java** — `com.google.http-client:google-http-client:1.42.0` — Jeff Ching (Google) — https://github.com/googleapis/google-http-java-client/google-http-client
- **GSON extensions to the Google HTTP Client Library for Java.** — `com.google.http-client:google-http-client-gson:1.42.0` — Jeff Ching (Google) — https://github.com/googleapis/google-http-java-client/google-http-client-gson
- **Jackson 2 extensions to the Google HTTP Client Library for Java.** — `com.google.http-client:google-http-client-jackson2:1.25.0` (Google) — https://github.com/google/google-http-java-client/google-http-client-jackson2
- **J2ObjC Annotations** — `com.google.j2objc:j2objc-annotations:2.8` — https://github.com/google/j2objc/
- **Google OAuth Client Library for Java** — `com.google.oauth-client:google-oauth-client:1.34.1` — Jeff Ching (Google) — https://github.com/googleapis/google-oauth-java-client/google-oauth-client
- **Compose Richtext Commonmark** — `com.halilibo.compose-richtext:richtext-commonmark:0.20.0` — Halil Ozercan — https://github.com/halilozercan/compose-richtext
- **Compose Richtext UI** — `com.halilibo.compose-richtext:richtext-ui:0.20.0` — Halil Ozercan — https://github.com/halilozercan/compose-richtext
- **Compose Richtext UI Material3** — `com.halilibo.compose-richtext:richtext-ui-material3:0.20.0` — Halil Ozercan — https://github.com/halilozercan/compose-richtext
- **AboutLibraries Compose UI Library** — `com.mikepenz:aboutlibraries-compose-core:15.3.0` — Mike Penz — https://github.com/mikepenz/AboutLibraries
- **AboutLibraries Compose Material 3 Library** — `com.mikepenz:aboutlibraries-compose-m3:15.3.0` — Mike Penz — https://github.com/mikepenz/AboutLibraries
- **AboutLibraries Core Library** — `com.mikepenz:aboutlibraries-core:15.3.0` — Mike Penz — https://github.com/mikepenz/AboutLibraries
- **Multiplatform Markdown Renderer** — `com.mikepenz:multiplatform-markdown-renderer:0.46.0` — Mike Penz — https://github.com/mikepenz/multiplatform-markdown-renderer
- **Multiplatform Markdown Renderer - Coil 3** — `com.mikepenz:multiplatform-markdown-renderer-coil3:0.46.0` — Mike Penz — https://github.com/mikepenz/multiplatform-markdown-renderer
- **Ksoup** — `com.mohamedrejeb.ksoup:ksoup-entities:0.6.0` — Mohamed Rejeb — https://github.com/MohamedRejeb/Ksoup
- **Ksoup** — `com.mohamedrejeb.ksoup:ksoup-html:0.6.0` — Mohamed Rejeb — https://github.com/MohamedRejeb/Ksoup
- **Compose Rich Editor** — `com.mohamedrejeb.richeditor:richeditor-compose:1.2.1` — Mohamed Rejeb — https://github.com/MohamedRejeb/Compose-Rich-Editor
- **Curtains** — `com.squareup.curtains:curtains:1.2.4` — Square, Inc. — https://github.com/square/curtains/
- **LeakCanary Android Utils** — `com.squareup.leakcanary:leakcanary-android-utils:2.14` — Square, Inc. — https://github.com/square/leakcanary/
- **Auto installer for plumber-android-core** — `com.squareup.leakcanary:plumber-android:2.14` — Square, Inc. — https://github.com/square/leakcanary/
- **Use Plumber Android to fix known leaks in the Android Framework and other Google Android libraries.** — `com.squareup.leakcanary:plumber-android-core:2.14` — Square, Inc. — https://github.com/square/leakcanary/
- **Shark Log** — `com.squareup.leakcanary:shark-log:2.14` — Square, Inc. — https://github.com/square/leakcanary/
- **Logcat** — `com.squareup.logcat:logcat:0.4` — Square, Inc. — https://github.com/square/logcat/
- **logging-interceptor** — `com.squareup.okhttp3:logging-interceptor:5.5.1` — Square, Inc. — https://lysine.dev/okhttp/
- **okhttp** — `com.squareup.okhttp3:okhttp:5.5.1` — Square, Inc. — https://lysine.dev/okhttp/
- **okhttp-brotli** — `com.squareup.okhttp3:okhttp-brotli:5.5.1` — Square, Inc. — https://lysine.dev/okhttp/
- **okhttp-dnsoverhttps** — `com.squareup.okhttp3:okhttp-dnsoverhttps:5.5.1` — Square, Inc. — https://lysine.dev/okhttp/
- **okhttp-zstd** — `com.squareup.okhttp3:okhttp-zstd:5.5.1` — Square, Inc. — https://lysine.dev/okhttp/
- **okio** — `com.squareup.okio:okio:3.18.2` — Square, Inc. — https://github.com/lysine-dev/okio/
- **zstd-kmp** — `com.squareup.zstd:zstd-kmp:0.4.0` — Square, Inc. — https://github.com/square/okio-zstd/
- **zstd-kmp-okio** — `com.squareup.zstd:zstd-kmp-okio:0.4.0` — Square, Inc. — https://github.com/square/okio-zstd/
- **Apache Commons Codec** — `commons-codec:commons-codec:1.11` — Tim OBrien, Gary Gregory, Julius Davies, David Graham, Henri Yandell, Scott Sanders, Daniel Rall, Rodney Waldhoff, Jon S. Stevens, Thomas Neidhart (The Apache Software Foundation) — http://commons.apache.org/proper/commons-codec/
- **Apache Commons Logging** — `commons-logging:commons-logging:1.2` — Juozas Baliuka, Costin Manolache, Dennis Lundberg, Brian Stansberry, Robert Burrell Donkin, Scott Sanders, Thomas Neidhart, Richard Sitze, Craig McClanahan, Morgan Delagrange, Peter Donald, Simon Kitching, Rodney Waldhoff (The Apache Software Foundation) — http://commons.apache.org/proper/commons-logging/
- **Insetter** — `dev.chrisbanes.insetter:insetter:0.6.1` — Chris Banes — https://github.com/chrisbanes/insetter/
- **Poko Annotations** — `dev.drewhamilton.poko:poko-annotations:0.23.1` — Drew Hamilton — https://github.com/drewhamilton/Poko
- **MOKO graphics** — `dev.icerock.moko:graphics:0.10.0` — Aleksey Mikhailov, Nagy Robert — https://github.com/icerockdev/moko-graphics
- **MOKO resources** — `dev.icerock.moko:resources:0.26.4` — Nagy Robert, Vladislav Areshkin, Aleksey Mikhailov, Andrey Tchernov, Balázs Varga — https://github.com/icerockdev/moko-resources
- **Metrox ViewModel** — `dev.zacsweers.metro:metrox-viewmodel:1.6.0` — Zac Sweers — https://github.com/ZacSweers/metro/
- **Metrox ViewModel Compose** — `dev.zacsweers.metro:metrox-viewmodel-compose:1.6.0` — Zac Sweers — https://github.com/ZacSweers/metro/
- **Metro Runtime** — `dev.zacsweers.metro:runtime:1.6.0` — Zac Sweers — https://github.com/ZacSweers/metro/
- **coil** — `io.coil-kt.coil3:coil:3.6.3` — Coil Contributors — https://github.com/coil-kt/coil
- **coil-compose** — `io.coil-kt.coil3:coil-compose:3.6.3` — Coil Contributors — https://github.com/coil-kt/coil
- **coil-compose-core** — `io.coil-kt.coil3:coil-compose-core:3.6.3` — Coil Contributors — https://github.com/coil-kt/coil
- **coil-core** — `io.coil-kt.coil3:coil-core:3.6.3` — Coil Contributors — https://github.com/coil-kt/coil
- **coil-gif** — `io.coil-kt.coil3:coil-gif:3.6.3` — Coil Contributors — https://github.com/coil-kt/coil
- **coil-network-core** — `io.coil-kt.coil3:coil-network-core:3.6.3` — Coil Contributors — https://github.com/coil-kt/coil
- **coil-network-okhttp** — `io.coil-kt.coil3:coil-network-okhttp:3.6.3` — Coil Contributors — https://github.com/coil-kt/coil
- **coil** — `io.coil-kt:coil:2.4.0` — Coil Contributors — https://github.com/coil-kt/coil
- **coil-base** — `io.coil-kt:coil-base:2.4.0` — Coil Contributors — https://github.com/coil-kt/coil
- **coil-compose** — `io.coil-kt:coil-compose:2.4.0` — Coil Contributors — https://github.com/coil-kt/coil
- **coil-compose-base** — `io.coil-kt:coil-compose-base:2.4.0` — Coil Contributors — https://github.com/coil-kt/coil
- **seeker** — `io.github.2307vivek:seeker:1.2.2` — Vivek Singh — https://github.com/2307vivek/Seeker
- **Material Motion Compose Core** — `io.github.fornewid:material-motion-compose-core:2.0.1` — Sungyong An — https://github.com/fornewid/material-motion-compose/
- **Compose WebView** — `io.github.kevinnzou:compose-webview:0.33.6` — Kevin Zou — https://github.com/KevinnZou/compose-webview
- **core** — `io.github.pdvrieze.xmlutil:core:1.0.2` — Paul de Vrieze — https://github.com/pdvrieze/xmlutil
- **core-android** — `io.github.pdvrieze.xmlutil:core-android:1.0.2` — Paul de Vrieze — https://github.com/pdvrieze/xmlutil
- **serialization** — `io.github.pdvrieze.xmlutil:serialization:1.0.2` — Paul de Vrieze — https://github.com/pdvrieze/xmlutil
- **True Type Parser Ligtht** — `io.github.yubyf:truetypeparser-light:2.1.4` — Alex Liu — https://github.com/Yubyf/TrueTypeParser-Light
- **io.grpc:grpc-context** — `io.grpc:grpc-context:1.27.2` — gRPC Contributors — https://github.com/grpc/grpc-java
- **OpenCensus** — `io.opencensus:opencensus-api:0.31.1` — OpenCensus Contributors — https://github.com/census-instrumentation/opencensus-java
- **OpenCensus** — `io.opencensus:opencensus-contrib-http-util:0.31.1` — OpenCensus Contributors — https://github.com/census-instrumentation/opencensus-java
- **rxjava** — `io.reactivex:rxjava:1.3.8` — Ben Christensen — https://github.com/ReactiveX/RxJava
- **javax.inject** — `javax.inject:javax.inject:1` — http://code.google.com/p/atinject/
- **swipe** — `me.saket.swipe:swipe:1.3.0` — Saket Narayan — https://github.com/saket/swipe
- **libarchive-android Library** — `me.zhanghai.android.libarchive:library:1.1.7` — Hai Zhang — https://github.com/zhanghai/libarchive-android
- **Zip4j** — `net.lingala.zip4j:zip4j:2.11.5` — Srikanth Reddy Lingala — https://github.com/srikanth-lingala/zip4j
- **Apache HttpClient** — `org.apache.httpcomponents:httpclient:4.5.13` — Oleg Kalnichevski, Karl Wright, Sebastian Bazley, Gary Gregory, Ortwin Glueck, Asankha C. Perera, Sean C. Sullivan, Sam Berlin, Jonathan Moore, William Speirs, Roland Weber, Ant Elder, Paul Fremantle, Erik Abele, Francois-Xavier Bonnet (The Apache Software Foundation) — http://hc.apache.org/httpcomponents-client
- **Apache HttpCore** — `org.apache.httpcomponents:httpcore:4.4.15` — Oleg Kalnichevski, Karl Wright, Sebastian Bazley, Gary Gregory, Ortwin Glueck, Asankha C. Perera, Sean C. Sullivan, Sam Berlin, Jonathan Moore, William Speirs, Roland Weber, Ant Elder, Paul Fremantle, Erik Abele, Francois-Xavier Bonnet (The Apache Software Foundation) — http://hc.apache.org/httpcomponents-core-ga
- **org.conscrypt:conscrypt-android** — `org.conscrypt:conscrypt-android:2.9.0` — Conscrypt Contributors — https://conscrypt.org/
- **Lifecycle-Common** — `org.jetbrains.androidx.lifecycle:lifecycle-common:2.11.0` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Lifecycle Runtime** — `org.jetbrains.androidx.lifecycle:lifecycle-runtime:2.11.0` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Lifecycle Runtime Compose** — `org.jetbrains.androidx.lifecycle:lifecycle-runtime-compose:2.11.0` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Lifecycle ViewModel** — `org.jetbrains.androidx.lifecycle:lifecycle-viewmodel:2.11.0` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Lifecycle ViewModel Compose** — `org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Lifecycle ViewModel with SavedState** — `org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-savedstate:2.11.0` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Saved State** — `org.jetbrains.androidx.savedstate:savedstate:1.3.6` — Compose Multiplatform Team — https://github.com/JetBrains/compose-jb
- **Saved State Compose** — `org.jetbrains.androidx.savedstate:savedstate-compose:1.3.6` — Compose Multiplatform Team — https://github.com/JetBrains/compose-jb
- **Compose Animation** — `org.jetbrains.compose.animation:animation:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose Animation Core** — `org.jetbrains.compose.animation:animation-core:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Annotation** — `org.jetbrains.compose.annotation-internal:annotation:1.8.0` — Compose Multiplatform Team — https://github.com/JetBrains/compose-jb
- **Compose Foundation** — `org.jetbrains.compose.foundation:foundation:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose Layouts** — `org.jetbrains.compose.foundation:foundation-layout:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose Material3 Components** — `org.jetbrains.compose.material3:material3:1.12.0-alpha03` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose Material Components** — `org.jetbrains.compose.material:material:1.12.0` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose Material Ripple** — `org.jetbrains.compose.material:material-ripple:1.12.0` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose Runtime** — `org.jetbrains.compose.runtime:runtime:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose Saveable** — `org.jetbrains.compose.runtime:runtime-saveable:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose UI** — `org.jetbrains.compose.ui:ui:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose Geometry** — `org.jetbrains.compose.ui:ui-geometry:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose Graphics** — `org.jetbrains.compose.ui:ui-graphics:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose UI Text** — `org.jetbrains.compose.ui:ui-text:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose UI Preview Tooling** — `org.jetbrains.compose.ui:ui-tooling-preview:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose Unit** — `org.jetbrains.compose.ui:ui-unit:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Compose Util** — `org.jetbrains.compose.ui:ui-util:1.12.1` — Compose Multiplatform Team — https://github.com/JetBrains/compose-multiplatform
- **Kotlin Libraries bill-of-materials** — `org.jetbrains.kotlin:kotlin-bom:1.8.22` — JetBrains Team — https://kotlinlang.org/
- **Kotlin Reflect** — `org.jetbrains.kotlin:kotlin-reflect:2.4.21` — Kotlin Team — https://kotlinlang.org/
- **Kotlin Stdlib** — `org.jetbrains.kotlin:kotlin-stdlib:2.4.21` — Kotlin Team — https://kotlinlang.org/
- **Kotlin Stdlib Common** — `org.jetbrains.kotlin:kotlin-stdlib-common:2.4.21` — Kotlin Team — https://kotlinlang.org/
- **Kotlin Stdlib Jdk7** — `org.jetbrains.kotlin:kotlin-stdlib-jdk7:1.9.0` — Kotlin Team — https://kotlinlang.org/
- **Kotlin Stdlib Jdk8** — `org.jetbrains.kotlin:kotlin-stdlib-jdk8:1.9.0` — Kotlin Team — https://kotlinlang.org/
- **atomicfu** — `org.jetbrains.kotlinx:atomicfu:0.33.0` — JetBrains Team — https://github.com/Kotlin/kotlinx.atomicfu
- **kotlinx-collections-immutable** — `org.jetbrains.kotlinx:kotlinx-collections-immutable:0.5.2` — JetBrains Team — https://github.com/Kotlin/kotlinx.collections.immutable
- **kotlinx-coroutines-android** — `org.jetbrains.kotlinx:kotlinx-coroutines-android:1.11.0` — JetBrains Team — https://github.com/Kotlin/kotlinx.coroutines
- **kotlinx-coroutines-bom** — `org.jetbrains.kotlinx:kotlinx-coroutines-bom:1.11.0` — JetBrains Team — https://github.com/Kotlin/kotlinx.coroutines
- **kotlinx-coroutines-core** — `org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0` — JetBrains Team — https://github.com/Kotlin/kotlinx.coroutines
- **kotlinx-coroutines-guava** — `org.jetbrains.kotlinx:kotlinx-coroutines-guava:1.11.0` — JetBrains Team — https://github.com/Kotlin/kotlinx.coroutines
- **kotlinx-datetime** — `org.jetbrains.kotlinx:kotlinx-datetime:0.8.0` — JetBrains Team — https://github.com/Kotlin/kotlinx-datetime
- **kotlinx-serialization-bom** — `org.jetbrains.kotlinx:kotlinx-serialization-bom:1.13.0` — JetBrains Team — https://github.com/Kotlin/kotlinx.serialization
- **kotlinx-serialization-core** — `org.jetbrains.kotlinx:kotlinx-serialization-core:1.13.0` — JetBrains Team — https://github.com/Kotlin/kotlinx.serialization
- **kotlinx-serialization-json** — `org.jetbrains.kotlinx:kotlinx-serialization-json:1.13.0` — JetBrains Team — https://github.com/Kotlin/kotlinx.serialization
- **kotlinx-serialization-json-okio** — `org.jetbrains.kotlinx:kotlinx-serialization-json-okio:1.13.0` — JetBrains Team — https://github.com/Kotlin/kotlinx.serialization
- **kotlinx-serialization-protobuf** — `org.jetbrains.kotlinx:kotlinx-serialization-protobuf:1.13.0` — JetBrains Team — https://github.com/Kotlin/kotlinx.serialization
- **JetBrains Java Annotations** — `org.jetbrains:annotations:23.0.0` — JetBrains Team — https://github.com/JetBrains/java-annotations
- **markdown** — `org.jetbrains:markdown:0.7.17` — Valentin Fondaratov — https://github.com/JetBrains/markdown
- **JSpecify annotations** — `org.jspecify:jspecify:1.0.0` — Kevin Bourrillion — http://jspecify.org/
- **Reorderable** — `sh.calvin.reorderable:reorderable:3.1.0` — Calvin Liang — https://github.com/Calvin-LL/Reorderable

### BSD-2-Clause (4)

- **commonmark-java core** — `org.commonmark:commonmark:0.21.0` — Robin Stocker — https://github.com/commonmark/commonmark-java/commonmark
- **commonmark-java extension for autolinking** — `org.commonmark:commonmark-ext-autolink:0.21.0` — Robin Stocker — https://github.com/commonmark/commonmark-java/commonmark-ext-autolink
- **commonmark-java extension for strikethrough** — `org.commonmark:commonmark-ext-gfm-strikethrough:0.21.0` — Robin Stocker — https://github.com/commonmark/commonmark-java/commonmark-ext-gfm-strikethrough
- **commonmark-java extension for tables** — `org.commonmark:commonmark-ext-gfm-tables:0.21.0` — Robin Stocker — https://github.com/commonmark/commonmark-java/commonmark-ext-gfm-tables

### BSD-3-Clause (5)

- **Glance AppWidget External Protobuf** — `androidx.glance:glance-appwidget-external-protobuf:1.2.0` — The Android Open Source Project (The Android Open Source Project) — https://developer.android.com/jetpack/androidx/releases/glance#1.2.0
- **smart-exception-common** — `com.arthenica:smart-exception-common:0.2.1` — Taner Sener — https://github.com/tanersener/smart-exception
- **smart-exception-java** — `com.arthenica:smart-exception-java:0.2.1` — Taner Sener — https://github.com/tanersener/smart-exception
- **RE2/J** — `com.google.re2j:re2j:1.8` — The RE2/J Contributors — http://github.com/google/re2j
- **NanoHttpd-Core** — `org.nanohttpd:nanohttpd:2.3.1` — Richard van Nieuwenhoven, Paul Hawke, Jarno Elonen (nanohttpd) — http://www.nanohttpd.org/nanohttpd

### GPL-3.0 (2)

- **Diegopyl1209/torrentserver-aniyomi** — `com.github.Diegopyl1209:torrentserver-aniyomi:c18f58e51b` — Diego Peña y Lillo — https://github.com/Diegopyl1209/torrentserver-aniyomi
- **TorrServer for android** — `io.github.secozzi:torrserver:0.1.1` — Secozzi — https://gitlab.com/Secozzi/torrserver/

### LGPL-3.0 (1)

- **FFmpegKitNext for Animetail** — `io.github.angelkrak:ffmpeg-kit-next:9.1.3` — AngelKrak, Taner Sener — https://github.com/AngelKrak/ffmpeg-kit-next

### MIT (25)

- **imagedecoder** — `ca.mpreg:imagedecoder:18` — w — https://github.com/mpreg-ca/imagedecoder
- **webgpuviewer** — `ca.mpreg:webgpuviewer:58` — w — https://github.com/mpreg-ca/webgpuviewer
- **String similarity and distance algorithms for Kotlin** — `com.aallam.similarity:string-similarity-kotlin:0.1.0` — Mouaad Aallam — https://github.com/aallam/string-similarity-kotlin
- **apollo-adapters-core** — `com.apollographql.adapters:apollo-adapters-core:0.8.0` — apollo-kotlin-adapters authors — https://github.com/apollographql/apollo-kotlin-adapters
- **apollo-annotations** — `com.apollographql.apollo:apollo-annotations:5.2.0` — Apollo — https://github.com/apollographql/apollo-kotlin/
- **apollo-api** — `com.apollographql.apollo:apollo-api:5.2.0` — Apollo — https://github.com/apollographql/apollo-kotlin/
- **apollo-mpp-utils** — `com.apollographql.apollo:apollo-mpp-utils:5.2.0` — Apollo — https://github.com/apollographql/apollo-kotlin/
- **apollo-runtime** — `com.apollographql.apollo:apollo-runtime:5.2.0` — Apollo — https://github.com/apollographql/apollo-kotlin/
- **UUID** — `com.benasher44:uuid:0.8.4` — Ben Asher — https://github.com/benasher44/uuid/
- **SqlDelight AndroidX Driver** — `com.eygraber:sqldelight-androidx-driver:0.2.2` — Eliezer Graber — https://github.com/eygraber/sqldelight-androidx-driver/
- **Colormath** — `com.github.ajalt.colormath:colormath:3.6.1` — AJ Alt — https://github.com/ajalt/colormath/
- **MaterialKolor** — `com.materialkolor:material-color-utilities:5.0.1` — Jordon de Hoog — https://github.com/jordond/materialkolor
- **MaterialKolor** — `com.materialkolor:material-kolor:5.0.1` — Jordon de Hoog — https://github.com/jordond/materialkolor
- **Shizuku API - aidl** — `dev.rikka.shizuku:aidl:13.1.5` — Rikka — https://github.com/RikkaApps/Shizuku-API
- **Shizuku API - API** — `dev.rikka.shizuku:api:13.1.5` — Rikka — https://github.com/RikkaApps/Shizuku-API
- **Shizuku API - provider** — `dev.rikka.shizuku:provider:13.1.5` — Rikka — https://github.com/RikkaApps/Shizuku-API
- **Shizuku API - shared** — `dev.rikka.shizuku:shared:13.1.5` — Rikka — https://github.com/RikkaApps/Shizuku-API
- **mpv Android library** — `io.github.angelkrak:mpv-android-lib:0.2.1` — Secozzi, AngelKrak — https://github.com/AngelKrak/mpv-android
- **org.brotli:dec** — `org.brotli:dec:0.1.2` —  — http://brotli.org/dec
- **Checker Qual** — `org.checkerframework:checker-qual:3.33.0` — Michael Ernst, Suzanne Millstein — https://checkerframework.org/
- **jsoup Java HTML Parser** — `org.jsoup:jsoup:1.24.1` — Jonathan Hedley (Jonathan Hedley) — https://jsoup.org/
- **autolink-java** — `org.nibor.autolink:autolink:0.10.0` — Robin Stocker — https://github.com/robinst/autolink-java
- **SLF4J API Module** — `org.slf4j:slf4j-api:1.7.36` — Ceki Gulcu (QOS.ch) — http://www.slf4j.org
- **Injekt for Kotlin** — `uy.kohesive.injekt:injekt-api:1.16.1` — Jayson Minard — https://github.com/kohesive/injekt
- **Injekt for Kotlin** — `uy.kohesive.injekt:injekt-core:1.16.1` — Jayson Minard — https://github.com/kohesive/injekt

### UnRAR License (1)

- **Java Unrar** — `com.github.junrar:junrar:7.5.5` — Gauthier Roebroeck — https://github.com/junrar/junrar


## 3. Full license texts

### Apache License 2.0

```text
                                 Apache License
                           Version 2.0, January 2004
                        http://www.apache.org/licenses/

   TERMS AND CONDITIONS FOR USE, REPRODUCTION, AND DISTRIBUTION

   1. Definitions.

      "License" shall mean the terms and conditions for use, reproduction,
      and distribution as defined by Sections 1 through 9 of this document.

      "Licensor" shall mean the copyright owner or entity authorized by
      the copyright owner that is granting the License.

      "Legal Entity" shall mean the union of the acting entity and all
      other entities that control, are controlled by, or are under common
      control with that entity. For the purposes of this definition,
      "control" means (i) the power, direct or indirect, to cause the
      direction or management of such entity, whether by contract or
      otherwise, or (ii) ownership of fifty percent (50%) or more of the
      outstanding shares, or (iii) beneficial ownership of such entity.

      "You" (or "Your") shall mean an individual or Legal Entity
      exercising permissions granted by this License.

      "Source" form shall mean the preferred form for making modifications,
      including but not limited to software source code, documentation
      source, and configuration files.

      "Object" form shall mean any form resulting from mechanical
      transformation or translation of a Source form, including but
      not limited to compiled object code, generated documentation,
      and conversions to other media types.

      "Work" shall mean the work of authorship, whether in Source or
      Object form, made available under the License, as indicated by a
      copyright notice that is included in or attached to the work
      (an example is provided in the Appendix below).

      "Derivative Works" shall mean any work, whether in Source or Object
      form, that is based on (or derived from) the Work and for which the
      editorial revisions, annotations, elaborations, or other modifications
      represent, as a whole, an original work of authorship. For the purposes
      of this License, Derivative Works shall not include works that remain
      separable from, or merely link (or bind by name) to the interfaces of,
      the Work and Derivative Works thereof.

      "Contribution" shall mean any work of authorship, including
      the original version of the Work and any modifications or additions
      to that Work or Derivative Works thereof, that is intentionally
      submitted to Licensor for inclusion in the Work by the copyright owner
      or by an individual or Legal Entity authorized to submit on behalf of
      the copyright owner. For the purposes of this definition, "submitted"
      means any form of electronic, verbal, or written communication sent
      to the Licensor or its representatives, including but not limited to
      communication on electronic mailing lists, source code control systems,
      and issue tracking systems that are managed by, or on behalf of, the
      Licensor for the purpose of discussing and improving the Work, but
      excluding communication that is conspicuously marked or otherwise
      designated in writing by the copyright owner as "Not a Contribution."

      "Contributor" shall mean Licensor and any individual or Legal Entity
      on behalf of whom a Contribution has been received by Licensor and
      subsequently incorporated within the Work.

   2. Grant of Copyright License. Subject to the terms and conditions of
      this License, each Contributor hereby grants to You a perpetual,
      worldwide, non-exclusive, no-charge, royalty-free, irrevocable
      copyright license to reproduce, prepare Derivative Works of,
      publicly display, publicly perform, sublicense, and distribute the
      Work and such Derivative Works in Source or Object form.

   3. Grant of Patent License. Subject to the terms and conditions of
      this License, each Contributor hereby grants to You a perpetual,
      worldwide, non-exclusive, no-charge, royalty-free, irrevocable
      (except as stated in this section) patent license to make, have made,
      use, offer to sell, sell, import, and otherwise transfer the Work,
      where such license applies only to those patent claims licensable
      by such Contributor that are necessarily infringed by their
      Contribution(s) alone or by combination of their Contribution(s)
      with the Work to which such Contribution(s) was submitted. If You
      institute patent litigation against any entity (including a
      cross-claim or counterclaim in a lawsuit) alleging that the Work
      or a Contribution incorporated within the Work constitutes direct
      or contributory patent infringement, then any patent licenses
      granted to You under this License for that Work shall terminate
      as of the date such litigation is filed.

   4. Redistribution. You may reproduce and distribute copies of the
      Work or Derivative Works thereof in any medium, with or without
      modifications, and in Source or Object form, provided that You
      meet the following conditions:

      (a) You must give any other recipients of the Work or
          Derivative Works a copy of this License; and

      (b) You must cause any modified files to carry prominent notices
          stating that You changed the files; and

      (c) You must retain, in the Source form of any Derivative Works
          that You distribute, all copyright, patent, trademark, and
          attribution notices from the Source form of the Work,
          excluding those notices that do not pertain to any part of
          the Derivative Works; and

      (d) If the Work includes a "NOTICE" text file as part of its
          distribution, then any Derivative Works that You distribute must
          include a readable copy of the attribution notices contained
          within such NOTICE file, excluding those notices that do not
          pertain to any part of the Derivative Works, in at least one
          of the following places: within a NOTICE text file distributed
          as part of the Derivative Works; within the Source form or
          documentation, if provided along with the Derivative Works; or,
          within a display generated by the Derivative Works, if and
          wherever such third-party notices normally appear. The contents
          of the NOTICE file are for informational purposes only and
          do not modify the License. You may add Your own attribution
          notices within Derivative Works that You distribute, alongside
          or as an addendum to the NOTICE text from the Work, provided
          that such additional attribution notices cannot be construed
          as modifying the License.

      You may add Your own copyright statement to Your modifications and
      may provide additional or different license terms and conditions
      for use, reproduction, or distribution of Your modifications, or
      for any such Derivative Works as a whole, provided Your use,
      reproduction, and distribution of the Work otherwise complies with
      the conditions stated in this License.

   5. Submission of Contributions. Unless You explicitly state otherwise,
      any Contribution intentionally submitted for inclusion in the Work
      by You to the Licensor shall be under the terms and conditions of
      this License, without any additional terms or conditions.
      Notwithstanding the above, nothing herein shall supersede or modify
      the terms of any separate license agreement you may have executed
      with Licensor regarding such Contributions.

   6. Trademarks. This License does not grant permission to use the trade
      names, trademarks, service marks, or product names of the Licensor,
      except as required for reasonable and customary use in describing the
      origin of the Work and reproducing the content of the NOTICE file.

   7. Disclaimer of Warranty. Unless required by applicable law or
      agreed to in writing, Licensor provides the Work (and each
      Contributor provides its Contributions) on an "AS IS" BASIS,
      WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or
      implied, including, without limitation, any warranties or conditions
      of TITLE, NON-INFRINGEMENT, MERCHANTABILITY, or FITNESS FOR A
      PARTICULAR PURPOSE. You are solely responsible for determining the
      appropriateness of using or redistributing the Work and assume any
      risks associated with Your exercise of permissions under this License.

   8. Limitation of Liability. In no event and under no legal theory,
      whether in tort (including negligence), contract, or otherwise,
      unless required by applicable law (such as deliberate and grossly
      negligent acts) or agreed to in writing, shall any Contributor be
      liable to You for damages, including any direct, indirect, special,
      incidental, or consequential damages of any character arising as a
      result of this License or out of the use or inability to use the
      Work (including but not limited to damages for loss of goodwill,
      work stoppage, computer failure or malfunction, or any and all
      other commercial damages or losses), even if such Contributor
      has been advised of the possibility of such damages.

   9. Accepting Warranty or Additional Liability. While redistributing
      the Work or Derivative Works thereof, You may choose to offer,
      and charge a fee for, acceptance of support, warranty, indemnity,
      or other liability obligations and/or rights consistent with this
      License. However, in accepting such obligations, You may act only
      on Your own behalf and on Your sole responsibility, not on behalf
      of any other Contributor, and only if You agree to indemnify,
      defend, and hold each Contributor harmless for any liability
      incurred by, or claims asserted against, such Contributor by reason
      of your accepting any such warranty or additional liability.

   END OF TERMS AND CONDITIONS```

### MIT License

```text
MIT License

Copyright (c) <year> <copyright holders>

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

Copyright notices for individual MIT components are retained in their source repositories and are
summarized by their authors in section 2. For example: mpv-android — Copyright (c) 2016 Ilya
Zhuravlev, Copyright (c) 2016 sfan5; aniskip-api — Copyright (c) 2021 Lexes Jan Mantiquilla.

### BSD 2-Clause License

```text
BSD 2-Clause License

Copyright (c) <year> <owner>

Redistribution and use in source and binary forms, with or without
modification, are permitted provided that the following conditions are met:

1. Redistributions of source code must retain the above copyright notice, this
   list of conditions and the following disclaimer.

2. Redistributions in binary form must reproduce the above copyright notice,
   this list of conditions and the following disclaimer in the documentation
   and/or other materials provided with the distribution.

THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE
FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
```

### BSD 3-Clause License

```text
BSD 3-Clause License

Copyright (c) <year> <owner>

Redistribution and use in source and binary forms, with or without
modification, are permitted provided that the following conditions are met:

1. Redistributions of source code must retain the above copyright notice, this
   list of conditions and the following disclaimer.

2. Redistributions in binary form must reproduce the above copyright notice,
   this list of conditions and the following disclaimer in the documentation
   and/or other materials provided with the distribution.

3. Neither the name of the copyright holder nor the names of its contributors
   may be used to endorse or promote products derived from this software
   without specific prior written permission.

THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDER OR CONTRIBUTORS BE LIABLE
FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
```

### GNU Lesser General Public License v3.0 (LGPL-3.0)

Applies to FFmpeg Kit Next (`io.github.angelkrak:ffmpeg-kit-next`).

```text
                   GNU LESSER GENERAL PUBLIC LICENSE
                       Version 3, 29 June 2007

 Copyright (C) 2007 Free Software Foundation, Inc. <https://fsf.org/>
 Everyone is permitted to copy and distribute verbatim copies
 of this license document, but changing it is not allowed.


  This version of the GNU Lesser General Public License incorporates
the terms and conditions of version 3 of the GNU General Public
License, supplemented by the additional permissions listed below.

  0. Additional Definitions.

  As used herein, "this License" refers to version 3 of the GNU Lesser
General Public License, and the "GNU GPL" refers to version 3 of the GNU
General Public License.

  "The Library" refers to a covered work governed by this License,
other than an Application or a Combined Work as defined below.

  An "Application" is any work that makes use of an interface provided
by the Library, but which is not otherwise based on the Library.
Defining a subclass of a class defined by the Library is deemed a mode
of using an interface provided by the Library.

  A "Combined Work" is a work produced by combining or linking an
Application with the Library.  The particular version of the Library
with which the Combined Work was made is also called the "Linked
Version".

  The "Minimal Corresponding Source" for a Combined Work means the
Corresponding Source for the Combined Work, excluding any source code
for portions of the Combined Work that, considered in isolation, are
based on the Application, and not on the Linked Version.

  The "Corresponding Application Code" for a Combined Work means the
object code and/or source code for the Application, including any data
and utility programs needed for reproducing the Combined Work from the
Application, but excluding the System Libraries of the Combined Work.

  1. Exception to Section 3 of the GNU GPL.

  You may convey a covered work under sections 3 and 4 of this License
without being bound by section 3 of the GNU GPL.

  2. Conveying Modified Versions.

  If you modify a copy of the Library, and, in your modifications, a
facility refers to a function or data to be supplied by an Application
that uses the facility (other than as an argument passed when the
facility is invoked), then you may convey a copy of the modified
version:

   a) under this License, provided that you make a good faith effort to
   ensure that, in the event an Application does not supply the
   function or data, the facility still operates, and performs
   whatever part of its purpose remains meaningful, or

   b) under the GNU GPL, with none of the additional permissions of
   this License applicable to that copy.

  3. Object Code Incorporating Material from Library Header Files.

  The object code form of an Application may incorporate material from
a header file that is part of the Library.  You may convey such object
code under terms of your choice, provided that, if the incorporated
material is not limited to numerical parameters, data structure
layouts and accessors, or small macros, inline functions and templates
(ten or fewer lines in length), you do both of the following:

   a) Give prominent notice with each copy of the object code that the
   Library is used in it and that the Library and its use are
   covered by this License.

   b) Accompany the object code with a copy of the GNU GPL and this license
   document.

  4. Combined Works.

  You may convey a Combined Work under terms of your choice that,
taken together, effectively do not restrict modification of the
portions of the Library contained in the Combined Work and reverse
engineering for debugging such modifications, if you also do each of
the following:

   a) Give prominent notice with each copy of the Combined Work that
   the Library is used in it and that the Library and its use are
   covered by this License.

   b) Accompany the Combined Work with a copy of the GNU GPL and this license
   document.

   c) For a Combined Work that displays copyright notices during
   execution, include the copyright notice for the Library among
   these notices, as well as a reference directing the user to the
   copies of the GNU GPL and this license document.

   d) Do one of the following:

       0) Convey the Minimal Corresponding Source under the terms of this
       License, and the Corresponding Application Code in a form
       suitable for, and under terms that permit, the user to
       recombine or relink the Application with a modified version of
       the Linked Version to produce a modified Combined Work, in the
       manner specified by section 6 of the GNU GPL for conveying
       Corresponding Source.

       1) Use a suitable shared library mechanism for linking with the
       Library.  A suitable mechanism is one that (a) uses at run time
       a copy of the Library already present on the user's computer
       system, and (b) will operate properly with a modified version
       of the Library that is interface-compatible with the Linked
       Version.

   e) Provide Installation Information, but only if you would otherwise
   be required to provide such information under section 6 of the
   GNU GPL, and only to the extent that such information is
   necessary to install and execute a modified version of the
   Combined Work produced by recombining or relinking the
   Application with a modified version of the Linked Version. (If
   you use option 4d0, the Installation Information must accompany
   the Minimal Corresponding Source and Corresponding Application
   Code. If you use option 4d1, you must provide the Installation
   Information in the manner specified by section 6 of the GNU GPL
   for conveying Corresponding Source.)

  5. Combined Libraries.

  You may place library facilities that are a work based on the
Library side by side in a single library together with other library
facilities that are not Applications and are not covered by this
License, and convey such a combined library under terms of your
choice, if you do both of the following:

   a) Accompany the combined library with a copy of the same work based
   on the Library, uncombined with any other library facilities,
   conveyed under the terms of this License.

   b) Give prominent notice with the combined library that part of it
   is a work based on the Library, and explaining where to find the
   accompanying uncombined form of the same work.

  6. Revised Versions of the GNU Lesser General Public License.

  The Free Software Foundation may publish revised and/or new versions
of the GNU Lesser General Public License from time to time. Such new
versions will be similar in spirit to the present version, but may
differ in detail to address new problems or concerns.

  Each version is given a distinguishing version number. If the
Library as you received it specifies that a certain numbered version
of the GNU Lesser General Public License "or any later version"
applies to it, you have the option of following the terms and
conditions either of that published version or of any later version
published by the Free Software Foundation. If the Library as you
received it does not specify a version number of the GNU Lesser
General Public License, you may choose any version of the GNU Lesser
General Public License ever published by the Free Software Foundation.

  If the Library as you received it specifies that a proxy can decide
whether future versions of the GNU Lesser General Public License shall
apply, that proxy's public statement of acceptance of any version is
permanent authorization for you to choose that version for the
Library.
```

### GNU General Public License v3.0 (GPL-3.0)

Applies to TorrServer artifacts (`io.github.secozzi:torrserver` and
`com.github.Diegopyl1209:torrentserver-aniyomi`).

```text
                    GNU GENERAL PUBLIC LICENSE
                       Version 3, 29 June 2007

 Copyright (C) 2007 Free Software Foundation, Inc. <https://fsf.org/>
 Everyone is permitted to copy and distribute verbatim copies
 of this license document, but changing it is not allowed.

                            Preamble

  The GNU General Public License is a free, copyleft license for
software and other kinds of works.

  The licenses for most software and other practical works are designed
to take away your freedom to share and change the works.  By contrast,
the GNU General Public License is intended to guarantee your freedom to
share and change all versions of a program--to make sure it remains free
software for all its users.  We, the Free Software Foundation, use the
GNU General Public License for most of our software; it applies also to
any other work released this way by its authors.  You can apply it to
your programs, too.

  When we speak of free software, we are referring to freedom, not
price.  Our General Public Licenses are designed to make sure that you
have the freedom to distribute copies of free software (and charge for
them if you wish), that you receive source code or can get it if you
want it, that you can change the software or use pieces of it in new
free programs, and that you know you can do these things.

  To protect your rights, we need to prevent others from denying you
these rights or asking you to surrender the rights.  Therefore, you have
certain responsibilities if you distribute copies of the software, or if
you modify it: responsibilities to respect the freedom of others.

  For example, if you distribute copies of such a program, whether
gratis or for a fee, you must pass on to the recipients the same
freedoms that you received.  You must make sure that they, too, receive
or can get the source code.  And you must show them these terms so they
know their rights.

  Developers that use the GNU GPL protect your rights with two steps:
(1) assert copyright on the software, and (2) offer you this License
giving you legal permission to copy, distribute and/or modify it.

  For the developers' and authors' protection, the GPL clearly explains
that there is no warranty for this free software.  For both users' and
authors' sake, the GPL requires that modified versions be marked as
changed, so that their problems will not be attributed erroneously to
authors of previous versions.

  Some devices are designed to deny users access to install or run
modified versions of the software inside them, although the manufacturer
can do so.  This is fundamentally incompatible with the aim of
protecting users' freedom to change the software.  The systematic
pattern of such abuse occurs in the area of products for individuals to
use, which is precisely where it is most unacceptable.  Therefore, we
have designed this version of the GPL to prohibit the practice for those
products.  If such problems arise substantially in other domains, we
stand ready to extend this provision to those domains in future versions
of the GPL, as needed to protect the freedom of users.

  Finally, every program is threatened constantly by software patents.
States should not allow patents to restrict development and use of
software on general-purpose computers, but in those that do, we wish to
avoid the special danger that patents applied to a free program could
make it effectively proprietary.  To prevent this, the GPL assures that
patents cannot be used to render the program non-free.

  The precise terms and conditions for copying, distribution and
modification follow.

                       TERMS AND CONDITIONS

  0. Definitions.

  "This License" refers to version 3 of the GNU General Public License.

  "Copyright" also means copyright-like laws that apply to other kinds of
works, such as semiconductor masks.

  "The Program" refers to any copyrightable work licensed under this
License.  Each licensee is addressed as "you".  "Licensees" and
"recipients" may be individuals or organizations.

  To "modify" a work means to copy from or adapt all or part of the work
in a fashion requiring copyright permission, other than the making of an
exact copy.  The resulting work is called a "modified version" of the
earlier work or a work "based on" the earlier work.

  A "covered work" means either the unmodified Program or a work based
on the Program.

  To "propagate" a work means to do anything with it that, without
permission, would make you directly or secondarily liable for
infringement under applicable copyright law, except executing it on a
computer or modifying a private copy.  Propagation includes copying,
distribution (with or without modification), making available to the
public, and in some countries other activities as well.

  To "convey" a work means any kind of propagation that enables other
parties to make or receive copies.  Mere interaction with a user through
a computer network, with no transfer of a copy, is not conveying.

  An interactive user interface displays "Appropriate Legal Notices"
to the extent that it includes a convenient and prominently visible
feature that (1) displays an appropriate copyright notice, and (2)
tells the user that there is no warranty for the work (except to the
extent that warranties are provided), that licensees may convey the
work under this License, and how to view a copy of this License.  If
the interface presents a list of user commands or options, such as a
menu, a prominent item in the list meets this criterion.

  1. Source Code.

  The "source code" for a work means the preferred form of the work
for making modifications to it.  "Object code" means any non-source
form of a work.

  A "Standard Interface" means an interface that either is an official
standard defined by a recognized standards body, or, in the case of
interfaces specified for a particular programming language, one that
is widely used among developers working in that language.

  The "System Libraries" of an executable work include anything, other
than the work as a whole, that (a) is included in the normal form of
packaging a Major Component, but which is not part of that Major
Component, and (b) serves only to enable use of the work with that
Major Component, or to implement a Standard Interface for which an
implementation is available to the public in source code form.  A
"Major Component", in this context, means a major essential component
(kernel, window system, and so on) of the specific operating system
(if any) on which the executable work runs, or a compiler used to
produce the work, or an object code interpreter used to run it.

  The "Corresponding Source" for a work in object code form means all
the source code needed to generate, install, and (for an executable
work) run the object code and to modify the work, including scripts to
control those activities.  However, it does not include the work's
System Libraries, or general-purpose tools or generally available free
programs which are used unmodified in performing those activities but
which are not part of the work.  For example, Corresponding Source
includes interface definition files associated with source files for
the work, and the source code for shared libraries and dynamically
linked subprograms that the work is specifically designed to require,
such as by intimate data communication or control flow between those
subprograms and other parts of the work.

  The Corresponding Source need not include anything that users
can regenerate automatically from other parts of the Corresponding
Source.

  The Corresponding Source for a work in source code form is that
same work.

  2. Basic Permissions.

  All rights granted under this License are granted for the term of
copyright on the Program, and are irrevocable provided the stated
conditions are met.  This License explicitly affirms your unlimited
permission to run the unmodified Program.  The output from running a
covered work is covered by this License only if the output, given its
content, constitutes a covered work.  This License acknowledges your
rights of fair use or other equivalent, as provided by copyright law.

  You may make, run and propagate covered works that you do not
convey, without conditions so long as your license otherwise remains
in force.  You may convey covered works to others for the sole purpose
of having them make modifications exclusively for you, or provide you
with facilities for running those works, provided that you comply with
the terms of this License in conveying all material for which you do
not control copyright.  Those thus making or running the covered works
for you must do so exclusively on your behalf, under your direction
and control, on terms that prohibit them from making any copies of
your copyrighted material outside their relationship with you.

  Conveying under any other circumstances is permitted solely under
the conditions stated below.  Sublicensing is not allowed; section 10
makes it unnecessary.

  3. Protecting Users' Legal Rights From Anti-Circumvention Law.

  No covered work shall be deemed part of an effective technological
measure under any applicable law fulfilling obligations under article
11 of the WIPO copyright treaty adopted on 20 December 1996, or
similar laws prohibiting or restricting circumvention of such
measures.

  When you convey a covered work, you waive any legal power to forbid
circumvention of technological measures to the extent such circumvention
is effected by exercising rights under this License with respect to
the covered work, and you disclaim any intention to limit operation or
modification of the work as a means of enforcing, against the work's
users, your or third parties' legal rights to forbid circumvention of
technological measures.

  4. Conveying Verbatim Copies.

  You may convey verbatim copies of the Program's source code as you
receive it, in any medium, provided that you conspicuously and
appropriately publish on each copy an appropriate copyright notice;
keep intact all notices stating that this License and any
non-permissive terms added in accord with section 7 apply to the code;
keep intact all notices of the absence of any warranty; and give all
recipients a copy of this License along with the Program.

  You may charge any price or no price for each copy that you convey,
and you may offer support or warranty protection for a fee.

  5. Conveying Modified Source Versions.

  You may convey a work based on the Program, or the modifications to
produce it from the Program, in the form of source code under the
terms of section 4, provided that you also meet all of these conditions:

    a) The work must carry prominent notices stating that you modified
    it, and giving a relevant date.

    b) The work must carry prominent notices stating that it is
    released under this License and any conditions added under section
    7.  This requirement modifies the requirement in section 4 to
    "keep intact all notices".

    c) You must license the entire work, as a whole, under this
    License to anyone who comes into possession of a copy.  This
    License will therefore apply, along with any applicable section 7
    additional terms, to the whole of the work, and all its parts,
    regardless of how they are packaged.  This License gives no
    permission to license the work in any other way, but it does not
    invalidate such permission if you have separately received it.

    d) If the work has interactive user interfaces, each must display
    Appropriate Legal Notices; however, if the Program has interactive
    interfaces that do not display Appropriate Legal Notices, your
    work need not make them do so.

  A compilation of a covered work with other separate and independent
works, which are not by their nature extensions of the covered work,
and which are not combined with it such as to form a larger program,
in or on a volume of a storage or distribution medium, is called an
"aggregate" if the compilation and its resulting copyright are not
used to limit the access or legal rights of the compilation's users
beyond what the individual works permit.  Inclusion of a covered work
in an aggregate does not cause this License to apply to the other
parts of the aggregate.

  6. Conveying Non-Source Forms.

  You may convey a covered work in object code form under the terms
of sections 4 and 5, provided that you also convey the
machine-readable Corresponding Source under the terms of this License,
in one of these ways:

    a) Convey the object code in, or embodied in, a physical product
    (including a physical distribution medium), accompanied by the
    Corresponding Source fixed on a durable physical medium
    customarily used for software interchange.

    b) Convey the object code in, or embodied in, a physical product
    (including a physical distribution medium), accompanied by a
    written offer, valid for at least three years and valid for as
    long as you offer spare parts or customer support for that product
    model, to give anyone who possesses the object code either (1) a
    copy of the Corresponding Source for all the software in the
    product that is covered by this License, on a durable physical
    medium customarily used for software interchange, for a price no
    more than your reasonable cost of physically performing this
    conveying of source, or (2) access to copy the
    Corresponding Source from a network server at no charge.

    c) Convey individual copies of the object code with a copy of the
    written offer to provide the Corresponding Source.  This
    alternative is allowed only occasionally and noncommercially, and
    only if you received the object code with such an offer, in accord
    with subsection 6b.

    d) Convey the object code by offering access from a designated
    place (gratis or for a charge), and offer equivalent access to the
    Corresponding Source in the same way through the same place at no
    further charge.  You need not require recipients to copy the
    Corresponding Source along with the object code.  If the place to
    copy the object code is a network server, the Corresponding Source
    may be on a different server (operated by you or a third party)
    that supports equivalent copying facilities, provided you maintain
    clear directions next to the object code saying where to find the
    Corresponding Source.  Regardless of what server hosts the
    Corresponding Source, you remain obligated to ensure that it is
    available for as long as needed to satisfy these requirements.

    e) Convey the object code using peer-to-peer transmission, provided
    you inform other peers where the object code and Corresponding
    Source of the work are being offered to the general public at no
    charge under subsection 6d.

  A separable portion of the object code, whose source code is excluded
from the Corresponding Source as a System Library, need not be
included in conveying the object code work.

  A "User Product" is either (1) a "consumer product", which means any
tangible personal property which is normally used for personal, family,
or household purposes, or (2) anything designed or sold for incorporation
into a dwelling.  In determining whether a product is a consumer product,
doubtful cases shall be resolved in favor of coverage.  For a particular
product received by a particular user, "normally used" refers to a
typical or common use of that class of product, regardless of the status
of the particular user or of the way in which the particular user
actually uses, or expects or is expected to use, the product.  A product
is a consumer product regardless of whether the product has substantial
commercial, industrial or non-consumer uses, unless such uses represent
the only significant mode of use of the product.

  "Installation Information" for a User Product means any methods,
procedures, authorization keys, or other information required to install
and execute modified versions of a covered work in that User Product from
a modified version of its Corresponding Source.  The information must
suffice to ensure that the continued functioning of the modified object
code is in no case prevented or interfered with solely because
modification has been made.

  If you convey an object code work under this section in, or with, or
specifically for use in, a User Product, and the conveying occurs as
part of a transaction in which the right of possession and use of the
User Product is transferred to the recipient in perpetuity or for a
fixed term (regardless of how the transaction is characterized), the
Corresponding Source conveyed under this section must be accompanied
by the Installation Information.  But this requirement does not apply
if neither you nor any third party retains the ability to install
modified object code on the User Product (for example, the work has
been installed in ROM).

  The requirement to provide Installation Information does not include a
requirement to continue to provide support service, warranty, or updates
for a work that has been modified or installed by the recipient, or for
the User Product in which it has been modified or installed.  Access to a
network may be denied when the modification itself materially and
adversely affects the operation of the network or violates the rules and
protocols for communication across the network.

  Corresponding Source conveyed, and Installation Information provided,
in accord with this section must be in a format that is publicly
documented (and with an implementation available to the public in
source code form), and must require no special password or key for
unpacking, reading or copying.

  7. Additional Terms.

  "Additional permissions" are terms that supplement the terms of this
License by making exceptions from one or more of its conditions.
Additional permissions that are applicable to the entire Program shall
be treated as though they were included in this License, to the extent
that they are valid under applicable law.  If additional permissions
apply only to part of the Program, that part may be used separately
under those permissions, but the entire Program remains governed by
this License without regard to the additional permissions.

  When you convey a copy of a covered work, you may at your option
remove any additional permissions from that copy, or from any part of
it.  (Additional permissions may be written to require their own
removal in certain cases when you modify the work.)  You may place
additional permissions on material, added by you to a covered work,
for which you have or can give appropriate copyright permission.

  Notwithstanding any other provision of this License, for material you
add to a covered work, you may (if authorized by the copyright holders of
that material) supplement the terms of this License with terms:

    a) Disclaiming warranty or limiting liability differently from the
    terms of sections 15 and 16 of this License; or

    b) Requiring preservation of specified reasonable legal notices or
    author attributions in that material or in the Appropriate Legal
    Notices displayed by works containing it; or

    c) Prohibiting misrepresentation of the origin of that material, or
    requiring that modified versions of such material be marked in
    reasonable ways as different from the original version; or

    d) Limiting the use for publicity purposes of names of licensors or
    authors of the material; or

    e) Declining to grant rights under trademark law for use of some
    trade names, trademarks, or service marks; or

    f) Requiring indemnification of licensors and authors of that
    material by anyone who conveys the material (or modified versions of
    it) with contractual assumptions of liability to the recipient, for
    any liability that these contractual assumptions directly impose on
    those licensors and authors.

  All other non-permissive additional terms are considered "further
restrictions" within the meaning of section 10.  If the Program as you
received it, or any part of it, contains a notice stating that it is
governed by this License along with a term that is a further
restriction, you may remove that term.  If a license document contains
a further restriction but permits relicensing or conveying under this
License, you may add to a covered work material governed by the terms
of that license document, provided that the further restriction does
not survive such relicensing or conveying.

  If you add terms to a covered work in accord with this section, you
must place, in the relevant source files, a statement of the
additional terms that apply to those files, or a notice indicating
where to find the applicable terms.

  Additional terms, permissive or non-permissive, may be stated in the
form of a separately written license, or stated as exceptions;
the above requirements apply either way.

  8. Termination.

  You may not propagate or modify a covered work except as expressly
provided under this License.  Any attempt otherwise to propagate or
modify it is void, and will automatically terminate your rights under
this License (including any patent licenses granted under the third
paragraph of section 11).

  However, if you cease all violation of this License, then your
license from a particular copyright holder is reinstated (a)
provisionally, unless and until the copyright holder explicitly and
finally terminates your license, and (b) permanently, if the copyright
holder fails to notify you of the violation by some reasonable means
prior to 60 days after the cessation.

  Moreover, your license from a particular copyright holder is
reinstated permanently if the copyright holder notifies you of the
violation by some reasonable means, this is the first time you have
received notice of violation of this License (for any work) from that
copyright holder, and you cure the violation prior to 30 days after
your receipt of the notice.

  Termination of your rights under this section does not terminate the
licenses of parties who have received copies or rights from you under
this License.  If your rights have been terminated and not permanently
reinstated, you do not qualify to receive new licenses for the same
material under section 10.

  9. Acceptance Not Required for Having Copies.

  You are not required to accept this License in order to receive or
run a copy of the Program.  Ancillary propagation of a covered work
occurring solely as a consequence of using peer-to-peer transmission
to receive a copy likewise does not require acceptance.  However,
nothing other than this License grants you permission to propagate or
modify any covered work.  These actions infringe copyright if you do
not accept this License.  Therefore, by modifying or propagating a
covered work, you indicate your acceptance of this License to do so.

  10. Automatic Licensing of Downstream Recipients.

  Each time you convey a covered work, the recipient automatically
receives a license from the original licensors, to run, modify and
propagate that work, subject to this License.  You are not responsible
for enforcing compliance by third parties with this License.

  An "entity transaction" is a transaction transferring control of an
organization, or substantially all assets of one, or subdividing an
organization, or merging organizations.  If propagation of a covered
work results from an entity transaction, each party to that
transaction who receives a copy of the work also receives whatever
licenses to the work the party's predecessor in interest had or could
give under the previous paragraph, plus a right to possession of the
Corresponding Source of the work from the predecessor in interest, if
the predecessor has it or can get it with reasonable efforts.

  You may not impose any further restrictions on the exercise of the
rights granted or affirmed under this License.  For example, you may
not impose a license fee, royalty, or other charge for exercise of
rights granted under this License, and you may not initiate litigation
(including a cross-claim or counterclaim in a lawsuit) alleging that
any patent claim is infringed by making, using, selling, offering for
sale, or importing the Program or any portion of it.

  11. Patents.

  A "contributor" is a copyright holder who authorizes use under this
License of the Program or a work on which the Program is based.  The
work thus licensed is called the contributor's "contributor version".

  A contributor's "essential patent claims" are all patent claims
owned or controlled by the contributor, whether already acquired or
hereafter acquired, that would be infringed by some manner, permitted
by this License, of making, using, or selling its contributor version,
but do not include claims that would be infringed only as a
consequence of further modification of the contributor version.  For
purposes of this definition, "control" includes the right to grant
patent sublicenses in a manner consistent with the requirements of
this License.

  Each contributor grants you a non-exclusive, worldwide, royalty-free
patent license under the contributor's essential patent claims, to
make, use, sell, offer for sale, import and otherwise run, modify and
propagate the contents of its contributor version.

  In the following three paragraphs, a "patent license" is any express
agreement or commitment, however denominated, not to enforce a patent
(such as an express permission to practice a patent or covenant not to
sue for patent infringement).  To "grant" such a patent license to a
party means to make such an agreement or commitment not to enforce a
patent against the party.

  If you convey a covered work, knowingly relying on a patent license,
and the Corresponding Source of the work is not available for anyone
to copy, free of charge and under the terms of this License, through a
publicly available network server or other readily accessible means,
then you must either (1) cause the Corresponding Source to be so
available, or (2) arrange to deprive yourself of the benefit of the
patent license for this particular work, or (3) arrange, in a manner
consistent with the requirements of this License, to extend the patent
license to downstream recipients.  "Knowingly relying" means you have
actual knowledge that, but for the patent license, your conveying the
covered work in a country, or your recipient's use of the covered work
in a country, would infringe one or more identifiable patents in that
country that you have reason to believe are valid.

  If, pursuant to or in connection with a single transaction or
arrangement, you convey, or propagate by procuring conveyance of, a
covered work, and grant a patent license to some of the parties
receiving the covered work authorizing them to use, propagate, modify
or convey a specific copy of the covered work, then the patent license
you grant is automatically extended to all recipients of the covered
work and works based on it.

  A patent license is "discriminatory" if it does not include within
the scope of its coverage, prohibits the exercise of, or is
conditioned on the non-exercise of one or more of the rights that are
specifically granted under this License.  You may not convey a covered
work if you are a party to an arrangement with a third party that is
in the business of distributing software, under which you make payment
to the third party based on the extent of your activity of conveying
the work, and under which the third party grants, to any of the
parties who would receive the covered work from you, a discriminatory
patent license (a) in connection with copies of the covered work
conveyed by you (or copies made from those copies), or (b) primarily
for and in connection with specific products or compilations that
contain the covered work, unless you entered into that arrangement,
or that patent license was granted, prior to 28 March 2007.

  Nothing in this License shall be construed as excluding or limiting
any implied license or other defenses to infringement that may
otherwise be available to you under applicable patent law.

  12. No Surrender of Others' Freedom.

  If conditions are imposed on you (whether by court order, agreement or
otherwise) that contradict the conditions of this License, they do not
excuse you from the conditions of this License.  If you cannot convey a
covered work so as to satisfy simultaneously your obligations under this
License and any other pertinent obligations, then as a consequence you may
not convey it at all.  For example, if you agree to terms that obligate you
to collect a royalty for further conveying from those to whom you convey
the Program, the only way you could satisfy both those terms and this
License would be to refrain entirely from conveying the Program.

  13. Use with the GNU Affero General Public License.

  Notwithstanding any other provision of this License, you have
permission to link or combine any covered work with a work licensed
under version 3 of the GNU Affero General Public License into a single
combined work, and to convey the resulting work.  The terms of this
License will continue to apply to the part which is the covered work,
but the special requirements of the GNU Affero General Public License,
section 13, concerning interaction through a network will apply to the
combination as such.

  14. Revised Versions of this License.

  The Free Software Foundation may publish revised and/or new versions of
the GNU General Public License from time to time.  Such new versions will
be similar in spirit to the present version, but may differ in detail to
address new problems or concerns.

  Each version is given a distinguishing version number.  If the
Program specifies that a certain numbered version of the GNU General
Public License "or any later version" applies to it, you have the
option of following the terms and conditions either of that numbered
version or of any later version published by the Free Software
Foundation.  If the Program does not specify a version number of the
GNU General Public License, you may choose any version ever published
by the Free Software Foundation.

  If the Program specifies that a proxy can decide which future
versions of the GNU General Public License can be used, that proxy's
public statement of acceptance of a version permanently authorizes you
to choose that version for the Program.

  Later license versions may give you additional or different
permissions.  However, no additional obligations are imposed on any
author or copyright holder as a result of your choosing to follow a
later version.

  15. Disclaimer of Warranty.

  THERE IS NO WARRANTY FOR THE PROGRAM, TO THE EXTENT PERMITTED BY
APPLICABLE LAW.  EXCEPT WHEN OTHERWISE STATED IN WRITING THE COPYRIGHT
HOLDERS AND/OR OTHER PARTIES PROVIDE THE PROGRAM "AS IS" WITHOUT WARRANTY
OF ANY KIND, EITHER EXPRESSED OR IMPLIED, INCLUDING, BUT NOT LIMITED TO,
THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR
PURPOSE.  THE ENTIRE RISK AS TO THE QUALITY AND PERFORMANCE OF THE PROGRAM
IS WITH YOU.  SHOULD THE PROGRAM PROVE DEFECTIVE, YOU ASSUME THE COST OF
ALL NECESSARY SERVICING, REPAIR OR CORRECTION.

  16. Limitation of Liability.

  IN NO EVENT UNLESS REQUIRED BY APPLICABLE LAW OR AGREED TO IN WRITING
WILL ANY COPYRIGHT HOLDER, OR ANY OTHER PARTY WHO MODIFIES AND/OR CONVEYS
THE PROGRAM AS PERMITTED ABOVE, BE LIABLE TO YOU FOR DAMAGES, INCLUDING ANY
GENERAL, SPECIAL, INCIDENTAL OR CONSEQUENTIAL DAMAGES ARISING OUT OF THE
USE OR INABILITY TO USE THE PROGRAM (INCLUDING BUT NOT LIMITED TO LOSS OF
DATA OR DATA BEING RENDERED INACCURATE OR LOSSES SUSTAINED BY YOU OR THIRD
PARTIES OR A FAILURE OF THE PROGRAM TO OPERATE WITH ANY OTHER PROGRAMS),
EVEN IF SUCH HOLDER OR OTHER PARTY HAS BEEN ADVISED OF THE POSSIBILITY OF
SUCH DAMAGES.

  17. Interpretation of Sections 15 and 16.

  If the disclaimer of warranty and limitation of liability provided
above cannot be given local legal effect according to their terms,
reviewing courts shall apply local law that most closely approximates
an absolute waiver of all civil liability in connection with the
Program, unless a warranty or assumption of liability accompanies a
copy of the Program in return for a fee.

                     END OF TERMS AND CONDITIONS

            How to Apply These Terms to Your New Programs

  If you develop a new program, and you want it to be of the greatest
possible use to the public, the best way to achieve this is to make it
free software which everyone can redistribute and change under these terms.

  To do so, attach the following notices to the program.  It is safest
to attach them to the start of each source file to most effectively
state the exclusion of warranty; and each file should have at least
the "copyright" line and a pointer to where the full notice is found.

    <one line to give the program's name and a brief idea of what it does.>
    Copyright (C) <year>  <name of author>

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with this program.  If not, see <https://www.gnu.org/licenses/>.

Also add information on how to contact you by electronic and paper mail.

  If the program does terminal interaction, make it output a short
notice like this when it starts in an interactive mode:

    <program>  Copyright (C) <year>  <name of author>
    This program comes with ABSOLUTELY NO WARRANTY; for details type `show w'.
    This is free software, and you are welcome to redistribute it
    under certain conditions; type `show c' for details.

The hypothetical commands `show w' and `show c' should show the appropriate
parts of the General Public License.  Of course, your program's commands
might be different; for a GUI interface, you would use an "about box".

  You should also get your employer (if you work as a programmer) or school,
if any, to sign a "copyright disclaimer" for the program, if necessary.
For more information on this, and how to apply and follow the GNU GPL, see
<https://www.gnu.org/licenses/>.

  The GNU General Public License does not permit incorporating your program
into proprietary programs.  If your program is a subroutine library, you
may consider it more useful to permit linking proprietary applications with
the library.  If this is what you want to do, use the GNU Lesser General
Public License instead of this License.  But first, please read
<https://www.gnu.org/licenses/why-not-lgpl.html>.
```

### UnRAR License

Applies to junrar (`com.github.junrar:junrar:7.5.5`). This license restricts use: the code may not
be used to develop a RAR (WinRAR) compatible archiver.

```text
 ******    *****   ******   UnRAR - free utility for RAR archives
 **   **  **   **  **   **  ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 ******   *******  ******    License for use and distribution of
 **   **  **   **  **   **   ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 **   **  **   **  **   **         FREE portable version
                                   ~~~~~~~~~~~~~~~~~~~~~

      The source code of UnRAR utility is freeware. This means:

   1. All copyrights to RAR and the utility UnRAR are exclusively
      owned by the author - Alexander Roshal.

   2. The UnRAR sources may be used in any software to handle RAR
      archives without limitations free of charge, but cannot be used
      to re-create the RAR compression algorithm, which is proprietary.
      Distribution of modified UnRAR sources in separate form or as a
      part of other software is permitted, provided that it is clearly
      stated in the documentation and source comments that the code may
      not be used to develop a RAR (WinRAR) compatible archiver.

   3. The UnRAR utility may be freely distributed. It is allowed
      to distribute UnRAR inside of other software packages.

   4. THE RAR ARCHIVER AND THE UnRAR UTILITY ARE DISTRIBUTED "AS IS".
      NO WARRANTY OF ANY KIND IS EXPRESSED OR IMPLIED.  YOU USE AT 
      YOUR OWN RISK. THE AUTHOR WILL NOT BE LIABLE FOR DATA LOSS, 
      DAMAGES, LOSS OF PROFITS OR ANY OTHER KIND OF LOSS WHILE USING
      OR MISUSING THIS SOFTWARE.

   5. Installing and using the UnRAR utility signifies acceptance of
      these terms and conditions of the license.

   6. If you don't agree with terms of the license you must remove
      UnRAR files from your storage devices and cease to use the
      utility.

      Thank you for your interest in RAR and UnRAR.


                                            Alexander L. Roshal```

### Android Software Development Kit License (ASDKL)

The six `com.google.android.gms:*` artifacts are proprietary Google Play services libraries
distributed under the Android Software Development Kit License Agreement, available at
<https://developer.android.com/studio/terms>. Their text is not reproduced here because it is not
an open-source license.

### Discord Social SDK

`discord_partner_sdk.aar`, `libdiscord_partner_sdk.so`, `cdiscord.h` and `discordpp.h` are
proprietary Discord Inc. files. They are not covered by an open-source license; use and
redistribution are governed by Discord's Developer Terms and the Discord Social SDK terms.
