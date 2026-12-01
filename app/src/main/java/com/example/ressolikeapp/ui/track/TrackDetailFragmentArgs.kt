package com.example.ressolikeapp.ui.track

import android.os.Bundle

data class TrackDetailFragmentArgs(
    val trackId: String,
    val trackTitle: String,
    val trackArtist: String,
    val trackArtwork: String,
    val blazifyUrl: String
) {
    fun toBundle(): Bundle = Bundle().apply {
        putString("trackId", trackId)
        putString("trackTitle", trackTitle)
        putString("trackArtist", trackArtist)
        putString("trackArtwork", trackArtwork)
        putString("blazifyUrl", blazifyUrl)
    }

    companion object {
        fun fromBundle(bundle: Bundle): TrackDetailFragmentArgs {
            return TrackDetailFragmentArgs(
                trackId = bundle.getString("trackId") ?: "",
                trackTitle = bundle.getString("trackTitle") ?: "",
                trackArtist = bundle.getString("trackArtist") ?: "",
                trackArtwork = bundle.getString("trackArtwork") ?: "",
                blazifyUrl = bundle.getString("blazifyUrl") ?: ""
            )
        }
    }
}
