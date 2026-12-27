package com.halo.habits.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val iconKey: String = "check",
    val colorArgb: Int = 0xFF3DDC97.toInt(),
    val goal: Int = 1,
    val weekdaysMask: Int = 0b1111111,
    val reminderHour: Int? = null,
    val reminderMinute: Int? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val archived: Boolean = false,
)

@Entity(
    tableName = "habit_logs",
    primaryKeys = ["habitId", "dayKey"],
)
data class HabitLog(
    val habitId: Long,
    val dayKey: String,
    val count: Int = 0,
)

data class HabitWithProgress(
    val habit: Habit,
    val todayCount: Int,
    val streak: Int,
) {
    val ratio: Float
        get() = if (habit.goal <= 0) 0f else (todayCount.toFloat() / habit.goal).coerceIn(0f, 1f)

    val isDone: Boolean get() = todayCount >= habit.goal
}
