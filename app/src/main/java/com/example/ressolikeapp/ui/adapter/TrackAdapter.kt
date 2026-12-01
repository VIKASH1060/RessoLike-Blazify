package com.example.ressolikeapp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.ressolikeapp.databinding.ItemTrackBinding
import com.example.ressolikeapp.model.Track
import com.squareup.picasso.Picasso

class TrackAdapter(
    private val tracks: List<Track>,
    private val onPlay: (Track) -> Unit
) : RecyclerView.Adapter<TrackAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemTrackBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTrackBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val track = tracks[position]
        val b = holder.binding
        b.tvTitle.text = track.title
        b.tvArtist.text = track.artist

        track.artworkUrl?.let { url ->
            Picasso.get().load(url).into(b.ivArt)
        }

        b.btnPlay.setOnClickListener { onPlay(track) }
        holder.binding.root.setOnClickListener { onPlay(track) }
    }

    override fun getItemCount() = tracks.size
}
