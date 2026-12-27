package com.halo.habits

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.halo.habits.worker.MidnightResetWorker
import com.halo.habits.worker.ReminderScheduler
import java.util.concurrent.TimeUnit

class HaloApp : Application() {
    override fun onCreate() {
        super.onCreate()
        ensureNotificationChannel()
        scheduleMidnightWorker()
        ReminderScheduler.rescheduleAll(this)
    }

    private fun ensureNotificationChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val nm = getSystemService(NotificationManager::class.java) ?: return
        val channel = NotificationChannel(
            CHANNEL_REMINDERS,
            getString(R.string.reminder_channel),
            NotificationManager.IMPORTANCE_DEFAULT,
        )
        nm.createNotificationChannel(channel)
    }

    private fun scheduleMidnightWorker() {
        val request = PeriodicWorkRequestBuilder<MidnightResetWorker>(12, TimeUnit.HOURS)
            .build()
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "halo_midnight_refresh",
            ExistingPeriodicWorkPolicy.KEEP,
            request,
        )
    }

    companion object {
        const val CHANNEL_REMINDERS = "habit_reminders"
    }
}
