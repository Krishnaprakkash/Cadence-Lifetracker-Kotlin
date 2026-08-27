package io.github.krishnaprakkash.cadence.data.local.dao

import androidx.room.*
import io.github.krishnaprakkash.cadence.data.local.entity.NoteChecklistItem
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteChecklistItemDao {

    @Query("SELECT * FROM note_checklist_item WHERE noteId = :noteId ORDER BY position ASC")
    fun getForNote(noteId: Long): Flow<List<NoteChecklistItem>>

    @Insert
    suspend fun insert(item: NoteChecklistItem): Long

    @Insert
    suspend fun insertAll(items: List<NoteChecklistItem>)

    @Update
    suspend fun update(item: NoteChecklistItem)

    @Update
    suspend fun updateAll(items: List<NoteChecklistItem>)

    @Delete
    suspend fun delete(item: NoteChecklistItem)

    @Query("UPDATE note_checklist_item SET isChecked = :isChecked WHERE id = :itemId")
    suspend fun setChecked(itemId: Long, isChecked: Boolean)

    @Query("UPDATE note_checklist_item SET position = :position WHERE id = :itemId")
    suspend fun updatePosition(itemId: Long, position: Int)
}