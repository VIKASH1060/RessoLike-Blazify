package com.example.ressolikeapp.ui.track

import android.os.Bundle
import com.example.ressolikeapp.R

class TrackDetailFragmentArgs private constructor(
    val trackId: String,
    val trackTitle: String,
    val trackArtist: String,
    val trackArtwork: String,
    val blazifyUrl: String
) {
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

        fun toBundle(args: TrackDetailFragmentArgs): Bundle {
            return Bundle().apply {
                putString("trackId", args.trackId)
                putString("trackTitle", args.trackTitle)
                putString("trackArtist", args.trackArtist)
                putString("trackArtwork", args.trackArtwork)
                putString("blazifyUrl", args.blazifyUrl)
            }
        }
    }
}
