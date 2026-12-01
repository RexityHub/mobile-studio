package com.mobilestudio.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import com.mobilestudio.data.model.ScriptFile
import kotlinx.coroutines.flow.Flow

@Dao
interface ScriptDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(s: ScriptFile): Long
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAll(ss: List<ScriptFile>)
    @Update suspend fun update(s: ScriptFile): Int
    @Update suspend fun updateAll(ss: List<ScriptFile>): Int
    @Delete suspend fun delete(s: ScriptFile): Int
    @Query("DELETE FROM scripts WHERE id = :id") suspend fun deleteById(id: String): Int
    @Query("DELETE FROM scripts WHERE projectId = :pid") suspend fun deleteByProjectId(pid: String): Int
    @Query("SELECT * FROM scripts WHERE id = :id") suspend fun getById(id: String): ScriptFile?
    @Query("SELECT * FROM scripts WHERE id = :id") fun observeById(id: String): Flow<ScriptFile?>
    @Query("SELECT * FROM scripts WHERE projectId = :pid ORDER BY name") fun observeByProject(pid: String): Flow<List<ScriptFile>>
    @Query("SELECT * FROM scripts WHERE projectId = :pid AND scriptType = :t ORDER BY name") fun observeByProjectAndType(pid: String, t: String): Flow<List<ScriptFile>>
    @Query("SELECT * FROM scripts WHERE projectId = :pid AND isModified = 1") fun observeModified(pid: String): Flow<List<ScriptFile>>
    @Query("SELECT * FROM scripts WHERE projectId = :pid ORDER BY lastSavedAt DESC NULLS LAST, name LIMIT :limit") suspend fun getRecent(pid: String, limit: Int): List<ScriptFile>
    @Query("SELECT * FROM scripts WHERE projectId = :pid AND name LIKE :q ORDER BY name") fun search(pid: String, q: String): Flow<List<ScriptFile>>
    @Query("UPDATE scripts SET content = :c, isModified = 1, cursorPosition = :cur, selectionStart = :ss, selectionEnd = :se, scrollX = :sx, scrollY = :sy WHERE id = :id") suspend fun updateContent(id: String, c: String, cur: Int, ss: Int, se: Int, sx: Float, sy: Float): Int
    @Query("UPDATE scripts SET isModified = 0, lastSavedAt = :ts WHERE id = :id") suspend fun markSaved(id: String, ts: Long): Int
    @Query("UPDATE scripts SET cursorPosition = :cur, selectionStart = :ss, selectionEnd = :se, scrollX = :sx, scrollY = :sy WHERE id = :id") suspend fun updateCursorState(id: String, cur: Int, ss: Int, se: Int, sx: Float, sy: Float): Int
    @Query("UPDATE scripts SET name = :n WHERE id = :id") suspend fun rename(id: String, n: String): Int
    @Query("SELECT COUNT(*) FROM scripts WHERE projectId = :pid AND isModified = 1") suspend fun getModifiedCount(pid: String): Int
}