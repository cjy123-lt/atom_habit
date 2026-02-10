package com.example.atom_habit.di

import android.content.Context
import androidx.room.Room
import com.example.atom_habit.data.local.AppDatabase
import com.example.atom_habit.data.local.dao.HabitDao
import com.example.atom_habit.data.local.dao.HabitRecordDao
import com.example.atom_habit.data.local.dao.PomodoroRecordDao
import com.example.atom_habit.data.local.dao.WhiteNoiseConfigDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private const val DB_NAME = "atom_habit_db"

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, DB_NAME)
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    @Singleton
    fun provideHabitDao(db: AppDatabase): HabitDao = db.habitDao()

    @Provides
    @Singleton
    fun provideHabitRecordDao(db: AppDatabase): HabitRecordDao = db.habitRecordDao()

    @Provides
    @Singleton
    fun providePomodoroRecordDao(db: AppDatabase): PomodoroRecordDao = db.pomodoroRecordDao()

    @Provides
    @Singleton
    fun provideWhiteNoiseConfigDao(db: AppDatabase): WhiteNoiseConfigDao = db.whiteNoiseConfigDao()
}
