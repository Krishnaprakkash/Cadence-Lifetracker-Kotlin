package io.github.krishnaprakkash.cadence.data.repository

import io.github.krishnaprakkash.cadence.data.local.entity.Habit
import io.github.krishnaprakkash.cadence.data.local.entity.HabitLogEntry
import kotlinx.coroutines.flow.Flow

interface HabitRepository {
    fun getAllHabits(): Flow<List<Habit>>
    suspend fun getHabitById(id: Long): Flow<Habit?>
    suspend fun getHabitByCategory(categoryId: Long): Flow<List<Habit>>
    suspend fun insertHabit(habit: Habit): Long
    suspend fun updateHabit(habit: Habit)
    suspend fun deleteHabit(habit: Habit)
    suspend fun updateLastUsedCountdownSeconds(habitId: Long, seconds: Int)
    suspend fun updateActiveSessionStartedAt(habitId: Long, startedAt: Long?)

    fun getLogEntriesForHabit(habitId: Long): Flow<List<HabitLogEntry>>
    fun getLogEntriesForHabitInRange(habitId: Long, start: Long, end: Long): Flow<List<HabitLogEntry>>
    suspend fun insertLogEntry(entry: HabitLogEntry): Long
    suspend fun deleteLogEntry(entry: HabitLogEntry)
    suspend fun getSummedValueInRange(habitId: Long, start: Long, end: Long): Flow<Float>
    suspend fun getHabitIdsLoggedOnDay(dayStart: Long, dayEnd: Long): List<Long>
}