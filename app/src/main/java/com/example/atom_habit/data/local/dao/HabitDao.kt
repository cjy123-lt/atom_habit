package com.example.atom_habit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.atom_habit.data.local.entity.HabitEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: HabitEntity): Long

    @Update
    suspend fun update(entity: HabitEntity)

    @Query("DELETE FROM habit WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("SELECT * FROM habit ORDER BY createdAt DESC")
    fun getAll(): Flow<List<HabitEntity>>

    @Query("SELECT * FROM habit WHERE id = :id")
    fun getById(id: Long): Flow<HabitEntity?>

    @Query("SELECT * FROM habit WHERE isEnabled = 1 ORDER BY createdAt DESC")
    fun getEnabled(): Flow<List<HabitEntity>>
}
