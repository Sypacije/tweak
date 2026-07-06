package com.example.tweak.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class Game (
    @PrimaryKey
    val id: Int,
    val title: String,
    val developer: String,
    val description: String,
    val price: Int,
    val imageResId: Int,

    // Скриншоты
    val screenshot1ResId: Int,
    val screenshot2ResId: Int
)