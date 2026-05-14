package com.example.arogyasahaya.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.arogyasahaya.data.entity.HealthCamp
import com.example.arogyasahaya.viewmodel.HealthViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun AshaConnectScreen(navController: NavController, viewModel: HealthViewModel) {
    val camps by viewModel.healthCamps.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.initHealthCampsIfNeeded()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("ASHA Connect", style = MaterialTheme.typography.displayLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Upcoming Health Camps", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        if (camps.isEmpty()) {
            Text("No upcoming camps.", style = MaterialTheme.typography.bodyLarge)
        } else {
            LazyColumn {
                items(camps) { camp ->
                    CampItem(camp)
                }
            }
        }
    }
}

@Composable
fun CampItem(camp: HealthCamp) {
    val sdf = SimpleDateFormat("EEEE, dd MMM yyyy", Locale.getDefault())
    val dateStr = sdf.format(Date(camp.timestamp))

    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondary)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(dateStr, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(8.dp))
            Text(camp.location, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSecondary)
            Text(camp.details, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSecondary)
        }
    }
}
