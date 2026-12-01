package com.mobilestudio.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.mobilestudio.data.local.converters.Converters
import com.mobilestudio.data.local.dao.InstanceDao
import com.mobilestudio.data.local.dao.ProjectDao
import com.mobilestudio.data.local.dao.ScriptDao
import com.mobilestudio.data.model.Instance
import com.mobilestudio.data.model.Project
import com.mobilestudio.data.model.ScriptFile

@Database(entities = [Project::class, Instance::class, ScriptFile::class], version = 1, exportSchema = true)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao
    abstract fun instanceDao(): InstanceDao
    abstract fun scriptDao(): ScriptDao
    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun getInstance(ctx: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            val i = Room.databaseBuilder(ctx.applicationContext, AppDatabase::class.java, "mobilestudio.db").fallbackToDestructiveMigration().build()
            INSTANCE = i; i
        }
    }
}