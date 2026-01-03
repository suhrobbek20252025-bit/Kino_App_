package com.example.kinoapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.kinoapp.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val movie = intent.getParcelableExtra<Movie>("movie")!!

        binding.detailImage.setImageResource(movie.imageRes)
        binding.detailTitle.text = movie.title
        binding.detailGenre.text = movie.genre
        binding.detailRating.text = movie.rating
        binding.detailDescription.text = movie.description

        binding.btnWatch.setOnClickListener {

        }
    }
}
