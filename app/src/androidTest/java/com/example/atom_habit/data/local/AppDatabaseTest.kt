package com.example.atom_habit.data.local

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.atom_habit.data.local.entity.HabitEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

@RunWith(AndroidJUnit4::class)
class AppDatabaseTest {

    private lateinit var db: AppDatabase
    private lateinit var habitDao: com.example.atom_habit.data.local.dao.HabitDao

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        habitDao = db.habitDao()
    }

    @After
    @Throws(IOException::class)
    fun closeDb() {
        db.close()
    }

    @Test
    fun habitDao_insertAndGetAll() = runTest {
        val habit = HabitEntity(
            name = "测试习惯",
            icon = "default",
            color = 0xFF6650a4,
            targetFrequency = 7,
            targetCount = 1,
            reminderTimes = "[]",
            isEnabled = true,
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )
        habitDao.insert(habit)
        val list = habitDao.getAll().first()
        assertEquals(1, list.size)
        assertEquals("测试习惯", list[0].name)
    }
}
