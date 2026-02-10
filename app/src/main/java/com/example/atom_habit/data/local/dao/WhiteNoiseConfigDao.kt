package com.example.atom_habit.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.atom_habit.data.local.entity.WhiteNoiseConfigEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WhiteNoiseConfigDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: WhiteNoiseConfigEntity): Long

    @Update
    suspend fun update(entity: WhiteNoiseConfigEntity)

    @Query("DELETE FROM white_noise_config WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("SELECT * FROM white_noise_config ORDER BY name")
    fun getAll(): Flow<List<WhiteNoiseConfigEntity>>

    @Query("SELECT * FROM white_noise_config WHERE isDefault = 1 LIMIT 1")
    fun getDefault(): Flow<WhiteNoiseConfigEntity?>
}
