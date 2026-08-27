package io.github.krishnaprakkash.cadence.data.local.dao

import androidx.room.*
import io.github.krishnaprakkash.cadence.data.local.entity.Reminder

@Dao
interface ReminderDao {

    @Query("SELECT * FROM reminder WHERE taskId = :taskId LIMIT 1")
    suspend fun getForTask(taskId: Long): Reminder?

    @Query("SELECT * FROM reminder WHERE eventId = :eventId LIMIT 1")
    suspend fun getForEvent(eventId: Long): Reminder?

    @Query("SELECT * FROM reminder WHERE isFired = 0 AND triggerDateTime > :now")
    suspend fun getPendingAfter(now: Long): List<Reminder>

    @Insert
    suspend fun insert(reminder: Reminder): Long

    @Update
    suspend fun update(reminder: Reminder)

    @Delete
    suspend fun delete(reminder: Reminder)

    @Query("UPDATE reminder SET isFired = 1 WHERE id = :reminderId")
    suspend fun markFired(reminderId: Long)
}