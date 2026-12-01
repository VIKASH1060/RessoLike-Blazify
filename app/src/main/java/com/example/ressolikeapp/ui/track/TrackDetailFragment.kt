package com.example.ressolikeapp.ui.track

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.ressolikeapp.R
import com.example.ressolikeapp.data.PlayerManager
import com.example.ressolikeapp.databinding.FragmentTrackDetailBinding
import com.example.ressolikeapp.model.Track
import com.squareup.picasso.Picasso

class TrackDetailFragment : Fragment(R.layout.fragment_track_detail) {

    private var _binding: FragmentTrackDetailBinding? = null
    private val binding get() = _binding!!

    private lateinit var track: Track

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTrackDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = TrackDetailFragmentArgs.fromBundle(requireArguments())
        track = Track(
            id = args.trackId,
            title = args.trackTitle,
            artist = args.trackArtist,
            artworkUrl = args.trackArtwork.takeIf { it.isNotEmpty() },
            blazifyUrl = args.blazifyUrl.takeIf { it.isNotEmpty() }
        )

        binding.tvTitle.text = track.title
        binding.tvArtist.text = track.artist
        track.artworkUrl?.let { url ->
            Picasso.get().load(url).into(binding.ivArt)
        }

        binding.btnPlay.setOnClickListener {
            val pm = requireActivity().application as PlayerManager
            pm.play(track)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
