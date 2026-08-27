package io.github.krishnaprakkash.cadence.data.local.dao

import androidx.room.*
import io.github.krishnaprakkash.cadence.data.local.entity.HabitLogEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitLogEntryDao {
    @Query("SELECT * FROM habit_log_entry WHERE habitId = :habitId ORDER BY timestamp DESC")
    fun getForHabit(habitId: Long): Flow<List<HabitLogEntry>>

    @Query("""
        SELECT * FROM habit_log_entry
        WHERE habitId = :habitId AND timestamp BETWEEN :start AND :end
        ORDER BY timestamp ASC
    """)
    fun getForHabitInRange(habitId: Long, start: Long, end: Long): Flow<List<HabitLogEntry>>

    @Query("""
        SELECT COALESCE(SUM(value), 0) FROM habit_log_entry
        WHERE habitId = habitId and timestamp BETWEEN :start AND :end
    """)
    fun getSumForHabitInRange(habitId: Long, start: Long, end: Long): Flow<Float>

    @Query("""
        SELECT DISTINCT habitId from habit_log_entry
        WHERE timestamp BETWEEN :dayStart AND :dayEnd
    """)
    suspend fun getHabitsLoggedOnDay(dayStart: Long, dayEnd: Long): List<Long>

    @Insert
    suspend fun insert(entry: HabitLogEntry): Long

    @Update
    suspend fun update(entry: HabitLogEntry)

    @Delete
    suspend fun delete(entry: HabitLogEntry)
}