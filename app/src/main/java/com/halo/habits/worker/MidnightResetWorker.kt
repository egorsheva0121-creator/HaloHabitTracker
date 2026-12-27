package com.halo.habits.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.halo.habits.complication.ComplicationUpdateHelper
import com.halo.habits.tile.TileUpdateHelper

class MidnightResetWorker(
    context: Context,
    params: WorkerParameters,
) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        ComplicationUpdateHelper.requestUpdate(applicationContext)
        TileUpdateHelper.requestUpdate(applicationContext)
        ReminderScheduler.rescheduleAll(applicationContext)
        return Result.success()
    }
}
