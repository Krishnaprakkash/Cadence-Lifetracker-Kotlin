package io.github.krishnaprakkash.cadence.data.local.dao

import androidx.room.*
import io.github.krishnaprakkash.cadence.data.local.entity.DailyStreakRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface DailyStreakRecordDao {

    @Query("SELECT * FROM daily_streak_record ORDER BY date DESC")
    fun getAll(): Flow<List<DailyStreakRecord>>

    @Query("SELECT * FROM daily_streak_record ORDER BY date DESC LIMIT :limit")
    suspend fun getRecent(limit: Int): List<DailyStreakRecord>

    @Upsert
    suspend fun upsert(record: DailyStreakRecord)

    @Query("DELETE FROM daily_streak_record WHERE date = :date")
    suspend fun deleteForDate(date: Long)
}