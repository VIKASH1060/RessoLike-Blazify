package com.example.ressolikeapp.model

data class Track(
    val id: String,
    val title: String,
    val artist: String,
    val artworkUrl: String? = null,
    /** Blazify stream/direct link */
    val blazifyUrl: String? = null,
    val durationMs: Long = 0
)
