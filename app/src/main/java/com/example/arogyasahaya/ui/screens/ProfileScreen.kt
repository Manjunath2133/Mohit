package com.example.arogyasahaya.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.arogyasahaya.viewmodel.HealthViewModel

@Composable
fun ProfileScreen(navController: NavController, viewModel: HealthViewModel) {
    val profile by viewModel.userProfile.collectAsState()
    
    var name by remember(profile) { mutableStateOf(profile?.name ?: "") }
    var age by remember(profile) { mutableStateOf(profile?.age ?: "") }
    var conditions by remember(profile) { mutableStateOf(profile?.chronicConditions ?: "") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Medical Profile", style = MaterialTheme.typography.displayLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name", style = MaterialTheme.typography.bodyLarge) },
            textStyle = MaterialTheme.typography.titleLarge,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age", style = MaterialTheme.typography.bodyLarge) },
            textStyle = MaterialTheme.typography.titleLarge,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = conditions,
            onValueChange = { conditions = it },
            label = { Text("Chronic Conditions", style = MaterialTheme.typography.bodyLarge) },
            textStyle = MaterialTheme.typography.titleLarge,
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                viewModel.saveUserProfile(name, age, conditions)
                navController.popBackStack()
            },
            modifier = Modifier.fillMaxWidth().height(60.dp)
        ) {
            Text("Save Profile", style = MaterialTheme.typography.titleLarge)
        }
    }
}
