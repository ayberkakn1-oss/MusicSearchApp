package com.ayberk.musicsearchapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ayberk.musicsearchapp.adapter.AlbumAdapter
import com.ayberk.musicsearchapp.viewmodel.MusicViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: MusicViewModel
    private lateinit var adapter: AlbumAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val etSearch = findViewById<EditText>(R.id.etSearch)
        val btnSearch = findViewById<Button>(R.id.btnSearch)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)


        viewModel = ViewModelProvider(this).get(MusicViewModel::class.java)
        adapter = AlbumAdapter()


        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter


        viewModel.albums.observe(this) { albumList ->
            adapter.submitList(albumList)
        }


        btnSearch.setOnClickListener {
            val arananSanatci = etSearch.text.toString().trim()

            if (arananSanatci.isNotEmpty()) {

                viewModel.search(arananSanatci)
            } else {

                Toast.makeText(this, "Lütfen bir sanatçı adı yazın", Toast.LENGTH_SHORT).show()
            }
        }
    }
}