package com.example.navigationapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Item(
    val id: Int,
    val title: String,
    val description: String,
    val imageUrl : String
)