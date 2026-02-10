package com.example.atom_habit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.atom_habit.data.local.entity.PomodoroRecordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PomodoroRecordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: PomodoroRecordEntity): Long

    @Update
    suspend fun update(entity: PomodoroRecordEntity)

    @Query("DELETE FROM pomodoro_record WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("SELECT * FROM pomodoro_record WHERE startTime >= :start AND startTime <= :end ORDER BY startTime DESC")
    fun getByDateRange(start: Long, end: Long): Flow<List<PomodoroRecordEntity>>

    @Query("SELECT COUNT(*) as count, COALESCE(SUM(duration), 0) as totalDuration FROM pomodoro_record WHERE status = 'completed' AND startTime >= :start AND startTime <= :end")
    fun getStatistics(start: Long, end: Long): Flow<StatisticsResult>
}

data class StatisticsResult(
    val count: Int,
    val totalDuration: Long
)
