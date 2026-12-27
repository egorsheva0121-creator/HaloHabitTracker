package com.halo.habits.util

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DirectionsWalk
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.LocalDrink
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Nightlight
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.ui.graphics.vector.ImageVector

object HabitIcons {
    data class Entry(val key: String, val icon: ImageVector)

    val all: List<Entry> = listOf(
        Entry("check", Icons.Rounded.CheckCircle),
        Entry("water", Icons.Rounded.LocalDrink),
        Entry("walk", Icons.Rounded.DirectionsWalk),
        Entry("book", Icons.Rounded.MenuBook),
        Entry("sleep", Icons.Rounded.Nightlight),
        Entry("gym", Icons.Rounded.FitnessCenter),
        Entry("heart", Icons.Rounded.Favorite),
        Entry("focus", Icons.Rounded.Psychology),
        Entry("meditate", Icons.Rounded.SelfImprovement),
    )

    fun byKey(key: String): ImageVector =
        all.firstOrNull { it.key == key }?.icon ?: Icons.Rounded.CheckCircle
}

object HabitColors {
    val palette = listOf(
        0xFF3DDC97.toInt(),
        0xFF4FC3F7.toInt(),
        0xFFFFB74D.toInt(),
        0xFFEF5350.toInt(),
        0xFFBA68C8.toInt(),
        0xFF81C784.toInt(),
        0xFFFF8A65.toInt(),
        0xFF90A4AE.toInt(),
    )
}
