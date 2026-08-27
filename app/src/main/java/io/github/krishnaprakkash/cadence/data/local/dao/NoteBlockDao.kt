package io.github.krishnaprakkash.cadence.data.local.dao

import androidx.room.*
import io.github.krishnaprakkash.cadence.data.local.entity.NoteBlock
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteBlockDao {
    @Query("SELECT * FROM note_block WHERE noteId = :noteId ORDER BY position ASC")
    fun getForNote(noteId: Long): Flow<List<NoteBlock>>

    @Insert suspend fun insert(item: NoteBlock): Long
    @Insert suspend fun insertAll(items: List<NoteBlock>)
    @Update suspend fun update(item: NoteBlock)
    @Update suspend fun updateAll(items: List<NoteBlock>)
    @Delete suspend fun delete(item: NoteBlock)

    @Query("UPDATE note_block SET isChecked = :isChecked WHERE id = :itemId")
    suspend fun setChecked(itemId: Long, isChecked: Boolean)

    @Query("UPDATE note_block SET position = :position WHERE id = :itemId")
    suspend fun updatePosition(itemId: Long, position: Int)

    @Query("DELETE FROM note_block WHERE noteId = :noteId")
    suspend fun clearBlocksForNote(noteId: Long)
}