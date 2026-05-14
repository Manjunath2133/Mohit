package com.example.arogyasahaya.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DashboardScreen(navController: NavController) {
    var showSosDialog by remember { mutableStateOf(false) }

    if (showSosDialog) {
        AlertDialog(
            onDismissRequest = { showSosDialog = false },
            title = { Text("Emergency SOS", style = MaterialTheme.typography.titleLarge) },
            text = { Text("Calling local emergency contact and nearby ASHA worker...", style = MaterialTheme.typography.bodyLarge) },
            confirmButton = {
                Button(onClick = { showSosDialog = false }) {
                    Text("OK", style = MaterialTheme.typography.labelLarge)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Arogya-Sahaya",
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 32.dp, top = 16.dp)
        )

        // Large SOS Button
        Button(
            onClick = { showSosDialog = true },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .padding(bottom = 32.dp)
        ) {
            Icon(Icons.Default.Warning, contentDescription = "SOS", modifier = Modifier.size(48.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Text("SOS EMERGENCY", style = MaterialTheme.typography.displayLarge.copy(color = MaterialTheme.colorScheme.onError))
        }

        // Navigation Buttons
        DashboardButton("Medical Profile", Icons.Default.Person) { navController.navigate("profile") }
        DashboardButton("Pill Reminders", Icons.Default.MedicalServices) { navController.navigate("medications") }
        DashboardButton("Vital Log (BP/Heart)", Icons.Default.Favorite) { navController.navigate("vitals") }
        DashboardButton("ASHA Connect", Icons.Default.Event) { navController.navigate("asha_connect") }
    }
}

@Composable
fun DashboardButton(text: String, icon: ImageVector, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(40.dp), tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(24.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
