package io.github.krishnaprakkash.cadence.data.local.dao

import androidx.room.*
import io.github.krishnaprakkash.cadence.data.local.entity.Habit
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    @Query("SELECT * FROM habit ORDER BY createdAt DESC")
    fun getAll(): Flow<List<Habit>>

    @Query("SELECT * FROM habit WHERE id = :id")
    fun getById(id: Long): Flow<Habit?>

    @Query("SELECT * FROM habit WHERE categoryId = :categoryId")
    fun getByCategory(categoryId: Long): Flow<List<Habit>>

    @Insert
    suspend fun insert(habit: Habit): Long

    @Update
    suspend fun update(habit: Habit)

    @Delete
    suspend fun delete(habit: Habit)

    @Query("UPDATE habit SET lastUsedCountdownSeconds = :seconds WHERE id = :habitId")
    suspend fun updateLastUsedCountdown(habitId: Long, seconds: Int)

    @Query("UPDATE habit SET activeSessionStartedAt = :startedAt WHERE id = :habitId")
    suspend fun updateActiveSession(habitId: Long, startedAt: Long?)
}
