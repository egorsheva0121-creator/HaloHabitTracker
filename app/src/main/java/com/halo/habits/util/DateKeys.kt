package com.halo.habits.util

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

object DateKeys {
    private val fmt = DateTimeFormatter.ISO_LOCAL_DATE

    fun today(zone: ZoneId = ZoneId.systemDefault()): String =
        LocalDate.now(zone).format(fmt)

    fun of(date: LocalDate): String = date.format(fmt)

    fun parse(key: String): LocalDate = LocalDate.parse(key, fmt)

    fun addDays(key: String, delta: Int): String =
        of(parse(key).plusDays(delta.toLong()))

    fun weekdayBit(date: LocalDate = LocalDate.now()): Int =
        when (date.dayOfWeek) {
            DayOfWeek.MONDAY -> 0
            DayOfWeek.TUESDAY -> 1
            DayOfWeek.WEDNESDAY -> 2
            DayOfWeek.THURSDAY -> 3
            DayOfWeek.FRIDAY -> 4
            DayOfWeek.SATURDAY -> 5
            DayOfWeek.SUNDAY -> 6
        }

    fun isActiveToday(weekdaysMask: Int, date: LocalDate = LocalDate.now()): Boolean {
        val bit = weekdayBit(date)
        return (weekdaysMask and (1 shl bit)) != 0
    }

    fun daysBetween(from: String, to: String): Long =
        ChronoUnit.DAYS.between(parse(from), parse(to))

    fun weekStart(date: LocalDate = LocalDate.now()): LocalDate =
        date.minusDays(((date.dayOfWeek.value + 6) % 7).toLong())

    fun monthStart(date: LocalDate = LocalDate.now()): LocalDate =
        date.withDayOfMonth(1)
}
