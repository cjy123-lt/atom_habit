package com.example.atom_habit.data.repository

import com.example.atom_habit.data.local.entity.HabitEntity
import kotlinx.coroutines.flow.Flow

interface HabitRepository {
    fun getAll(): Flow<List<HabitEntity>>
    fun getById(id: Long): Flow<HabitEntity?>
    fun getEnabled(): Flow<List<HabitEntity>>
    suspend fun insert(entity: HabitEntity): Long
    suspend fun update(entity: HabitEntity)
    suspend fun delete(id: Long)
}
