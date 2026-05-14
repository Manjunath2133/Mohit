package com.example.arogyasahaya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.arogyasahaya.data.AppDatabase
import com.example.arogyasahaya.data.HealthRepository
import com.example.arogyasahaya.ui.screens.*
import com.example.arogyasahaya.ui.theme.ArogyaSahayaTheme
import com.example.arogyasahaya.viewmodel.HealthViewModel
import com.example.arogyasahaya.viewmodel.HealthViewModelFactory

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: HealthViewModel

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize DB, Repository, and Alarms
        val database = AppDatabase.getDatabase(this)
        val repository = HealthRepository(database.appDao())
        val alarmScheduler = com.example.arogyasahaya.alarms.AlarmScheduler(this)
        val factory = HealthViewModelFactory(repository, alarmScheduler)
        viewModel = ViewModelProvider(this, factory)[HealthViewModel::class.java]

        setContent {
            ArogyaSahayaTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                Scaffold(
                    topBar = {
                        if (currentRoute != "dashboard") {
                            TopAppBar(
                                title = { Text("Arogya-Sahaya") },
                                navigationIcon = {
                                    IconButton(onClick = { navController.popBackStack() }) {
                                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                                    }
                                },
                                colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    titleContentColor = MaterialTheme.colorScheme.primary,
                                    navigationIconContentColor = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                    }
                ) { innerPadding ->
                    Surface(
                        modifier = Modifier.fillMaxSize().padding(innerPadding),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        NavHost(navController = navController, startDestination = "dashboard") {
                            composable("dashboard") { DashboardScreen(navController) }
                            composable("profile") { ProfileScreen(navController, viewModel) }
                            composable("medications") { MedicationScreen(navController, viewModel) }
                            composable("vitals") { VitalsScreen(navController, viewModel) }
                            composable("asha_connect") { AshaConnectScreen(navController, viewModel) }
                        }
                    }
                }
            }
        }
    }
}
