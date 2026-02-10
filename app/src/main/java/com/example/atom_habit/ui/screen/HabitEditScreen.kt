package com.example.atom_habit.ui.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun HabitEditScreen(habitId: Long, modifier: Modifier = Modifier) {
    Text(modifier = modifier, text = "编辑习惯 $habitId")
}
