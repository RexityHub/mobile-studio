package com.mobilestudio.data.local.converters

import androidx.room.TypeConverter
import com.mobilestudio.data.model.Instance.PropertyValue
import com.mobilestudio.data.model.ProjectMetadata
import com.mobilestudio.data.model.ProjectTemplate
import com.mobilestudio.data.model.ScriptFile.ScriptType
import kotlinx.datetime.Instant
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class Converters {
    private val json = Json { ignoreUnknownKeys = true }
    @TypeConverter fun fromInstant(v: Long?): Instant? = v?.let { Instant.fromEpochMilliseconds(it) }
    @TypeConverter fun toInstant(v: Instant?): Long? = v?.toEpochMilliseconds()
    @TypeConverter fun fromProjectTemplate(v: String): ProjectTemplate = ProjectTemplate.valueOf(v)
    @TypeConverter fun toProjectTemplate(v: ProjectTemplate): String = v.name
    @TypeConverter fun fromScriptType(v: String): ScriptType = ScriptType.valueOf(v)
    @TypeConverter fun toScriptType(v: ScriptType): String = v.name
    @TypeConverter fun fromProjectMetadata(v: String): ProjectMetadata = json.decodeFromString(v)
    @TypeConverter fun toProjectMetadata(v: ProjectMetadata): String = json.encodeToString(v)
    @TypeConverter fun fromPropertyValueMap(v: String): Map<String, PropertyValue> = json.decodeFromString(v)
    @TypeConverter fun toPropertyValueMap(v: Map<String, PropertyValue>): String = json.encodeToString(v)
    @TypeConverter fun fromPropertyValue(v: String): PropertyValue = json.decodeFromString(v)
    @TypeConverter fun toPropertyValue(v: PropertyValue): String = json.encodeToString(v)
    @TypeConverter fun fromStringList(v: String): List<String> = json.decodeFromString(v)
    @TypeConverter fun toStringList(v: List<String>): String = json.encodeToString(v)
    @TypeConverter fun fromStringMap(v: String): Map<String, String> = json.decodeFromString(v)
    @TypeConverter fun toStringMap(v: Map<String, String>): String = json.encodeToString(v)
}