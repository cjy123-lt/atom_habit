package com.example.atom_habit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.atom_habit.data.local.entity.HabitRecordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitRecordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: HabitRecordEntity): Long

    @Update
    suspend fun update(entity: HabitRecordEntity)

    @Query("DELETE FROM habit_record WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("SELECT * FROM habit_record WHERE habitId = :habitId ORDER BY checkInTime DESC")
    fun getByHabitId(habitId: Long): Flow<List<HabitRecordEntity>>

    @Query("SELECT * FROM habit_record WHERE habitId = :habitId AND checkInTime >= :start AND checkInTime <= :end ORDER BY checkInTime DESC")
    fun getByDateRange(habitId: Long, start: Long, end: Long): Flow<List<HabitRecordEntity>>
}
