package io.github.krishnaprakkash.cadence.data.local.dao

import androidx.room.*
import io.github.krishnaprakkash.cadence.data.local.entity.Event
import kotlinx.coroutines.flow.Flow

@Dao
interface EventDao {

    @Query("SELECT * FROM event WHERE startDateTime BETWEEN :rangeStart AND :rangeEnd ORDER BY startDateTime ASC")
    fun getInRange(rangeStart: Long, rangeEnd: Long): Flow<List<Event>>

    @Query("SELECT * FROM event WHERE id = :id")
    fun getById(id: Long): Flow<Event?>

    @Query("SELECT * FROM event WHERE linkedHabitId = :habitId")
    suspend fun getByLinkedHabit(habitId: Long): Event?

    @Insert
    suspend fun insert(event: Event): Long

    @Update
    suspend fun update(event: Event)

    @Delete
    suspend fun delete(event: Event)

    @Query("UPDATE event SET startDateTime = :start, endDateTime = :end WHERE id = :eventId")
    suspend fun reschedule(eventId: Long, start: Long, end: Long)
}