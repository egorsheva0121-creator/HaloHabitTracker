package com.halo.habits.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val colorArgb: Long,
    val iconKey: String,
    val goalPerDay: Int = 1,
    /** Bitmask Mon=1 .. Sun=64 */
    val weekdaysMask: Int = 0b1111111,
    val reminderHour: Int? = null,
    val reminderMinute: Int? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val archived: Boolean = false,
) {
    fun isActiveOn(dayOfWeek: Int): Boolean {
        // dayOfWeek: Calendar.MONDAY=2 ... SUNDAY=1 → map to bit 0=Mon
        val bit = when (dayOfWeek) {
            2 -> 0; 3 -> 1; 4 -> 2; 5 -> 3; 6 -> 4; 7 -> 5; 1 -> 6; else -> 0
        }
        return (weekdaysMask and (1 shl bit)) != 0
    }
}

@Entity(tableName = "habit_logs", primaryKeys = ["habitId", "dayKey"])
data class HabitLog(
    val habitId: Long,
    val dayKey: String,
    val count: Int = 0,
)
