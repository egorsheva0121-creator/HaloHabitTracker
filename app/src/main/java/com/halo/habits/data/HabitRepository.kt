package com.halo.habits.data

import android.content.Context
import com.halo.habits.complication.ComplicationUpdateHelper
import com.halo.habits.tile.TileUpdateHelper
import com.halo.habits.util.DateKeys
import com.halo.habits.util.Haptics
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

class HabitRepository(private val context: Context) {
    private val dao = HabitDatabase.get(context).habitDao()

    fun observeActive(): Flow<List<Habit>> = dao.observeActive()

    fun observeWithProgress(): Flow<List<HabitWithProgress>> =
        dao.observeActive().map { habits ->
            val day = DateKeys.today()
            val logs = dao.getLogsForDay(day).associateBy { it.habitId }
            habits
                .filter { DateKeys.isActiveToday(it.weekdaysMask) }
                .map { h ->
                    HabitWithProgress(
                        habit = h,
                        todayCount = logs[h.id]?.count ?: 0,
                        streak = computeStreak(h, day),
                    )
                }
        }

    suspend fun getActive(): List<Habit> = dao.getActive()

    suspend fun getById(id: Long): Habit? = dao.getById(id)

    suspend fun save(habit: Habit): Long {
        val id = if (habit.id == 0L) {
            dao.upsert(habit)
        } else {
            dao.update(habit)
            habit.id
        }
        refreshSurfaces()
        return id
    }

    suspend fun delete(id: Long) {
        dao.deleteLogsForHabit(id)
        dao.deleteById(id)
        refreshSurfaces()
    }

    suspend fun bump(habitId: Long, delta: Int, vibrate: Boolean = true): Int {
        val habit = dao.getById(habitId) ?: return 0
        val day = DateKeys.today()
        val current = dao.getLog(habitId, day)?.count ?: 0
        val next = (current + delta).coerceIn(0, habit.goal)
        dao.upsertLog(HabitLog(habitId, day, next))
        if (vibrate && delta > 0) Haptics.click(context)
        refreshSurfaces()
        return next
    }

    suspend fun overallProgressPercent(): Int {
        val day = DateKeys.today()
        val habits = dao.getActive().filter { DateKeys.isActiveToday(it.weekdaysMask) }
        if (habits.isEmpty()) return 0
        val logs = dao.getLogsForDay(day).associateBy { it.habitId }
        val avg = habits.map { h ->
            val c = logs[h.id]?.count ?: 0
            (c.toFloat() / h.goal.coerceAtLeast(1)).coerceIn(0f, 1f)
        }.average()
        return (avg * 100).toInt().coerceIn(0, 100)
    }

    suspend fun doneAndTotalToday(): Pair<Int, Int> {
        val day = DateKeys.today()
        val habits = dao.getActive().filter { DateKeys.isActiveToday(it.weekdaysMask) }
        val logs = dao.getLogsForDay(day).associateBy { it.habitId }
        val done = habits.count { (logs[it.id]?.count ?: 0) >= it.goal }
        return done to habits.size
    }

    suspend fun weekStats(): List<Float> {
        val start = DateKeys.weekStart()
        return (0..6).map { offset ->
            val day = DateKeys.of(start.plusDays(offset.toLong()))
            dayRatio(day)
        }
    }

    suspend fun monthCompletionRate(): Float {
        val start = DateKeys.monthStart()
        val today = LocalDate.now()
        var sum = 0f
        var n = 0
        var d = start
        while (!d.isAfter(today)) {
            sum += dayRatio(DateKeys.of(d))
            n++
            d = d.plusDays(1)
        }
        return if (n == 0) 0f else sum / n
    }

    private suspend fun dayRatio(dayKey: String): Float {
        val date = DateKeys.parse(dayKey)
        val habits = dao.getActive().filter { DateKeys.isActiveToday(it.weekdaysMask, date) }
        if (habits.isEmpty()) return 0f
        val logs = dao.getLogsForDay(dayKey).associateBy { it.habitId }
        return habits.map { h ->
            ((logs[h.id]?.count ?: 0).toFloat() / h.goal.coerceAtLeast(1)).coerceIn(0f, 1f)
        }.average().toFloat()
    }

    private suspend fun computeStreak(habit: Habit, today: String): Int {
        var day = today
        val todayMet = (dao.getLog(habit.id, day)?.count ?: 0) >= habit.goal
        if (!todayMet) day = DateKeys.addDays(day, -1)
        var streak = 0
        repeat(400) {
            val date = DateKeys.parse(day)
            if (!DateKeys.isActiveToday(habit.weekdaysMask, date)) {
                day = DateKeys.addDays(day, -1)
                return@repeat
            }
            val count = dao.getLog(habit.id, day)?.count ?: 0
            if (count >= habit.goal) {
                streak++
                day = DateKeys.addDays(day, -1)
            } else {
                return streak
            }
        }
        return streak
    }

    private fun refreshSurfaces() {
        ComplicationUpdateHelper.requestUpdate(context)
        TileUpdateHelper.requestUpdate(context)
    }

    companion object {
        @Volatile private var instance: HabitRepository? = null
        fun get(context: Context): HabitRepository =
            instance ?: synchronized(this) {
                instance ?: HabitRepository(context.applicationContext).also { instance = it }
            }
    }
}
