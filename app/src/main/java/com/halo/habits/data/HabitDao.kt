package com.halo.habits.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    @Query("SELECT * FROM habits WHERE archived = 0 ORDER BY createdAt ASC")
    fun observeActive(): Flow<List<Habit>>

    @Query("SELECT * FROM habits WHERE archived = 0 ORDER BY createdAt ASC")
    suspend fun getActive(): List<Habit>

    @Query("SELECT * FROM habits WHERE id = :id LIMIT 1")
    suspend fun getById(id: Long): Habit?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(habit: Habit): Long

    @Update
    suspend fun update(habit: Habit)

    @Delete
    suspend fun delete(habit: Habit)

    @Query("DELETE FROM habits WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT * FROM habit_logs WHERE habitId = :habitId AND dayKey = :dayKey LIMIT 1")
    suspend fun getLog(habitId: Long, dayKey: String): HabitLog?

    @Query("SELECT * FROM habit_logs WHERE dayKey = :dayKey")
    suspend fun getLogsForDay(dayKey: String): List<HabitLog>

    @Query("SELECT * FROM habit_logs WHERE habitId = :habitId AND dayKey BETWEEN :from AND :to")
    suspend fun getLogsInRange(habitId: Long, from: String, to: String): List<HabitLog>

    @Query("SELECT * FROM habit_logs WHERE dayKey BETWEEN :from AND :to")
    suspend fun getAllLogsInRange(from: String, to: String): List<HabitLog>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLog(log: HabitLog)

    @Query("DELETE FROM habit_logs WHERE habitId = :habitId")
    suspend fun deleteLogsForHabit(habitId: Long)
}
