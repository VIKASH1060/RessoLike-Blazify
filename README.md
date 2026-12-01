# RessoLike — Resso-style Music App (Android/Kotlin)

A new Android music app with a Resso-inspired dark UI (bottom play bar, home/explore/library/search tabs) that streams from links sourced from the **blazify** repo.

## Blazify source (links)
- Repo: https://github.com/VIKASH1060/blazify  (fork of rajendra7169/blazify)
- Package: `com.blazify.music`
- UI: Jetpack Compose + Material 3
- Playback: Media3 / ExoPlayer
- License: **GNU GPL v3.0**

**Important licensing:** Blazify is GPL-3.0. If you distribute this app and it incorporates Blazify code or links, GPL-3.0 requires you to keep the GPL licence, keep copyright notices, and make the corresponding source available.

## Where to add blazify links

`app/src/main/java/com/example/ressolikeapp/data/BlazifyCatalog.kt`

Blazify does not publish a simple public "links list" — it is a full YouTube Music client that resolves stream URLs internally via `BlazifyExtractor` (YouTube cipher deobfuscation + PoToken generation). Replace the placeholder `blazifyUrl` values with real stream URLs you obtain from a Blazify-compatible resolver (or your own backend).

Example:
```kotlin
val tracks: List<Track> = listOf(
    Track(
        id = "track_1",
        title = "Song Title",
        artist = "Artist Name",
        blazifyUrl = "https://your-blazify-resolver.com/stream/...",  // real blazify stream URL
        artworkUrl = "https://.../cover.jpg",
        durationMs = 210000
    )
)
```

You can also fetch the list at runtime from a JSON hosted on your server and call `BlazifyCatalog.replace(tracks)`.

## Project layout
```
app/src/main/
  AndroidManifest.xml
  res/
    layout/          activity_main, view_play_bar, fragment_*, item_track, fragment_track_detail
    drawable/        ic_play, ic_home, ic_explore, ic_library, ic_search,
                     ic_art_placeholder, ic_launcher_foreground
    mipmap-*/        ic_launcher, ic_launcher_round
    values/          colors, themes, strings
    navigation/      nav_graph.xml
    menu/            bottom_nav_menu.xml
  java/com/example/ressolikeapp/
    MainActivity.kt
    data/
      BlazifyCatalog.kt    <-- blazify links go here
      PlayerManager.kt     <-- ExoPlayer playback + foreground service
    model/
      Track.kt
    ui/
      adapter/TrackAdapter.kt
      home/HomeFragment.kt
      explore/ExploreFragment.kt
      library/LibraryFragment.kt
      search/SearchFragment.kt
      track/TrackDetailFragment.kt
```

## Build

Requirements: Java 17+ (JDK), Android SDK, network access to download Gradle.

```bash
cd /data/user/0/ai.antigem/files/usr/tmp/opendo/RessoLikeApp

# Generate the gradlew wrapper (needed once)
gradle wrapper --gradle-version 8.2   # or use the gradle binary if available

chmod +x gradlew
./gradlew assembleDebug
```

The APK will be at:
`app/build/outputs/apk/debug/app-debug.apk`

## Tech notes
- **ExoPlayer** for streaming from blazify URLs
- **Picasso** for artwork loading
- Foreground service (`MusicService`) so playback continues when backgrounded
- Target SDK 34, min SDK 24
- View binding enabled

## Licensing of this scaffold
This UI scaffold is provided as-is for you to build on. If you combine it with GPL-3.0 Blazify code/links, the combined work must be distributed under GPL-3.0 with source made available.