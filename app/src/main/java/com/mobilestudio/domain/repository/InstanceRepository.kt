package com.mobilestudio.domain.repository

import com.mobilestudio.data.model.Instance
import kotlinx.coroutines.flow.Flow

interface InstanceRepository {
    fun observeByProject(pid: String): Flow<List<Instance>>
    fun observeChildren(pid: String, parentId: String): Flow<List<Instance>>
    fun observeRootInstances(pid: String): Flow<List<Instance>>
    fun observeByClassName(pid: String, cn: String): Flow<List<Instance>>
    fun search(pid: String, q: String): Flow<List<Instance>>
    suspend fun getById(id: String): Instance?
    suspend fun getAllByProject(pid: String): List<Instance>
    suspend fun getHierarchy(pid: String): List<Instance>
    suspend fun create(i: Instance): Instance
    suspend fun update(i: Instance): Instance
    suspend fun delete(id: String): Boolean
    suspend fun deleteByProjectId(pid: String): Int
    suspend fun setParent(id: String, p: String?): Boolean
    suspend fun setSortOrder(id: String, s: Int): Boolean
    suspend fun setArchived(id: String, a: Boolean): Boolean
    suspend fun rename(id: String, n: String): Boolean
    suspend fun updateProperties(id: String, p: Map<String, Instance.PropertyValue>): Boolean
    suspend fun getCount(pid: String): Int
}