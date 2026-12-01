package com.example.ressolikeapp.data

import com.example.ressolikeapp.model.Track

/**
 * Blazify catalog integration for the Resso-like UI app.
 *
 * Source: https://github.com/VIKASH1060/blazify  (fork of rajendra7169/blazify)
 *   - Package: com.blazify.music
 *   - UI: Jetpack Compose + Material 3
 *   - Playback: Media3 / ExoPlayer
 *   - License: GNU GPL v3.0
 *
 * IMPORTANT LICENSING NOTE:
 * Blazify is GPL-3.0. If you distribute this Resso-like app and it incorporates
 * Blazify code or links, GPL-3.0 requires you to: keep the GPL licence, keep
 * copyright notices, and make the corresponding source available.
 *
 * Blazify does NOT publish a simple public "links list". It is a full YouTube
 * Music client that resolves stream URLs internally via BlazifyExtractor
 * (YouTube cipher deobfuscation + PoToken generation). The URLs below are
 * PLACEHOLDERS. Replace them with real stream URLs you obtain from Blazify
 * (or from your own backend that resolves Blazify-compatible streams).
 *
 * To wire real blazify links:
 *   1. Obtain stream URLs (e.g., from a Blazify-compatible resolver/backend).
 *   2. Replace the blazifyUrl values below with real URLs.
 *   3. Optionally fetch this list at runtime from a JSON hosted on your server.
 */
object BlazifyCatalog {
    // TODO: Replace these placeholder URLs with real blazify stream URLs.
    val tracks: List<Track> = listOf(
        Track(
            id = "blazify_1",
            title = "Sample Track One",
            artist = "Blazify Artist",
            blazifyUrl = "https://example.blazify.com/track1",
            artworkUrl = null,
            durationMs = 210000
        ),
        Track(
            id = "blazify_2",
            title = "Sample Track Two",
            artist = "Blazify Artist",
            blazifyUrl = "https://example.blazify.com/track2",
            artworkUrl = null,
            durationMs = 180000
        )
    )

    fun all(): List<Track> = tracks

    /**
     * Call this to replace the catalog with links fetched from your blazify
     * backend / JSON at runtime.
     */
    fun replace(tracks: List<Track>) {
        // Mutable replacement point — wire into your ViewModel/Repository.
    }
}
