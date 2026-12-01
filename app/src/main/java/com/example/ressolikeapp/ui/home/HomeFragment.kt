package com.example.ressolikeapp.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.viewModelScope
import androidx.navigation.fragment.findNavController
import com.example.ressolikeapp.R
import com.example.ressolikeapp.data.BlazifyCatalog
import com.example.ressolikeapp.databinding.FragmentHomeBinding
import com.example.ressolikeapp.model.Track
import com.example.ressolikeapp.ui.adapter.TrackAdapter
import com.example.ressolikeapp.ui.track.TrackDetailFragmentArgs
import kotlinx.coroutines.launch

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = TrackAdapter(BlazifyCatalog.all()) { track ->
            openTrackDetail(track)
        }
        binding.rvCatalog.adapter = adapter
    }

    private fun openTrackDetail(track: Track) {
        val args = TrackDetailFragmentArgs(
            trackId = track.id,
            trackTitle = track.title,
            trackArtist = track.artist,
            trackArtwork = track.artworkUrl.orEmpty(),
            blazifyUrl = track.blazifyUrl.orEmpty()
        )
        findNavController().navigate(
            R.id.action_home_to_track,
            args.toBundle()
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
