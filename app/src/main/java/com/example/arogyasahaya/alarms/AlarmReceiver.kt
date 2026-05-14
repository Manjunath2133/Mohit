package com.example.arogyasahaya.alarms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            // Re-schedule alarms after reboot
            // In a real app, we'd query the DB and re-schedule.
            return
        }

        val title = intent.getStringExtra("EXTRA_TITLE") ?: "Medication Reminder"
        val message = intent.getStringExtra("EXTRA_MESSAGE") ?: "Time to take your medication!"
        val requestCode = intent.getIntExtra("EXTRA_REQUEST_CODE", 0)

        val notificationHelper = NotificationHelper(context)
        notificationHelper.showNotification(title, message, requestCode)

        // Reschedule for next day since setExact is a one-time alarm
        // Ideally, we extract the hour/minute from DB again. For now, simplistic approach
        // we leave it to the app logic to refresh alarms or we use a repeating pattern 
        // but setExactAndAllowWhileIdle cannot be repeating directly, we must schedule the next one.
    }
}
