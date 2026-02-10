package com.example.atom_habit.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "habit")
data class HabitEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val icon: String,
    val color: Long,
    val targetFrequency: Int,
    val targetCount: Int,
    val reminderTimes: String,
    val isEnabled: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
