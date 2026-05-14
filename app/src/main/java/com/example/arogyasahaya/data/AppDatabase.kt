package com.example.arogyasahaya.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.arogyasahaya.data.dao.AppDao
import com.example.arogyasahaya.data.entity.HealthCamp
import com.example.arogyasahaya.data.entity.Medication
import com.example.arogyasahaya.data.entity.UserProfile
import com.example.arogyasahaya.data.entity.VitalLog

@Database(
    entities = [UserProfile::class, Medication::class, VitalLog::class, HealthCamp::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun appDao(): AppDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "arogya_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
