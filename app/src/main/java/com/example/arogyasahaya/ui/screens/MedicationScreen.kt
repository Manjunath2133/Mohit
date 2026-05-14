package com.example.arogyasahaya.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.arogyasahaya.data.entity.Medication
import com.example.arogyasahaya.viewmodel.HealthViewModel

@Composable
fun MedicationScreen(navController: NavController, viewModel: HealthViewModel) {
    val medications by viewModel.medications.collectAsState()

    var name by remember { mutableStateOf("") }
    var dosage by remember { mutableStateOf("") }
    var isMorning by remember { mutableStateOf(false) }
    var isAfternoon by remember { mutableStateOf(false) }
    var isNight by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Pill Reminders", style = MaterialTheme.typography.displayLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))

        // Add new medication form
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Add Medicine", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = name, onValueChange = { name = it },
                    label = { Text("Medicine Name") },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = MaterialTheme.typography.bodyLarge
                )
                OutlinedTextField(
                    value = dosage, onValueChange = { dosage = it },
                    label = { Text("Dosage (e.g., 1 pill)") },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = MaterialTheme.typography.bodyLarge
                )
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    TimeToggle("Morning", isMorning) { isMorning = it }
                    TimeToggle("Afternoon", isAfternoon) { isAfternoon = it }
                    TimeToggle("Night", isNight) { isNight = it }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        if (name.isNotBlank()) {
                            viewModel.addMedication(name, dosage, isMorning, isAfternoon, isNight)
                            name = ""
                            dosage = ""
                            isMorning = false
                            isAfternoon = false
                            isNight = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(60.dp)
                ) {
                    Text("Add", style = MaterialTheme.typography.titleLarge)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        Text("Your Medicines", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(medications) { med ->
                MedicationItem(med) { viewModel.deleteMedication(it) }
            }
        }
    }
}

@Composable
fun TimeToggle(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Checkbox(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
fun MedicationItem(med: Medication, onDelete: (Medication) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(med.name, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSecondary)
                Text(med.dosage, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSecondary)
                
                val times = mutableListOf<String>()
                if (med.isMorning) times.add("Morning")
                if (med.isAfternoon) times.add("Afternoon")
                if (med.isNight) times.add("Night")
                Text("Times: ${times.joinToString()}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
            }
            IconButton(onClick = { onDelete(med) }) {
                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}
