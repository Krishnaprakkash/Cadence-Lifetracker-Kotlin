package io.github.krishnaprakkash.cadence.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import io.github.krishnaprakkash.cadence.data.local.dao.*
import io.github.krishnaprakkash.cadence.data.local.entity.*

@Database(
    entities = [
        Category::class,
        Habit::class,
        HabitLogEntry::class,
        Note::class,
        NoteChecklistItem::class,
        Task::class,
        Event::class,
        Reminder::class,
        DailyStreakRecord::class
    ],
    version = 1,
    exportSchema = true
)
abstract class CadenceDatabase : RoomDatabase() {
    abstract fun categoryDao(): CategoryDao
    abstract fun habitDao(): HabitDao
    abstract fun habitLogEntryDao(): HabitLogEntryDao
    abstract fun noteDao(): NoteDao
    abstract fun noteChecklistItemDao(): NoteChecklistItemDao
    abstract fun taskDao(): TaskDao
    abstract fun eventDao(): EventDao
    abstract fun reminderDao(): ReminderDao
    abstract fun dailyStreakRecordDao(): DailyStreakRecordDao
}