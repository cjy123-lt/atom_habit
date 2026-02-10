package com.example.atom_habit.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "white_noise_config")
data class WhiteNoiseConfigEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val type: String,
    val name: String,
    val resourcePath: String,
    val isDefault: Boolean,
    val volume: Int
)
