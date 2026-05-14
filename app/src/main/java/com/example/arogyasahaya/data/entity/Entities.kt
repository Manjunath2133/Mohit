package com.example.arogyasahaya.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: Int = 1, // Single user
    val name: String,
    val age: String,
    val chronicConditions: String
)

@Entity(tableName = "medications")
data class Medication(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val dosage: String,
    val isMorning: Boolean,
    val isAfternoon: Boolean,
    val isNight: Boolean
)

@Entity(tableName = "vital_logs")
data class VitalLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long,
    val systolicBp: Int,
    val diastolicBp: Int,
    val heartRate: Int
)

@Entity(tableName = "health_camps")
data class HealthCamp(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long,
    val location: String,
    val details: String
)
