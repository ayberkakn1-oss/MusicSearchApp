package com.ayberk.musicsearchapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.ayberk.musicsearchapp.R
import com.ayberk.musicsearchapp.model.Album

class AlbumAdapter : RecyclerView.Adapter<AlbumAdapter.AlbumViewHolder>() {


    private var albumList = listOf<Album>()


    fun submitList(list: List<Album>) {
        albumList = list
        notifyDataSetChanged()
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlbumViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_album, parent, false)
        return AlbumViewHolder(view)
    }


    override fun getItemCount(): Int {
        return albumList.size
    }


    override fun onBindViewHolder(holder: AlbumViewHolder, position: Int) {
        val currentAlbum = albumList[position]

        holder.tvAlbumName.text = currentAlbum.albumName
        holder.tvArtistName.text = currentAlbum.artistName


        holder.ivAlbumCover.load(currentAlbum.artworkUrl) {
            crossfade(true)
        }
    }


    class AlbumViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvAlbumName: TextView = itemView.findViewById(R.id.tvAlbumName)
        val tvArtistName: TextView = itemView.findViewById(R.id.tvArtistName)
        val ivAlbumCover: ImageView = itemView.findViewById(R.id.ivAlbumCover)
    }
}