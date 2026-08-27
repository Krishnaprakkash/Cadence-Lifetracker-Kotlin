package io.github.krishnaprakkash.cadence.data.repository

import io.github.krishnaprakkash.cadence.data.local.dao.HabitDao
import io.github.krishnaprakkash.cadence.data.local.dao.HabitLogEntryDao
import io.github.krishnaprakkash.cadence.data.local.entity.Habit
import io.github.krishnaprakkash.cadence.data.local.entity.HabitLogEntry
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class HabitRepositoryImpl @Inject constructor(
    private val habitDao: HabitDao,
    private val habitLogEntryDao: HabitLogEntryDao
) : HabitRepository {
    override fun getAllHabits(): Flow<List<Habit>> = habitDao.getAll()
    override suspend fun getHabitById(id: Long): Flow<Habit?> = habitDao.getById(id)
    override suspend fun getHabitByCategory(categoryId: Long): Flow<List<Habit>> = habitDao.getByCategory(categoryId)
    override suspend fun insertHabit(habit: Habit): Long = habitDao.insert(habit)
    override suspend fun updateHabit(habit: Habit) = habitDao.update(habit)
    override suspend fun deleteHabit(habit: Habit) = habitDao.delete(habit)

    override suspend fun updateLastUsedCountdownSeconds(habitId: Long, seconds: Int) =
        habitDao.updateLastUsedCountdown(habitId, seconds)

    override suspend fun updateActiveSessionStartedAt(habitId: Long, startedAt: Long?) =
        habitDao.updateActiveSession(habitId, startedAt)

    override fun getLogEntriesForHabit(habitId: Long): Flow<List<HabitLogEntry>> =
        habitLogEntryDao.getForHabit(habitId)

    override fun getLogEntriesForHabitInRange(
        habitId: Long,
        start: Long,
        end: Long
    ): Flow<List<HabitLogEntry>> =
        habitLogEntryDao.getForHabitInRange(habitId, start, end)

    override suspend fun insertLogEntry(entry: HabitLogEntry): Long =
        habitLogEntryDao.insert(entry)

    override suspend fun deleteLogEntry(entry: HabitLogEntry) =
        habitLogEntryDao.delete(entry)

    override suspend fun getSummedValueInRange(habitId: Long, start: Long, end: Long): Flow<Float> =
        habitLogEntryDao.getSumForHabitInRange(habitId, start, end)

    override suspend fun getHabitIdsLoggedOnDay(dayStart: Long, dayEnd: Long): List<Long> =
        habitLogEntryDao.getHabitsLoggedOnDay(dayStart, dayEnd)
}