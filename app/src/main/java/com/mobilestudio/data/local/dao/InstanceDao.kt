package com.mobilestudio.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Transaction
import com.mobilestudio.data.model.Instance
import kotlinx.coroutines.flow.Flow

@Dao
interface InstanceDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insert(i: Instance): Long
    @Insert(onConflict = OnConflictStrategy.REPLACE) suspend fun insertAll(is: List<Instance>)
    @Update suspend fun update(i: Instance): Int
    @Update suspend fun updateAll(is: List<Instance>): Int
    @Delete suspend fun delete(i: Instance): Int
    @Query("DELETE FROM instances WHERE id = :id") suspend fun deleteById(id: String): Int
    @Query("DELETE FROM instances WHERE projectId = :pid") suspend fun deleteByProjectId(pid: String): Int
    @Query("SELECT * FROM instances WHERE id = :id") suspend fun getById(id: String): Instance?
    @Query("SELECT * FROM instances WHERE id = :id") fun observeById(id: String): Flow<Instance?>
    @Query("SELECT * FROM instances WHERE projectId = :pid AND isArchived = 0 ORDER BY sortOrder, name") fun observeByProject(pid: String): Flow<List<Instance>>
    @Query("SELECT * FROM instances WHERE projectId = :pid AND parentId = :parentId AND isArchived = 0 ORDER BY sortOrder, name") fun observeChildren(pid: String, parentId: String): Flow<List<Instance>>
    @Query("SELECT * FROM instances WHERE projectId = :pid AND parentId IS NULL AND isArchived = 0 ORDER BY sortOrder, name") fun observeRootInstances(pid: String): Flow<List<Instance>>
    @Query("SELECT * FROM instances WHERE projectId = :pid AND className = :cn AND isArchived = 0") fun observeByClassName(pid: String, cn: String): Flow<List<Instance>>
    @Query("SELECT * FROM instances WHERE projectId = :pid AND name LIKE :q AND isArchived = 0 ORDER BY name") fun search(pid: String, q: String): Flow<List<Instance>>
    @Query("SELECT * FROM instances WHERE projectId = :pid AND isArchived = 0") suspend fun getAllByProject(pid: String): List<Instance>
    @Transaction @Query("SELECT * FROM instances WHERE projectId = :pid AND isArchived = 0") suspend fun getHierarchy(pid: String): List<Instance>
    @Query("UPDATE instances SET parentId = :p WHERE id = :id") suspend fun setParent(id: String, p: String?): Int
    @Query("UPDATE instances SET sortOrder = :s WHERE id = :id") suspend fun setSortOrder(id: String, s: Int): Int
    @Query("UPDATE instances SET isArchived = :a WHERE id = :id") suspend fun setArchived(id: String, a: Boolean): Int
    @Query("UPDATE instances SET name = :n WHERE id = :id") suspend fun rename(id: String, n: String): Int
    @Query("UPDATE instances SET properties = :p WHERE id = :id") suspend fun updateProperties(id: String, p: String): Int
    @Query("SELECT COUNT(*) FROM instances WHERE projectId = :pid AND isArchived = 0") suspend fun getCount(pid: String): Int
}