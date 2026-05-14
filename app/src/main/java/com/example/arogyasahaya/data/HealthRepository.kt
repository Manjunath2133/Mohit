package com.example.arogyasahaya.data

import com.example.arogyasahaya.data.dao.AppDao
import com.example.arogyasahaya.data.entity.HealthCamp
import com.example.arogyasahaya.data.entity.Medication
import com.example.arogyasahaya.data.entity.UserProfile
import com.example.arogyasahaya.data.entity.VitalLog
import kotlinx.coroutines.flow.Flow

class HealthRepository(private val dao: AppDao) {

    val userProfile: Flow<UserProfile?> = dao.getUserProfile()
    val allMedications: Flow<List<Medication>> = dao.getAllMedications()
    val allVitalLogs: Flow<List<VitalLog>> = dao.getAllVitalLogs()
    val allHealthCamps: Flow<List<HealthCamp>> = dao.getAllHealthCamps()

    suspend fun saveUserProfile(profile: UserProfile) {
        dao.insertUserProfile(profile)
    }

    suspend fun addMedication(medication: Medication) {
        dao.insertMedication(medication)
    }

    suspend fun deleteMedication(medication: Medication) {
        dao.deleteMedication(medication)
    }

    suspend fun addVitalLog(log: VitalLog) {
        dao.insertVitalLog(log)
    }

    suspend fun addHealthCamp(camp: HealthCamp) {
        dao.insertHealthCamp(camp)
    }
}
