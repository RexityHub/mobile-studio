package com.mobilestudio.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import com.mobilestudio.data.model.Project
import kotlinx.coroutines.flow.Flow

@Dao
interface ProjectDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(p: Project): Long
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAll(ps: List<Project>)
    @Update suspend fun update(p: Project): Int
    @Delete suspend fun delete(p: Project): Int
    @Query("DELETE FROM projects WHERE id = :id") suspend fun deleteById(id: String): Int
    @Query("SELECT * FROM projects WHERE id = :id") suspend fun getById(id: String): Project?
    @Query("SELECT * FROM projects WHERE id = :id") fun observeById(id: String): Flow<Project?>
    @Query("SELECT * FROM projects WHERE isArchived = 0 ORDER BY lastOpenedAt DESC NULLS LAST, updatedAt DESC") fun observeAll(): Flow<List<Project>>
    @Query("SELECT * FROM projects WHERE isArchived = 0 ORDER BY lastOpenedAt DESC NULLS LAST, updatedAt DESC LIMIT :limit") suspend fun getRecent(limit: Int): List<Project>
    @Query("SELECT * FROM projects WHERE isFavorite = 1 AND isArchived = 0 ORDER BY updatedAt DESC") fun observeFavorites(): Flow<List<Project>>
    @Query("SELECT * FROM projects WHERE isArchived = 1 ORDER BY updatedAt DESC") fun observeArchived(): Flow<List<Project>>
    @Query("SELECT * FROM projects ORDER BY updatedAt DESC") fun observeAllIncludingArchived(): Flow<List<Project>>
    @Query("SELECT COUNT(*) FROM projects WHERE isArchived = 0") suspend fun getActiveCount(): Int
    @Query("UPDATE projects SET lastOpenedAt = :ts WHERE id = :id") suspend fun updateLastOpened(id: String, ts: Long): Int
    @Query("UPDATE projects SET isFavorite = :f WHERE id = :id") suspend fun setFavorite(id: String, f: Boolean): Int
    @Query("UPDATE projects SET isArchived = :a WHERE id = :id") suspend fun setArchived(id: String, a: Boolean): Int
    @Query("SELECT * FROM projects WHERE name LIKE :q AND isArchived = 0 ORDER BY updatedAt DESC") fun search(q: String): Flow<List<Project>>
    @Query("DELETE FROM projects WHERE isArchived = 1") suspend fun deleteAllArchived(): Int
}