package com.example.arogyasahaya.ui.screens

import android.graphics.Color
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavController
import com.example.arogyasahaya.data.entity.VitalLog
import com.example.arogyasahaya.viewmodel.HealthViewModel
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun VitalsScreen(navController: NavController, viewModel: HealthViewModel) {
    val vitalLogs by viewModel.vitalLogs.collectAsState()

    var systolic by remember { mutableStateOf("") }
    var diastolic by remember { mutableStateOf("") }
    var heartRate by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Vital Log", style = MaterialTheme.typography.displayLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))

        // Input Form
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Add Daily Reading", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    OutlinedTextField(
                        value = systolic, onValueChange = { systolic = it },
                        label = { Text("Systolic BP") },
                        modifier = Modifier.weight(1f).padding(end = 4.dp),
                        textStyle = MaterialTheme.typography.bodyLarge
                    )
                    OutlinedTextField(
                        value = diastolic, onValueChange = { diastolic = it },
                        label = { Text("Diastolic BP") },
                        modifier = Modifier.weight(1f).padding(start = 4.dp),
                        textStyle = MaterialTheme.typography.bodyLarge
                    )
                }
                OutlinedTextField(
                    value = heartRate, onValueChange = { heartRate = it },
                    label = { Text("Heart Rate (bpm)") },
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    textStyle = MaterialTheme.typography.bodyLarge
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        val sys = systolic.toIntOrNull() ?: 0
                        val dia = diastolic.toIntOrNull() ?: 0
                        val hr = heartRate.toIntOrNull() ?: 0
                        if (sys > 0 && dia > 0) {
                            viewModel.addVitalLog(sys, dia, hr)
                            systolic = ""
                            diastolic = ""
                            heartRate = ""
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(60.dp)
                ) {
                    Text("Save Reading", style = MaterialTheme.typography.titleLarge)
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        Text("7-Day Trend", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))

        if (vitalLogs.isNotEmpty()) {
            VitalsChart(vitalLogs)
        } else {
            Text("No data available yet.", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun VitalsChart(logs: List<VitalLog>) {
    AndroidView(
        modifier = Modifier.fillMaxWidth().height(300.dp),
        factory = { context ->
            LineChart(context).apply {
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                description.isEnabled = false
                setTouchEnabled(true)
                isDragEnabled = true
                setScaleEnabled(true)
                setPinchZoom(true)
                
                xAxis.position = XAxis.XAxisPosition.BOTTOM
                xAxis.textColor = Color.WHITE
                axisLeft.textColor = Color.WHITE
                axisRight.isEnabled = false
                legend.textColor = Color.WHITE
                
                // Set custom background color if needed to match dark theme,
                // but usually transparent is fine within Compose
            }
        },
        update = { chart ->
            val sysEntries = ArrayList<Entry>()
            val diaEntries = ArrayList<Entry>()
            val hrEntries = ArrayList<Entry>()
            
            val sortedLogs = logs.takeLast(7) // Get last 7 readings
            val labels = ArrayList<String>()
            val sdf = SimpleDateFormat("dd/MM", Locale.getDefault())

            sortedLogs.forEachIndexed { index, log ->
                sysEntries.add(Entry(index.toFloat(), log.systolicBp.toFloat()))
                diaEntries.add(Entry(index.toFloat(), log.diastolicBp.toFloat()))
                hrEntries.add(Entry(index.toFloat(), log.heartRate.toFloat()))
                labels.add(sdf.format(Date(log.timestamp)))
            }

            val sysDataSet = LineDataSet(sysEntries, "Systolic").apply {
                color = Color.RED
                valueTextColor = Color.WHITE
                lineWidth = 3f
                setCircleColor(Color.RED)
            }
            
            val diaDataSet = LineDataSet(diaEntries, "Diastolic").apply {
                color = Color.YELLOW
                valueTextColor = Color.WHITE
                lineWidth = 3f
                setCircleColor(Color.YELLOW)
            }

            val hrDataSet = LineDataSet(hrEntries, "Heart Rate").apply {
                color = Color.CYAN
                valueTextColor = Color.WHITE
                lineWidth = 3f
                setCircleColor(Color.CYAN)
            }

            val lineData = LineData(sysDataSet, diaDataSet, hrDataSet)
            chart.data = lineData
            
            chart.xAxis.valueFormatter = IndexAxisValueFormatter(labels)
            chart.xAxis.granularity = 1f
            
            chart.invalidate()
        }
    )
}
