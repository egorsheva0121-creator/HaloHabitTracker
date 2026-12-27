package com.halo.habits.worker

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.halo.habits.complication.ComplicationUpdateHelper
import com.halo.habits.tile.TileUpdateHelper

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        when (intent?.action) {
            Intent.ACTION_BOOT_COMPLETED,
            Intent.ACTION_TIMEZONE_CHANGED,
            Intent.ACTION_TIME_CHANGED,
            Intent.ACTION_DATE_CHANGED,
            -> {
                ComplicationUpdateHelper.requestUpdate(context)
                TileUpdateHelper.requestUpdate(context)
                ReminderScheduler.rescheduleAll(context)
            }
        }
    }
}
