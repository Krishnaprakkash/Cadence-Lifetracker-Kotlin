package io.github.krishnaprakkash.cadence.data.local

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): CadenceDatabase =
        Room.databaseBuilder(
            context,
            CadenceDatabase::class.java,
            "cadence.db"
        ).build()

    @Provides
    fun provideCategoryDao(db: CadenceDatabase) = db.categoryDao()

    @Provides
    fun provideHabitDao(db: CadenceDatabase) = db.habitDao()

    @Provides
    fun provideHabitLogEntryDao(db: CadenceDatabase) = db.habitLogEntryDao()

    @Provides
    fun provideNoteDao(db: CadenceDatabase) = db.noteDao()

    @Provides
    fun provideNoteChecklistItemDao(db: CadenceDatabase) = db.noteChecklistItemDao()

    @Provides
    fun provideTaskDao(db: CadenceDatabase) = db.taskDao()

    @Provides
    fun provideEventDao(db: CadenceDatabase) = db.eventDao()

    @Provides
    fun provideReminderDao(db: CadenceDatabase) = db.reminderDao()

    @Provides
    fun provideDailyStreakRecordDao(db: CadenceDatabase) = db.dailyStreakRecordDao()
}

