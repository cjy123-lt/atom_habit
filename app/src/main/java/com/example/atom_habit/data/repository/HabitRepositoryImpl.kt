package com.example.atom_habit.data.repository

import com.example.atom_habit.data.local.dao.HabitDao
import com.example.atom_habit.data.local.entity.HabitEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HabitRepositoryImpl @Inject constructor(
    private val habitDao: HabitDao
) : HabitRepository {
    override fun getAll(): Flow<List<HabitEntity>> = habitDao.getAll()
    override fun getById(id: Long): Flow<HabitEntity?> = habitDao.getById(id)
    override fun getEnabled(): Flow<List<HabitEntity>> = habitDao.getEnabled()
    override suspend fun insert(entity: HabitEntity): Long = habitDao.insert(entity)
    override suspend fun update(entity: HabitEntity) = habitDao.update(entity)
    override suspend fun delete(id: Long) = habitDao.delete(id)
}
