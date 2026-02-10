package com.example.atom_habit.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "pomodoro_record",
    indices = [Index("startTime")]
)
data class PomodoroRecordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val startTime: Long,
    val endTime: Long,
    val duration: Long,
    val restDuration: Long,
    val status: String,
    val whiteNoiseType: String
)
