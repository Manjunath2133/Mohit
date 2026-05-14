package com.example.arogyasahaya.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.arogyasahaya.data.HealthRepository
import com.example.arogyasahaya.data.entity.HealthCamp
import com.example.arogyasahaya.data.entity.Medication
import com.example.arogyasahaya.data.entity.UserProfile
import com.example.arogyasahaya.data.entity.VitalLog
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.example.arogyasahaya.alarms.AlarmScheduler

class HealthViewModel(private val repository: HealthRepository, private val alarmScheduler: AlarmScheduler) : ViewModel() {

    val userProfile: StateFlow<UserProfile?> = repository.userProfile.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    val medications: StateFlow<List<Medication>> = repository.allMedications.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val vitalLogs: StateFlow<List<VitalLog>> = repository.allVitalLogs.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val healthCamps: StateFlow<List<HealthCamp>> = repository.allHealthCamps.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun saveUserProfile(name: String, age: String, conditions: String) {
        viewModelScope.launch {
            repository.saveUserProfile(UserProfile(id = 1, name = name, age = age, chronicConditions = conditions))
        }
    }

    fun addMedication(name: String, dosage: String, morning: Boolean, afternoon: Boolean, night: Boolean) {
        viewModelScope.launch {
            repository.addMedication(Medication(
                name = name, dosage = dosage,
                isMorning = morning, isAfternoon = afternoon, isNight = night
            ))
            
            val baseCode = name.hashCode()
            if (morning) alarmScheduler.scheduleDailyAlarm(8, 0, "Medication: $name", "Take $dosage", baseCode + 1)
            if (afternoon) alarmScheduler.scheduleDailyAlarm(13, 0, "Medication: $name", "Take $dosage", baseCode + 2)
            if (night) alarmScheduler.scheduleDailyAlarm(20, 0, "Medication: $name", "Take $dosage", baseCode + 3)
        }
    }

    fun deleteMedication(medication: Medication) {
        viewModelScope.launch {
            repository.deleteMedication(medication)
            
            val baseCode = medication.name.hashCode()
            alarmScheduler.cancelAlarm(baseCode + 1)
            alarmScheduler.cancelAlarm(baseCode + 2)
            alarmScheduler.cancelAlarm(baseCode + 3)
        }
    }

    fun addVitalLog(systolic: Int, diastolic: Int, heartRate: Int) {
        viewModelScope.launch {
            repository.addVitalLog(VitalLog(
                timestamp = System.currentTimeMillis(),
                systolicBp = systolic,
                diastolicBp = diastolic,
                heartRate = heartRate
            ))
        }
    }

    // Initialize dummy data for Health Camps if empty
    fun initHealthCampsIfNeeded() {
        viewModelScope.launch {
            if (healthCamps.value.isEmpty()) {
                val today = System.currentTimeMillis()
                val oneDay = 86400000L
                repository.addHealthCamp(HealthCamp(timestamp = today + oneDay * 2, location = "Village Panchayat Hall", details = "General Checkup & Eye Camp"))
                repository.addHealthCamp(HealthCamp(timestamp = today + oneDay * 15, location = "Primary Health Center", details = "Diabetes & BP Screening"))
            }
        }
    }
}

class HealthViewModelFactory(private val repository: HealthRepository, private val alarmScheduler: AlarmScheduler) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HealthViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HealthViewModel(repository, alarmScheduler) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
