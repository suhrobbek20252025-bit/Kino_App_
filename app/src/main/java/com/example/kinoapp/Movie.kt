package com.example.kinoapp

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Movie(
    val title: String,
    val imageRes: Int,
    val rating: String,
    val genre: String,
    val description: String
) : Parcelable
