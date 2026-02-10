package com.example.atom_habit.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.atom_habit.data.local.dao.HabitDao
import com.example.atom_habit.data.local.dao.HabitRecordDao
import com.example.atom_habit.data.local.dao.PomodoroRecordDao
import com.example.atom_habit.data.local.dao.WhiteNoiseConfigDao
import com.example.atom_habit.data.local.entity.HabitEntity
import com.example.atom_habit.data.local.entity.HabitRecordEntity
import com.example.atom_habit.data.local.entity.PomodoroRecordEntity
import com.example.atom_habit.data.local.entity.WhiteNoiseConfigEntity

@Database(
    entities = [
        HabitEntity::class,
        HabitRecordEntity::class,
        PomodoroRecordEntity::class,
        WhiteNoiseConfigEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun habitDao(): HabitDao
    abstract fun habitRecordDao(): HabitRecordDao
    abstract fun pomodoroRecordDao(): PomodoroRecordDao
    abstract fun whiteNoiseConfigDao(): WhiteNoiseConfigDao
}
