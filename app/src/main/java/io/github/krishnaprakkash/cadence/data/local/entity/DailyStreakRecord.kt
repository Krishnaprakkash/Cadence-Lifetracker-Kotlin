package io.github.krishnaprakkash.cadence.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_streak_record")
data class DailyStreakRecord(
    @PrimaryKey
    val date: Long,
    val conditionMet: Boolean
)