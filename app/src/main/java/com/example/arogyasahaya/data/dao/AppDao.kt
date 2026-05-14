package com.example.arogyasahaya.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.arogyasahaya.data.entity.HealthCamp
import com.example.arogyasahaya.data.entity.Medication
import com.example.arogyasahaya.data.entity.UserProfile
import com.example.arogyasahaya.data.entity.VitalLog
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    // User Profile
    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    fun getUserProfile(): Flow<UserProfile?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserProfile(profile: UserProfile)

    // Medications
    @Query("SELECT * FROM medications")
    fun getAllMedications(): Flow<List<Medication>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedication(medication: Medication)

    @Delete
    suspend fun deleteMedication(medication: Medication)

    // Vital Logs
    @Query("SELECT * FROM vital_logs ORDER BY timestamp ASC")
    fun getAllVitalLogs(): Flow<List<VitalLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVitalLog(log: VitalLog)

    // Health Camps
    @Query("SELECT * FROM health_camps ORDER BY timestamp ASC")
    fun getAllHealthCamps(): Flow<List<HealthCamp>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHealthCamp(camp: HealthCamp)
}
