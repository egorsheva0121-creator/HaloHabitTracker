package com.halo.habits.tile

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.halo.habits.data.HabitRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class TileActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_COMPLETE) return
        val id = intent.getLongExtra(EXTRA_HABIT_ID, -1L)
        if (id < 0) return
        val pending = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                HabitRepository.get(context).bump(id, +1)
                TileUpdateHelper.requestUpdate(context)
            } finally {
                pending.finish()
            }
        }
    }

    companion object {
        const val ACTION_COMPLETE = "com.halo.habits.ACTION_COMPLETE_HABIT"
        const val EXTRA_HABIT_ID = "habit_id"

        fun intent(context: Context, habitId: Long): Intent =
            Intent(context, TileActionReceiver::class.java).apply {
                action = ACTION_COMPLETE
                putExtra(EXTRA_HABIT_ID, habitId)
            }
    }
}
